/**
 * ExceptionInInitializerError：静态初始化失败时抛出的错误，以及它的构造器、getCause()、getException()。
 */
public class ExceptionInInitializerErrorBasics {

    static class BrokenConfig {
        static final int VALUE = load();

        static int load() {
            throw new IllegalStateException("配置文件缺失");
        }
    }

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("static-initializer-failure");
        ExceptionInInitializerError failure = null;
        try {
            int value = BrokenConfig.VALUE;
        } catch (ExceptionInInitializerError e) {
            failure = e;
        }
        System.out.println("抛出: " + failure.getClass().getName());
        System.out.println("getMessage(): " + failure.getMessage());
        System.out.println("getCause().getMessage(): " + failure.getCause().getMessage());
        System.out.println("getException() == getCause(): " + (failure.getException() == failure.getCause()));
        System.out.println("getCause() 类型: " + failure.getCause().getClass().getSimpleName());

        section("second-access-error");
        String secondAccess = "没有抛出";
        try {
            int value = BrokenConfig.VALUE;
        } catch (ExceptionInInitializerError e) {
            secondAccess = "再次得到 ExceptionInInitializerError";
        } catch (NoClassDefFoundError e) {
            secondAccess = "再次访问同一个类: " + e.getClass().getSimpleName();
        }
        System.out.println(secondAccess);

        section("constructors-no-arg");
        ExceptionInInitializerError noArg = new ExceptionInInitializerError();
        System.out.println("getMessage(): " + noArg.getMessage());
        System.out.println("getCause(): " + noArg.getCause());
        System.out.println("getException(): " + noArg.getException());
        System.out.println("toString(): " + noArg);

        section("constructors-message");
        ExceptionInInitializerError withMessage = new ExceptionInInitializerError("静态初始化失败");
        System.out.println("getMessage(): " + withMessage.getMessage());
        System.out.println("getCause(): " + withMessage.getCause());
        System.out.println("getException(): " + withMessage.getException());
        System.out.println("toString(): " + withMessage);

        section("constructors-throwable");
        IllegalStateException thrown = new IllegalStateException("初始化异常");
        ExceptionInInitializerError withThrown = new ExceptionInInitializerError(thrown);
        System.out.println("getMessage(): " + withThrown.getMessage());
        System.out.println("getException() == thrown: " + (withThrown.getException() == thrown));
        System.out.println("getCause() == thrown: " + (withThrown.getCause() == thrown));
        System.out.println("getCause().toString(): " + withThrown.getCause());

        section("init-cause-disallowed");
        try {
            new ExceptionInInitializerError().initCause(new RuntimeException("x"));
        } catch (IllegalStateException e) {
            System.out.println("无参构造器 initCause -> " + e.getClass().getSimpleName());
        }
        try {
            new ExceptionInInitializerError("msg").initCause(new RuntimeException("x"));
        } catch (IllegalStateException e) {
            System.out.println("String 构造器 initCause -> " + e.getClass().getSimpleName());
        }
        try {
            new ExceptionInInitializerError(new RuntimeException("x")).initCause(new RuntimeException("y"));
        } catch (IllegalStateException e) {
            System.out.println("Throwable 构造器 initCause -> " + e.getClass().getSimpleName());
        }

        section("getCause-scenarios");
        System.out.println("没有 saved throwable: " + new ExceptionInInitializerError("m").getCause());
        ExceptionInInitializerError stored = new ExceptionInInitializerError(thrown);
        System.out.println("getCause().getMessage(): " + stored.getCause().getMessage());
        System.out.println("getCause() 与 getException() 是同一对象: " + (stored.getCause() == stored.getException()));

        section("getException-scenarios");
        System.out.println("没有 saved throwable: " + new ExceptionInInitializerError().getException());
        System.out.println("仅消息构造器没有 saved throwable: " + new ExceptionInInitializerError("m").getException());
        ExceptionInInitializerError saved = new ExceptionInInitializerError(thrown);
        System.out.println("getException().getMessage(): " + saved.getException().getMessage());
        System.out.println("getException() == getCause(): " + (saved.getException() == saved.getCause()));
        System.out.println("是 LinkageError: " + (saved instanceof LinkageError));
    }
}
