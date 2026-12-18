/**
 * NoSuchFieldError 的构造器示例。
 */
public class NoSuchFieldErrorConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        NoSuchFieldError noArg = new NoSuchFieldError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        NoSuchFieldError withMessage = new NoSuchFieldError("字段 count 不存在");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);
        System.out.println("getCause()   -> " + withMessage.getCause());

        section("constructors-null-message");
        NoSuchFieldError nullMessage = new NoSuchFieldError((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("toString()   -> " + nullMessage);

        section("constructors-catch");
        try {
            throw new NoSuchFieldError("运行时找不到字段");
        } catch (IncompatibleClassChangeError e) {
            System.out.println("按 IncompatibleClassChangeError 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("constructors-catch-as-error");
        try {
            throw new NoSuchFieldError();
        } catch (Error e) {
            System.out.println("按 Error 捕获 -> " + e.getClass().getName());
        }
    }
}
