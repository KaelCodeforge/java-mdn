import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ClassMethodReflection {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Base {
        public void basePublic() {}
        protected void baseProtected() {}
        void basePackage() {}
        private void basePrivate() {}
    }

    static class Child extends Base {
        static int initialized;
        static {
            initialized = 1;   // 产生类初始化方法 <clinit>
        }

        public int add(int a, int b) { return a + b; }
        public String greet() { return "hi"; }
        public long overload(long value) { return value; }
        public long overload(long value, int extra) { return value + extra; }
        private String secret(String key) { return "secret:" + key; }
        void packageOnly() {}
        @Override public void basePublic() {}
    }

    static class ChildNoMethods extends Base {}

    interface Greeter {
        void greet();
    }

    interface EmptyInterface {}

    public static void main(String[] args) throws Exception {
        section("getDeclaredMethods-all");
        Method[] declared = Child.class.getDeclaredMethods();
        String[] labels = new String[declared.length];
        for (int i = 0; i < declared.length; i++) {
            labels[i] = declared[i].getName() + "/" + declared[i].getParameterTypes().length;
        }
        Arrays.sort(labels);
        System.out.println("Child 自己声明的方法（含 private 与包级）：" + Arrays.toString(labels));
        System.out.println("不含从 Base 继承、又没被覆写的 baseProtected/basePackage/basePrivate");
        System.out.println("不包含类初始化方法 <clinit>：" + !Arrays.asList(labels).contains("<clinit>/0"));

        section("getDeclaredMethods-edge");
        System.out.println("只继承、自己不声明方法的类：" + ChildNoMethods.class.getDeclaredMethods().length + " 个");
        Method[] greeterMethods = Greeter.class.getDeclaredMethods();
        System.out.println("接口自己声明的方法：" + greeterMethods.length + " 个，名叫 " + greeterMethods[0].getName());
        System.out.println("空接口：" + EmptyInterface.class.getDeclaredMethods().length + " 个");
        System.out.println("数组类型：" + int[].class.getDeclaredMethods().length + " 个");
        System.out.println("基本类型：" + int.class.getDeclaredMethods().length + " 个");

        section("getDeclaredMethod-basic");
        Method secret = Child.class.getDeclaredMethod("secret", String.class);
        secret.setAccessible(true);
        System.out.println("反射调用 private 方法：" + secret.invoke(new Child(), "abc"));
        Method add = Child.class.getDeclaredMethod("add", int.class, int.class);
        System.out.println("按参数类型找到方法：" + add.invoke(new Child(), 2, 3));
        System.out.println("无参方法可以不写参数类型：" + Child.class.getDeclaredMethod("greet").invoke(new Child()));
        System.out.println("同名重载按参数类型区分：" + Child.class.getDeclaredMethod("overload", long.class).invoke(new Child(), 5L)
                + " / " + Child.class.getDeclaredMethod("overload", long.class, int.class).invoke(new Child(), 5L, 1));

        section("getDeclaredMethod-errors");
        try {
            Child.class.getDeclaredMethod("basePrivate");
        } catch (NoSuchMethodException e) {
            System.out.println("继承来的方法不在 declared 范围：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            Child.class.getDeclaredMethod("<init>");
        } catch (NoSuchMethodException e) {
            System.out.println("<init> 被拒绝：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            Child.class.getDeclaredMethod("add", int.class);
        } catch (NoSuchMethodException e) {
            System.out.println("参数类型对不上：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            Child.class.getDeclaredMethod(null);
        } catch (NullPointerException e) {
            System.out.println("name 为 null：" + e.getClass().getSimpleName());
        }

        section("getMethods-public");
        Method[] methods = Child.class.getMethods();
        List<String> own = new ArrayList<>();
        int fromObject = 0;
        for (Method m : methods) {
            if (m.getDeclaringClass() == Child.class) {
                own.add(m.getName() + "/" + m.getParameterTypes().length);
            } else if (m.getDeclaringClass() == Object.class) {
                fromObject++;
            }
        }
        Collections.sort(own);
        System.out.println("声明在 Child 上的 public 方法：" + own);
        System.out.println("从 Object 继承的 public 方法数与 Object.class.getMethods() 一致：" + (fromObject == Object.class.getMethods().length));
        System.out.println("private 的 secret 与包级的 packageOnly 不出现：" + (!own.contains("secret/1") && !own.contains("packageOnly/0")));

        section("getMethods-edge");
        System.out.println("基本类型的 public 方法数：" + int.class.getMethods().length);
        Method[] greeterPublic = Greeter.class.getMethods();
        System.out.println("只声明了 greet 的接口，getMethods 不含 Object 的方法，只有：" + greeterPublic.length + " 个：" + greeterPublic[0].getName());
        System.out.println("空接口：" + EmptyInterface.class.getMethods().length + " 个");
        boolean arrayHasClone = false;
        for (Method m : int[].class.getMethods()) {
            if (m.getName().equals("clone")) {
                arrayHasClone = true;
            }
        }
        System.out.println("数组类型的 getMethods 不含 clone：" + !arrayHasClone);
        System.out.println("数组类型只带 Object 的 public 方法，数量与 Object 相同：" + (int[].class.getMethods().length == Object.class.getMethods().length));

        section("getMethod-public");
        Method inherited = Child.class.getMethod("toString");
        System.out.println("继承自 Object 的 public 方法也能找到，声明类是 " + inherited.getDeclaringClass().getSimpleName());
        System.out.println("调用 greet：" + Child.class.getMethod("greet").invoke(new Child()));
        Method waitMethod = Child.class.getMethod("wait", long.class);
        System.out.println("Object.wait(long) 声明在 " + waitMethod.getDeclaringClass().getSimpleName());
        Method noArgs = Child.class.getMethod("greet", (Class<?>[]) null);
        System.out.println("parameterTypes 为 null 视为空数组：" + noArgs.equals(Child.class.getMethod("greet", new Class<?>[0])));

        section("getMethod-errors");
        try {
            Child.class.getMethod("secret", String.class);
        } catch (NoSuchMethodException e) {
            System.out.println("private 方法找不到：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            Child.class.getMethod("<init>", new Class<?>[0]);
        } catch (NoSuchMethodException e) {
            System.out.println("<init> 被拒绝：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            Child.class.getMethod(null);
        } catch (NullPointerException e) {
            System.out.println("name 为 null：" + e.getClass().getSimpleName());
        }
    }
}
