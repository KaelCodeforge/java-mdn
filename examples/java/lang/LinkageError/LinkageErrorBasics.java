/**
 * LinkageError 类页与构造器页示例。
 */
public class LinkageErrorBasics {

    static class IncompatibleVersionError extends LinkageError {
        IncompatibleVersionError(String message) {
            super(message);
        }
    }

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("subclass-and-catch");
        try {
            throw new IncompatibleVersionError("依赖的类在编译后发生了不兼容的改动");
        } catch (LinkageError e) {
            System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
            System.out.println("getMessage() -> " + e.getMessage());
            System.out.println("是 Error -> " + (e instanceof Error));
            System.out.println("是 Exception -> " + Exception.class.isInstance(e));
        }

        section("known-subclasses");
        LinkageError bootstrap = new BootstrapMethodError("bootstrap 方法失败");
        LinkageError noClass = new NoClassDefFoundError("找不到类定义");
        System.out.println("BootstrapMethodError 是 LinkageError -> " + (bootstrap instanceof LinkageError));
        System.out.println("NoClassDefFoundError 是 LinkageError -> " + (noClass instanceof LinkageError));

        section("throw-and-catch");
        try {
            throw new LinkageError("链接阶段失败");
        } catch (Throwable e) {
            System.out.println("按 Throwable 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("constructors-no-arg");
        LinkageError noArg = new LinkageError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        LinkageError withMessage = new LinkageError("类链接失败");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("getCause()   -> " + withMessage.getCause());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-message-cause");
        NoClassDefFoundError cause = new NoClassDefFoundError("缺少依赖类");
        LinkageError withBoth = new LinkageError("链接失败", cause);
        System.out.println("getMessage() -> " + withBoth.getMessage());
        System.out.println("getCause() == cause -> " + (withBoth.getCause() == cause));

        section("constructors-null-values");
        LinkageError nullMessage = new LinkageError((String) null);
        System.out.println("message 为 null 时 getMessage() -> " + nullMessage.getMessage());
        LinkageError nullCause = new LinkageError("链接失败", null);
        System.out.println("cause 为 null 时 getCause() -> " + nullCause.getCause());
        System.out.println("cause 为 null 时 getMessage() -> " + nullCause.getMessage());
    }
}
