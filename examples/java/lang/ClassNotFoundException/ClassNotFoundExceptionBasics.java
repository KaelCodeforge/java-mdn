/**
 * ClassNotFoundException：类页、构造器、getCause() 与 getException()。
 */
public class ClassNotFoundExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("forName-missing-class");
        try {
            Class.forName("com.example.DoesNotExist");
        } catch (ClassNotFoundException e) {
            System.out.println("类名: " + e.getClass().getName());
            System.out.println("消息: " + e.getMessage());
            System.out.println("getCause(): " + e.getCause());
            System.out.println("getException(): " + e.getException());
        }

        ClassLoader loader = ClassLoader.getSystemClassLoader();
        try {
            loader.loadClass("com.example.AlsoMissing");
        } catch (ClassNotFoundException e) {
            System.out.println("loadClass 消息: " + e.getMessage());
        }

        section("constructors-no-arg");
        ClassNotFoundException noArg = new ClassNotFoundException();
        System.out.println("getMessage(): " + noArg.getMessage());
        System.out.println("getCause(): " + noArg.getCause());
        System.out.println("getException(): " + noArg.getException());
        System.out.println("toString(): " + noArg);

        section("constructors-message");
        ClassNotFoundException withMessage = new ClassNotFoundException("找不到 com.example.Missing");
        System.out.println("getMessage(): " + withMessage.getMessage());
        System.out.println("toString(): " + withMessage);
        System.out.println("getCause(): " + withMessage.getCause());

        section("constructors-message-cause");
        NoClassDefFoundError cause = new NoClassDefFoundError("com/example/Missing");
        ClassNotFoundException withCause = new ClassNotFoundException("加载失败", cause);
        System.out.println("getMessage(): " + withCause.getMessage());
        System.out.println("getException() 就是传入的对象: " + (withCause.getException() == cause));
        System.out.println("getCause() 就是传入的对象: " + (withCause.getCause() == cause));
        System.out.println("getException() 与 getCause() 返回同一个对象: " + (withCause.getException() == withCause.getCause()));

        section("init-cause-disallowed");
        try {
            new ClassNotFoundException("msg").initCause(new RuntimeException("x"));
        } catch (IllegalStateException e) {
            System.out.println("有消息构造器 initCause -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            new ClassNotFoundException().initCause(new RuntimeException("x"));
        } catch (IllegalStateException e) {
            System.out.println("无参构造器 initCause -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            new ClassNotFoundException("msg", new RuntimeException("x")).initCause(new RuntimeException("y"));
        } catch (IllegalStateException e) {
            System.out.println("带 cause 构造器 initCause -> " + e.getClass().getSimpleName());
        }

        section("getCause-scenarios");
        System.out.println("无 cause: " + new ClassNotFoundException() + " -> " + new ClassNotFoundException().getCause());
        ClassNotFoundException withNullCause = new ClassNotFoundException("m", null);
        System.out.println("显式传 null cause -> getCause(): " + withNullCause.getCause());
        Throwable realCause = new IllegalStateException("解析失败");
        ClassNotFoundException chained = new ClassNotFoundException("加载 com.example.Svc 失败", realCause);
        System.out.println("getCause().getMessage(): " + chained.getCause().getMessage());
        System.out.println("getCause() == getException(): " + (chained.getCause() == chained.getException()));
        System.out.println("getCause().getClass().getSimpleName(): " + chained.getCause().getClass().getSimpleName());

        section("getException-scenarios");
        System.out.println("无 saved exception -> " + new ClassNotFoundException("m").getException());
        ClassNotFoundException legacy = new ClassNotFoundException("legacy");
        System.out.println("仅带消息构造的实例 getException(): " + legacy.getException());
        ClassNotFoundException legacyChained = new ClassNotFoundException("加载失败", legacy);
        System.out.println("getException().getMessage(): " + legacyChained.getException().getMessage());
        System.out.println("getException() == getCause(): " + (legacyChained.getException() == legacyChained.getCause()));

        section("catch-as-ReflectiveOperationException");
        try {
            Class.forName("com.example.NoSuchType");
        } catch (ReflectiveOperationException e) {
            System.out.println("按 ReflectiveOperationException 捕获 -> " + e.getClass().getSimpleName());
            System.out.println("是受检异常，编译期由 throws 声明约束: " + (e instanceof Exception));
        }
    }
}
