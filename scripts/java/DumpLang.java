import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

/**
 * 用 JDK 8 的反射把 java.lang 下每个公开类型的成员清单吐成 JSON。
 * 输出只包含**能从字节码确证的事实**：种类、修饰符、父类、接口、成员签名、是否废弃。
 * 版本号（@since）与中文说明不在这里，由 scripts/gen_lang.py 从源码注释和人工词条补。
 *
 * 用法：java DumpLang &lt;类型清单文件&gt;
 */
public class DumpLang {

    public static void main(String[] args) throws Exception {
        List<String> names = Files.readAllLines(Paths.get(args[0]), StandardCharsets.UTF_8);
        StringBuilder out = new StringBuilder("{\n");
        boolean firstType = true;
        for (String raw : names) {
            String name = raw.trim();
            if (name.isEmpty()) continue;
            Class<?> c = Class.forName(name);
            if (!firstType) out.append(",\n");
            firstType = false;
            out.append(typeOf(c));
        }
        out.append("\n}\n");
        System.out.println(out);
    }

    private static String typeOf(Class<?> c) {
        StringBuilder sb = new StringBuilder();
        sb.append("  \"").append(c.getName()).append("\": {\n");
        sb.append("    \"simple\": \"").append(c.getSimpleName()).append("\",\n");
        sb.append("    \"kind\": \"").append(kindOf(c)).append("\",\n");
        sb.append("    \"modifiers\": ").append(strArray(modifiersOf(c))).append(",\n");
        sb.append("    \"deprecated\": ").append(c.isAnnotationPresent(Deprecated.class)).append(",\n");
        Object sup = c.getGenericSuperclass();
        sb.append("    \"super\": ").append(sup == null ? "null" : "\"" + esc(tidy((Type) sup)) + "\"").append(",\n");
        List<String> ifs = new ArrayList<String>();
        for (Type t : c.getGenericInterfaces()) ifs.add("\"" + esc(tidy(t)) + "\"");
        sb.append("    \"interfaces\": [").append(join(ifs)).append("],\n");
        sb.append("    \"declaration\": \"").append(esc(declaration(c))).append("\",\n");
        // 可用性清单（含从父类/接口继承来的方法）：declare 里看不到 default 方法，
        // 例如 String.chars() 是 CharSequence 的 default 方法，用 getMethods 才看得见
        sb.append("    \"visible\": ").append(strArray(visibleMethods(c))).append(",\n");
        // 本类声明的 protected 方法：Object.clone/finalize 这类「给子类覆写的契约」
        // 在 public 清单里看不到，但文档必须写
        sb.append("    \"protected\": ").append(strArray(protectedMethods(c))).append(",\n");

        List<String> members = new ArrayList<String>();
        Constructor<?>[] ctors = c.getDeclaredConstructors();
        Arrays.sort(ctors, new Comparator<Constructor<?>>() {
            public int compare(Constructor<?> a, Constructor<?> b) {
                return a.toString().compareTo(b.toString());
            }
        });
        for (Constructor<?> m : ctors) {
            int mod = m.getModifiers();
            if (!Modifier.isPublic(mod) && !Modifier.isProtected(mod)) continue;
            members.add(member("constructor", c.getSimpleName(), params(m.getGenericParameterTypes()),
                    false, false, m.isAnnotationPresent(Deprecated.class), m.isVarArgs(), null,
                    false, Modifier.isProtected(mod)));
        }
        Field[] fields = c.getDeclaredFields();
        Arrays.sort(fields, new Comparator<Field>() {
            public int compare(Field a, Field b) { return a.getName().compareTo(b.getName()); }
        });
        for (Field f : fields) {
            int mod = f.getModifiers();
            if (!Modifier.isPublic(mod) && !Modifier.isProtected(mod)) continue;
            members.add(member("field", f.getName(), "", Modifier.isStatic(mod),
                    false, f.isAnnotationPresent(Deprecated.class), false, tidy(f.getGenericType()),
                    Modifier.isFinal(mod), Modifier.isProtected(mod)));
        }
        Method[] methods = c.getDeclaredMethods();
        Arrays.sort(methods, new Comparator<Method>() {
            public int compare(Method a, Method b) {
                // 参数个数相同的重载（of(int) 与 of(int[])）必须再有确定的次序，
                // 否则 slug 的 -2 后缀会在两次运行之间互换，URL 跟着漂
                int byName = a.getName().compareTo(b.getName());
                if (byName != 0) return byName;
                int byCount = a.getGenericParameterTypes().length - b.getGenericParameterTypes().length;
                return byCount != 0 ? byCount
                        : a.toString().compareTo(b.toString());
            }
        });
        for (Method m : methods) {
            int mod = m.getModifiers();
            if (!Modifier.isPublic(mod) && !Modifier.isProtected(mod)) continue;
            if (m.isSynthetic() || m.isBridge()) continue;
            members.add(methodMember(m, declaredIn(c, m)));
        }
        Class<?>[] inner = c.getDeclaredClasses();
        Arrays.sort(inner, new Comparator<Class<?>>() {
            public int compare(Class<?> a, Class<?> b) { return a.getSimpleName().compareTo(b.getSimpleName()); }
        });
        for (Class<?> n : inner) {
            if (!Modifier.isPublic(n.getModifiers())) continue;
            String json = member("nested", n.getSimpleName(), "", Modifier.isStatic(n.getModifiers()),
                    Modifier.isAbstract(n.getModifiers()),
                    n.isAnnotationPresent(Deprecated.class), false, kindOf(n));
            json = json.substring(0, json.length() - 1)
                    + ", \"declaration\": \"" + esc(nestedDeclaration(n)) + "\"}";
            members.add(json);
        }
        sb.append("    \"members\": [\n      ").append(join(members)).append("\n    ]\n");
        sb.append("  }");
        return sb.toString();
    }

    /** 这个方法是从哪个父类 / 接口重写来的：javadoc 没写 @since 时靠它去父类型找。
     *  先爬父类链，再广搜接口；找不到（本类自有方法）返回 null。 */
    private static String declaredIn(Class<?> c, Method m) {
        Class<?> sup = c.getSuperclass();
        while (sup != null) {
            if (declares(sup, m)) return sup.getName();
            sup = sup.getSuperclass();
        }
        List<Class<?>> queue = new ArrayList<Class<?>>();
        for (Class<?> i : c.getInterfaces()) queue.add(i);
        for (int k = 0; k < queue.size(); k++) {
            Class<?> i = queue.get(k);
            if (declares(i, m)) return i.getName();
            for (Class<?> j : i.getInterfaces()) queue.add(j);
        }
        return null;
    }

    private static boolean declares(Class<?> owner, Method m) {
        try {
            owner.getDeclaredMethod(m.getName(), m.getParameterTypes());
            return true;
        } catch (NoSuchMethodException e) {
            return false;
        }
    }

    /** 方法成员的 JSON：比其它成员多一个 declaredIn（重写来源） */
    private static String methodMember(Method m, String declaredIn) {
        int mod = m.getModifiers();
        String json = member("method", m.getName(), params(m.getGenericParameterTypes()),
                Modifier.isStatic(mod), Modifier.isAbstract(mod),
                m.isAnnotationPresent(Deprecated.class), m.isVarArgs(), tidy(m.getGenericReturnType()),
                Modifier.isFinal(mod), Modifier.isProtected(mod));
        if (declaredIn == null) return json;
        return json.substring(0, json.length() - 1)
                + ", \"declaredIn\": \"" + esc(declaredIn) + "\"}";
    }

    /** 嵌套类型的声明行：public static abstract interface Entry<K, V> extends ... */
    private static String nestedDeclaration(Class<?> n) {
        StringBuilder sb = new StringBuilder();
        int m = n.getModifiers();
        if (Modifier.isPublic(m)) sb.append("public ");
        if (Modifier.isProtected(m)) sb.append("protected ");
        if (Modifier.isStatic(m)) sb.append("static ");
        if (Modifier.isAbstract(m) && !n.isInterface() && !n.isEnum()) sb.append("abstract ");
        if (Modifier.isFinal(m) && !n.isEnum()) sb.append("final ");
        String kw = n.isAnnotation() ? "@interface" : n.isInterface() ? "interface"
                : n.isEnum() ? "enum" : "class";
        sb.append(kw).append(' ').append(n.getSimpleName());
        TypeVariable<?>[] vars = n.getTypeParameters();
        if (vars.length > 0) {
            List<String> names = new ArrayList<String>();
            for (TypeVariable<?> v : vars) names.add(v.getName());
            sb.append('<').append(join(names)).append('>');
        }
        if (n.getGenericSuperclass() != null && !n.isInterface() && !n.isEnum()) {
            String sup = sourceType(n.getGenericSuperclass());
            if (!sup.equals("Object")) sb.append(" extends ").append(sup);
        }
        Type[] ifs = n.getGenericInterfaces();
        if (ifs.length > 0 && !n.isAnnotation()) {
            List<String> list = new ArrayList<String>();
            for (Type t : ifs) list.add(sourceType(t));
            sb.append(n.isInterface() ? " extends " : " implements ").append(join(list));
        }
        return sb.toString();
    }

    private static String member(String kind, String name, String params, boolean isStatic,
                                 boolean isAbstract, boolean deprecated, boolean varargs, String returns) {
        return member(kind, name, params, isStatic, isAbstract, deprecated, varargs, returns, false, false);
    }

    private static String member(String kind, String name, String params, boolean isStatic,
                                 boolean isAbstract, boolean deprecated, boolean varargs, String returns,
                                 boolean isFinal) {
        return member(kind, name, params, isStatic, isAbstract, deprecated, varargs, returns,
                isFinal, false);
    }

    private static String member(String kind, String name, String params, boolean isStatic,
                                 boolean isAbstract, boolean deprecated, boolean varargs, String returns,
                                 boolean isFinal, boolean isProtected) {
        StringBuilder sb = new StringBuilder("{");
        sb.append("\"kind\": \"").append(kind).append("\"");
        sb.append(", \"name\": \"").append(esc(name)).append("\"");
        if (!params.isEmpty()) sb.append(", \"params\": \"").append(esc(params)).append("\"");
        if (returns != null) sb.append(", \"returns\": \"").append(esc(returns)).append("\"");
        if (isStatic) sb.append(", \"static\": true");
        if (isAbstract) sb.append(", \"abstract\": true");
        if (isProtected) sb.append(", \"protected\": true");
        if (varargs) sb.append(", \"varargs\": true");
        if (deprecated) sb.append(", \"deprecated\": true");
        if (isFinal) sb.append(", \"final\": true");
        sb.append("}");
        return sb.toString();
    }

    private static String kindOf(Class<?> c) {
        if (c.isAnnotation()) return "annotation";
        if (c.isEnum()) return "enum";
        if (c.isInterface()) return "interface";
        return "class";
    }

    private static List<String> modifiersOf(Class<?> c) {
        List<String> out = new ArrayList<String>();
        int m = c.getModifiers();
        if (Modifier.isPublic(m)) out.add("public");
        if (Modifier.isAbstract(m) && !c.isInterface() && !c.isEnum()) out.add("abstract");
        if (Modifier.isFinal(m) && !c.isEnum()) out.add("final");
        return out;
    }

    /** 可用性清单：含从父类/接口继承来的公开方法名（declare 里看不到 default 方法） */
    private static List<String> visibleMethods(Class<?> c) {
        TreeSet<String> names = new TreeSet<String>();
        for (Method m : c.getMethods()) {
            if (!Modifier.isPublic(m.getModifiers())) continue;
            if (m.isSynthetic() || m.isBridge()) continue;
            names.add(m.getName());
        }
        return new ArrayList<String>(names);
    }

    /** 本类声明的 protected 方法名（getDeclaredMethods 里能看见，getMethods 里看不见） */
    private static List<String> protectedMethods(Class<?> c) {
        TreeSet<String> names = new TreeSet<String>();
        for (Method m : c.getDeclaredMethods()) {
            if (!Modifier.isProtected(m.getModifiers())) continue;
            if (m.isSynthetic() || m.isBridge()) continue;
            names.add(m.getName());
        }
        return new ArrayList<String>(names);
    }

    /** 声明行：public final class String implements Serializable, Comparable<String>, CharSequence */
    private static String declaration(Class<?> c) {
        StringBuilder sb = new StringBuilder();
        for (String mod : modifiersOf(c)) sb.append(mod).append(' ');
        String kw = c.isAnnotation() ? "@interface" : c.isInterface() ? "interface"
                : c.isEnum() ? "enum" : "class";
        sb.append(kw).append(' ').append(c.getSimpleName());
        TypeVariable<?>[] vars = c.getTypeParameters();
        if (vars.length > 0) {
            List<String> names = new ArrayList<String>();
            for (TypeVariable<?> v : vars) names.add(v.getName());
            sb.append('<').append(join(names)).append('>');
        }
        if (c.getGenericSuperclass() != null && !c.isInterface() && !c.isEnum() && c != Object.class) {
            sb.append(" extends ").append(sourceType(c.getGenericSuperclass()));
        }
        Type[] ifs = c.getGenericInterfaces();
        if (ifs.length > 0 && !c.isAnnotation()) {
            List<String> list = new ArrayList<String>();
            for (Type t : ifs) list.add(sourceType(t));
            sb.append(c.isInterface() ? " extends " : " implements ").append(join(list));
        }
        return sb.toString();
    }

    private static String params(Type[] types) {
        List<String> list = new ArrayList<String>();
        for (Type t : types) list.add(tidy(t));
        return join(list);
    }

    /** 去掉 java.lang. 前缀，其余包保留全名（准确优先于好看） */
    private static String tidy(Type t) {
        String n = t.getTypeName();
        if (!n.startsWith("java.lang.")) return n;
        String rest = n.substring("java.lang.".length());
        // 只有 java.lang 的直接成员才去前缀；java.lang.reflect.X 这类子包保留全名
        return rest.indexOf('.') < 0 ? rest : n;
    }

    /** 展示用类型名：在 tidy 之上把反射的嵌套类分隔符 $ 换成源码里的 . */
    private static String sourceType(Type t) {
        return tidy(t).replace('$', '.');
    }

    private static List<String> strArray(List<String> items) {
        List<String> out = new ArrayList<String>();
        for (String s : items) out.add("\"" + esc(s) + "\"");
        return out;
    }

    private static String join(List<String> items) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(items.get(i));
        }
        return sb.toString();
    }

    private static String esc(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
