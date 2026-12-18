import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.ListResourceBundle;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.TreeSet;

/** ResourceBundle 的成员示例：资源族与父链、取值与异常、缓存与 Control */
public class ResourceBundleBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 基础资源包：包含字符串、字符串数组、整数与空字符串 */
    public static class Messages extends ListResourceBundle {
        protected Object[][] getContents() {
            return new Object[][] {
                    {"greeting", "Hello"},
                    {"ok", "OK"},
                    {"colors", new String[] {"red", "green", "blue"}},
                    {"count", Integer.valueOf(3)},
                    {"empty", ""}
            };
        }
    }

    /** 法语资源包：只覆盖 greeting 与 ok，其余键沿父链从 Messages 取 */
    public static class Messages_fr extends ListResourceBundle {
        protected Object[][] getContents() {
            return new Object[][] {
                    {"greeting", "Bonjour"},
                    {"ok", "D'accord"}
            };
        }
    }

    /** 只有基础包、没有本地化变体的资源族，用于演示默认区域加载 */
    public static class Defaults extends ListResourceBundle {
        protected Object[][] getContents() {
            return new Object[][] {
                    {"title", "Default title"}
            };
        }
    }

    /** 手写的 ResourceBundle 子类：用 Map 存键值，并暴露受保护成员的调用入口 */
    public static class MapBundle extends ResourceBundle {
        private final Map<String, Object> own = new LinkedHashMap<String, Object>();

        MapBundle(Object... pairs) {
            for (int i = 0; i < pairs.length; i += 2) {
                own.put((String) pairs[i], pairs[i + 1]);
            }
        }

        protected Object handleGetObject(String key) {
            if (key == null) {
                throw new NullPointerException("key");
            }
            return own.get(key);
        }

        public Enumeration<String> getKeys() {
            List<String> keys = new ArrayList<String>(own.keySet());
            if (parent != null) {
                Enumeration<String> e = parent.getKeys();
                while (e.hasMoreElements()) {
                    String key = e.nextElement();
                    if (!keys.contains(key)) {
                        keys.add(key);
                    }
                }
            }
            return Collections.enumeration(keys);
        }

        Object handleGetObjectRaw(String key) {
            return handleGetObject(key);
        }

        ResourceBundle parentField() {
            return parent;
        }

        void attach(ResourceBundle p) {
            setParent(p);
        }

        Set<String> ownKeySet() {
            return handleKeySet();
        }
    }

    /** 重写 handleKeySet 的子类：直接返回预先算好的不可变集合 */
    public static class FastKeySetBundle extends MapBundle {
        private final Set<String> cached;

        FastKeySetBundle() {
            super("x", "1", "y", "2", "ghost", null);
            Set<String> s = new LinkedHashSet<String>();
            s.add("x");
            s.add("y");
            cached = Collections.unmodifiableSet(s);
        }

        protected Set<String> handleKeySet() {
            return cached;
        }
    }

    public static void main(String[] args) {
        final ClassLoader loader = ResourceBundleBasics.class.getClassLoader();
        final String messagesName = "ResourceBundleBasics$Messages";

        section("constructor-subclass");
        MapBundle bundle = new MapBundle("greeting", "Hello", "count", Integer.valueOf(3));
        System.out.println("子类构造器隐式调用 super()，得到可用的 ResourceBundle 实例");
        System.out.println("greeting -> " + bundle.getString("greeting"));
        System.out.println("count -> " + bundle.getObject("count"));
        ResourceBundle anonymous = new ResourceBundle() {
            protected Object handleGetObject(String key) {
                return "fixed".equals(key) ? "value" : null;
            }

            public Enumeration<String> getKeys() {
                return Collections.enumeration(Collections.singletonList("fixed"));
            }
        };
        System.out.println("匿名子类 fixed -> " + anonymous.getString("fixed"));

        section("parent-field");
        MapBundle base = new MapBundle("title", "Base title", "shared", "from base");
        MapBundle child = new MapBundle("shared", "from child", "extra", "child only");
        System.out.println("初始时 child.parent -> " + child.parentField());
        child.attach(base);
        System.out.println("setParent 后 child.parent == base -> " + (child.parentField() == base));
        System.out.println("子包自己的 shared -> " + child.getString("shared"));
        System.out.println("子包没有的 title 沿 parent 查找 -> " + child.getString("title"));

        section("setParent-detach");
        MapBundle pBase = new MapBundle("title", "Base title");
        MapBundle pChild = new MapBundle("only", "child only");
        pChild.attach(pBase);
        System.out.println("挂上父包后可查到 title -> " + pChild.getString("title"));
        pChild.attach(null);
        System.out.println("setParent(null) 后 parent 为 null -> " + (pChild.parentField() == null));
        try {
            pChild.getString("title");
        } catch (MissingResourceException e) {
            System.out.println("摘掉父包后找不到 title -> " + e.getClass().getSimpleName() + "，key=" + e.getKey());
        }

        section("handleGetObject-basic");
        MapBundle raw = new MapBundle("a", "1", "n", Integer.valueOf(2), "empty", null);
        System.out.println("存在的键 a -> " + raw.handleGetObjectRaw("a"));
        System.out.println("不存在的键 -> " + raw.handleGetObjectRaw("missing"));
        System.out.println("值为 null 的键仍返回 null -> " + raw.handleGetObjectRaw("empty"));
        try {
            raw.handleGetObjectRaw(null);
        } catch (NullPointerException e) {
            System.out.println("key 为 null -> " + e.getClass().getSimpleName());
        }
        try {
            raw.getObject("missing");
        } catch (MissingResourceException e) {
            System.out.println("getObject 把 null 变成异常 -> " + e.getClass().getSimpleName() + "，key=" + e.getKey());
        }

        section("getKeys-basic");
        ResourceBundle fr = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
        Set<String> keys = new TreeSet<String>();
        Enumeration<String> e = fr.getKeys();
        while (e.hasMoreElements()) {
            keys.add(e.nextElement());
        }
        System.out.println("fr 包的 getKeys（含父包键）-> " + keys);
        System.out.println("包含只存在于父包的 colors -> " + keys.contains("colors"));

        section("getLocale-basic");
        ResourceBundle frLoc = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
        System.out.println("请求 fr -> getLocale() = " + frLoc.getLocale() + "，greeting = " + frLoc.getString("greeting"));
        ResourceBundle frCa = ResourceBundle.getBundle(messagesName, Locale.CANADA_FRENCH, loader);
        System.out.println("请求 fr_CA 回退到 -> getLocale() = " + frCa.getLocale() + "，greeting = " + frCa.getString("greeting"));
        ResourceBundle de = ResourceBundle.getBundle(messagesName, Locale.GERMAN,
                ResourceBundle.Control.getNoFallbackControl(ResourceBundle.Control.FORMAT_CLASS));
        System.out.println("请求 de 且禁用默认区域回退 -> getLocale() 等于 Locale.ROOT: " + de.getLocale().equals(Locale.ROOT));
        System.out.println("此时 greeting 取自基础包 -> " + de.getString("greeting"));

        section("getBaseBundleName-basic");
        ResourceBundle loaded = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
        System.out.println("getBundle 加载的包 -> " + loaded.getBaseBundleName());
        ResourceBundle manual = new Messages();
        System.out.println("手动 new 出来的包 -> " + manual.getBaseBundleName());

        section("getObject-basic");
        ResourceBundle frObj = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
        System.out.println("自有键 greeting -> " + frObj.getObject("greeting"));
        System.out.println("父包键 colors -> " + Arrays.toString((String[]) frObj.getObject("colors")));
        Object count = frObj.getObject("count");
        System.out.println("父包键 count -> " + count + "，类型 " + count.getClass().getSimpleName());
        try {
            frObj.getObject("missing");
        } catch (MissingResourceException ex) {
            System.out.println("缺键 -> " + ex.getClass().getSimpleName() + "，key=" + ex.getKey() + "，bundle=" + ex.getClassName());
        }
        try {
            frObj.getObject(null);
        } catch (NullPointerException ex) {
            System.out.println("key 为 null -> " + ex.getClass().getSimpleName());
        }

        section("getString-basic");
        ResourceBundle frStr = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
        System.out.println("greeting -> " + frStr.getString("greeting"));
        System.out.println("ok -> " + frStr.getString("ok"));
        try {
            frStr.getString("colors");
        } catch (ClassCastException ex) {
            System.out.println("值不是字符串 -> " + ex.getClass().getSimpleName());
        }
        try {
            frStr.getString("missing");
        } catch (MissingResourceException ex) {
            System.out.println("缺键 -> " + ex.getClass().getSimpleName() + "，key=" + ex.getKey());
        }
        try {
            frStr.getString(null);
        } catch (NullPointerException ex) {
            System.out.println("key 为 null -> " + ex.getClass().getSimpleName());
        }

        section("getStringArray-basic");
        ResourceBundle frArr = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
        String[] colors = frArr.getStringArray("colors");
        System.out.println("父包键 colors -> " + Arrays.toString(colors) + "，长度 " + colors.length);
        try {
            frArr.getStringArray("greeting");
        } catch (ClassCastException ex) {
            System.out.println("值不是字符串数组 -> " + ex.getClass().getSimpleName());
        }
        try {
            frArr.getStringArray("missing");
        } catch (MissingResourceException ex) {
            System.out.println("缺键 -> " + ex.getClass().getSimpleName() + "，key=" + ex.getKey());
        }
        try {
            frArr.getStringArray(null);
        } catch (NullPointerException ex) {
            System.out.println("key 为 null -> " + ex.getClass().getSimpleName());
        }

        section("containsKey-basic");
        ResourceBundle frKey = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
        System.out.println("自有键 greeting -> " + frKey.containsKey("greeting"));
        System.out.println("父包键 colors -> " + frKey.containsKey("colors"));
        System.out.println("不存在的键 -> " + frKey.containsKey("missing"));
        try {
            frKey.containsKey(null);
        } catch (NullPointerException ex) {
            System.out.println("key 为 null -> " + ex.getClass().getSimpleName());
        }

        section("keySet-basic");
        ResourceBundle frSet = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
        Set<String> all = new TreeSet<String>(frSet.keySet());
        System.out.println("keySet（含父包）-> " + all);
        System.out.println("size -> " + frSet.keySet().size());

        section("handleKeySet-default");
        MapBundle hBase = new MapBundle("parentOnly", "p");
        MapBundle hChild = new MapBundle("a", "1", "b", "2", "ghost", null);
        hChild.attach(hBase);
        Set<String> first = hChild.ownKeySet();
        Set<String> second = hChild.ownKeySet();
        System.out.println("默认 handleKeySet 只含本包有效键 -> " + new TreeSet<String>(first));
        System.out.println("getKeys 里有 ghost 但 handleGetObject 返回 null，被排除 -> " + !first.contains("ghost"));
        System.out.println("不含父包键 parentOnly -> " + !first.contains("parentOnly"));
        System.out.println("结果被缓存，两次调用返回同一个 Set -> " + (first == second));

        section("handleKeySet-override");
        FastKeySetBundle fast = new FastKeySetBundle();
        fast.attach(new MapBundle("parentOnly", "p"));
        Set<String> s1 = fast.ownKeySet();
        Set<String> s2 = fast.ownKeySet();
        System.out.println("重写后的 handleKeySet -> " + new TreeSet<String>(s1));
        System.out.println("两次调用返回同一个 Set -> " + (s1 == s2));
        System.out.println("不含父包键 parentOnly -> " + !s1.contains("parentOnly"));

        section("clearCache-basic");
        ResourceBundle before = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
        ResourceBundle cached = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
        System.out.println("清缓存前两次 getBundle 返回同一实例 -> " + (before == cached));
        ResourceBundle.clearCache();
        ResourceBundle after = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
        System.out.println("clearCache() 后重新加载，不再是同一实例 -> " + (before != after));
        System.out.println("内容仍然相同 -> " + after.getString("greeting"));
        ResourceBundle.clearCache(loader);
        ResourceBundle again = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
        System.out.println("clearCache(loader) 后也重新加载 -> " + (after != again));
        try {
            ResourceBundle.clearCache(null);
        } catch (NullPointerException ex) {
            System.out.println("loader 为 null -> " + ex.getClass().getSimpleName());
        }

        section("getBundle-basic");
        String defaultsName = "ResourceBundleBasics$Defaults";
        ResourceBundle def = ResourceBundle.getBundle(defaultsName);
        System.out.println("getBundle(baseName) -> " + def.getString("title") + "，locale 为 ROOT: "
                + def.getLocale().equals(Locale.ROOT));
        ResourceBundle fr2 = ResourceBundle.getBundle(messagesName, Locale.FRENCH);
        System.out.println("getBundle(baseName, locale) -> " + fr2.getString("greeting"));
        System.out.println("同样参数再次调用命中缓存，返回同一实例 -> "
                + (fr2 == ResourceBundle.getBundle(messagesName, Locale.FRENCH)));
        ResourceBundle frByLoader = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
        System.out.println("getBundle(baseName, locale, loader) 也是同一实例 -> " + (fr2 == frByLoader));
        ResourceBundle.Control classOnly = ResourceBundle.Control.getNoFallbackControl(ResourceBundle.Control.FORMAT_CLASS);
        ResourceBundle de1 = ResourceBundle.getBundle(messagesName, Locale.GERMAN, classOnly);
        System.out.println("getBundle(baseName, locale, control) -> " + de1.getString("greeting")
                + "，locale 为 ROOT: " + de1.getLocale().equals(Locale.ROOT));
        ResourceBundle de2 = ResourceBundle.getBundle(messagesName, Locale.GERMAN, loader, classOnly);
        System.out.println("getBundle(baseName, locale, loader, control) 命中缓存同一实例 -> " + (de1 == de2));
        ResourceBundle defWithControl = ResourceBundle.getBundle(defaultsName, classOnly);
        System.out.println("getBundle(baseName, control) -> " + defWithControl.getString("title"));
        try {
            ResourceBundle.getBundle("ResourceBundleBasics$NoSuchBundle");
        } catch (MissingResourceException ex) {
            System.out.println("找不到资源包 -> " + ex.getClass().getSimpleName());
        }
        try {
            ResourceBundle.getBundle(null);
        } catch (NullPointerException ex) {
            System.out.println("baseName 为 null -> " + ex.getClass().getSimpleName());
        }
        try {
            ResourceBundle.getBundle(messagesName, Locale.FRENCH, (ClassLoader) null);
        } catch (NullPointerException ex) {
            System.out.println("loader 为 null -> " + ex.getClass().getSimpleName());
        }
        try {
            ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader, null);
        } catch (NullPointerException ex) {
            System.out.println("control 为 null -> " + ex.getClass().getSimpleName());
        }

        section("Control-basic");
        ResourceBundle.Control formats = ResourceBundle.Control.getControl(ResourceBundle.Control.FORMAT_DEFAULT);
        System.out.println("getControl(FORMAT_DEFAULT).getFormats -> " + formats.getFormats("any.Bundle"));
        System.out.println("FORMAT_CLASS -> " + ResourceBundle.Control.FORMAT_CLASS);
        System.out.println("FORMAT_PROPERTIES -> " + ResourceBundle.Control.FORMAT_PROPERTIES);
        ResourceBundle.Control classOnlyControl = ResourceBundle.Control.getNoFallbackControl(ResourceBundle.Control.FORMAT_CLASS);
        System.out.println("getNoFallbackControl(FORMAT_CLASS).getFormats -> " + classOnlyControl.getFormats("any.Bundle"));
        System.out.println("无回退 Control 的 getFallbackLocale -> " + classOnlyControl.getFallbackLocale("any.Bundle", Locale.US));
        System.out.println("TTL_DONT_CACHE -> " + ResourceBundle.Control.TTL_DONT_CACHE
                + "，TTL_NO_EXPIRATION_CONTROL -> " + ResourceBundle.Control.TTL_NO_EXPIRATION_CONTROL);
        System.out.println("默认 getTimeToLive -> " + formats.getTimeToLive("com.example.Messages", Locale.US));
        System.out.println("toBundleName -> " + formats.toBundleName("com.example.Messages", Locale.US));
        System.out.println("toResourceName -> " + formats.toResourceName("com.example.Messages_en_US", "properties"));
        try {
            ResourceBundle.Control.getControl(Arrays.asList("xml"));
        } catch (IllegalArgumentException ex) {
            System.out.println("未知 format -> " + ex.getClass().getSimpleName());
        }
        ResourceBundle.Control custom = new ResourceBundle.Control() {
            @Override
            public Locale getFallbackLocale(String baseName, Locale locale) {
                return null;
            }
        };
        System.out.println("自定义 Control 的 getFallbackLocale -> " + custom.getFallbackLocale("any.Bundle", Locale.US));

        section("ResourceBundle-class");
        ResourceBundle frClass = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
        System.out.println("fr 包覆盖的 greeting -> " + frClass.getString("greeting"));
        System.out.println("fr 包覆盖的 ok -> " + frClass.getString("ok"));
        System.out.println("父包才有的 count -> " + frClass.getObject("count"));
        System.out.println("父包才有的 colors -> " + Arrays.toString(frClass.getStringArray("colors")));
    }
}
