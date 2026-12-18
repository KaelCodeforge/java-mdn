public class StackTraceElementJob073 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Boom {
        Boom() {
            throw new IllegalStateException("from constructor");
        }
    }

    static void helper() {
        throw new RuntimeException("from helper");
    }

    public static void main(String[] args) {
        section("StackTraceElement");
        StackTraceElement el = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
        System.out.println("构造后 toString -> " + el);
        System.out.println("lineNumber = -2 视为 native -> " + new StackTraceElement("com.example.Demo", "fast", "Demo.java", -2).isNativeMethod());
        System.out.println("fileName = null, lineNumber = -1 -> " + new StackTraceElement("com.example.Demo", "run", null, -1));
        try {
            new StackTraceElement(null, "run", "Demo.java", 1);
        } catch (NullPointerException ex) {
            System.out.println("declaringClass 为 null -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }
        try {
            new StackTraceElement("com.example.Demo", null, "Demo.java", 1);
        } catch (NullPointerException ex) {
            System.out.println("methodName 为 null -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }

        section("getClassName");
        StackTraceElement classEl = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
        System.out.println("getClassName() -> " + classEl.getClassName());
        StackTraceElement realEl = new RuntimeException("x").getStackTrace()[0];
        System.out.println("真实栈帧类名 -> " + realEl.getClassName());
        System.out.println("是 Throwable.getStackTrace() 的首元素 -> " + (realEl instanceof StackTraceElement));

        section("getMethodName");
        StackTraceElement methodEl = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
        System.out.println("getMethodName() -> " + methodEl.getMethodName());
        try {
            new Boom();
        } catch (IllegalStateException ex) {
            System.out.println("构造器栈帧的方法名 -> " + ex.getStackTrace()[0].getMethodName());
        }
        try {
            helper();
        } catch (RuntimeException ex) {
            System.out.println("普通方法栈帧的方法名 -> " + ex.getStackTrace()[0].getMethodName());
        }

        section("getFileName");
        StackTraceElement fileEl = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
        System.out.println("getFileName() -> " + fileEl.getFileName());
        StackTraceElement noFile = new StackTraceElement("com.example.Demo", "run", null, -1);
        System.out.println("文件名不可用时 -> " + noFile.getFileName());
        StackTraceElement realFileEl = new RuntimeException("x").getStackTrace()[0];
        System.out.println("真实栈帧的文件名 -> " + realFileEl.getFileName());

        section("getLineNumber");
        StackTraceElement lineEl = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
        System.out.println("getLineNumber() -> " + lineEl.getLineNumber());
        System.out.println("不可用传负数 -> " + new StackTraceElement("com.example.Demo", "run", "Demo.java", -1).getLineNumber());
        StackTraceElement realLineEl = new RuntimeException("x").getStackTrace()[0];
        System.out.println("真实栈帧行号为正 -> " + (realLineEl.getLineNumber() > 0));

        section("isNativeMethod");
        StackTraceElement nativeEl = new StackTraceElement("java.lang.Object", "hashCode", null, -2);
        StackTraceElement javaEl = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
        System.out.println("lineNumber == -2 -> " + nativeEl.isNativeMethod());
        System.out.println("普通方法 -> " + javaEl.isNativeMethod());
        System.out.println("lineNumber == -1 不算 native -> " + new StackTraceElement("com.example.Demo", "run", "Demo.java", -1).isNativeMethod());

        section("toString");
        System.out.println(new StackTraceElement("MyClass", "mash", "MyClass.java", 9));
        System.out.println(new StackTraceElement("MyClass", "mash", "MyClass.java", -1));
        System.out.println(new StackTraceElement("MyClass", "mash", null, -1));
        System.out.println(new StackTraceElement("MyClass", "mash", null, -2));

        section("equals");
        StackTraceElement a = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
        StackTraceElement b = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
        System.out.println("四个字段都相同 -> " + a.equals(b));
        System.out.println("行号不同 -> " + a.equals(new StackTraceElement("com.example.Demo", "run", "Demo.java", 43)));
        System.out.println("文件名不同 -> " + a.equals(new StackTraceElement("com.example.Demo", "run", "Other.java", 42)));
        System.out.println("方法名不同 -> " + a.equals(new StackTraceElement("com.example.Demo", "walk", "Demo.java", 42)));
        System.out.println("类名不同 -> " + a.equals(new StackTraceElement("com.example.Other", "run", "Demo.java", 42)));
        System.out.println("与 null 比较 -> " + a.equals(null));
        System.out.println("与其它类型比较 -> " + a.equals("com.example.Demo.run(Demo.java:42)"));
        StackTraceElement n1 = new StackTraceElement("com.example.Demo", "run", null, -1);
        StackTraceElement n2 = new StackTraceElement("com.example.Demo", "run", null, -1);
        System.out.println("fileName 都为 null 也相等 -> " + n1.equals(n2));

        section("hashCode");
        StackTraceElement h1 = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
        StackTraceElement h2 = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
        System.out.println("equals 为 true 则 hashCode 相等 -> " + (h1.equals(h2) && h1.hashCode() == h2.hashCode()));
        System.out.println("对同一对象重复调用结果稳定 -> " + (h1.hashCode() == h1.hashCode()));
        StackTraceElement nullable = new StackTraceElement("com.example.Demo", "run", null, -1);
        System.out.println("fileName 为 null 时也可计算 -> " + (nullable.hashCode() == nullable.hashCode()));

        section("class");
        Throwable thrown = new RuntimeException("boom");
        StackTraceElement[] frames = thrown.getStackTrace();
        System.out.println("getStackTrace() 返回 StackTraceElement[] -> " + (frames instanceof StackTraceElement[]));
        System.out.println("首元素是 StackTraceElement -> " + (frames[0] instanceof StackTraceElement));
        System.out.println("首元素类名 -> " + frames[0].getClassName());
        System.out.println("首元素方法名 -> " + frames[0].getMethodName());
        System.out.println("首元素文件名 -> " + frames[0].getFileName());
    }
}
