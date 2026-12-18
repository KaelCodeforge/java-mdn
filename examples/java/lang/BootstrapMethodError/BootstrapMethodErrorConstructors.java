/**
 * BootstrapMethodError 的构造器示例。
 */
public class BootstrapMethodErrorConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        BootstrapMethodError noArg = new BootstrapMethodError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        BootstrapMethodError withMessage = new BootstrapMethodError("找不到 bootstrap 方法");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-message-cause");
        IllegalStateException root = new IllegalStateException("目标类型不匹配");
        BootstrapMethodError withCause = new BootstrapMethodError("bootstrap 失败", root);
        System.out.println("getMessage() -> " + withCause.getMessage());
        System.out.println("getCause() == root -> " + (withCause.getCause() == root));
        BootstrapMethodError nullCause = new BootstrapMethodError("bootstrap 失败", null);
        System.out.println("cause 为 null 时 getMessage() -> " + nullCause.getMessage());
        System.out.println("cause 为 null 时 getCause() -> " + nullCause.getCause());

        section("constructors-cause");
        BootstrapMethodError wrapped = new BootstrapMethodError(root);
        System.out.println("getMessage() -> " + wrapped.getMessage());
        System.out.println("getCause() == root -> " + (wrapped.getCause() == root));
        BootstrapMethodError nullCauseOnly = new BootstrapMethodError((Throwable) null);
        System.out.println("cause 为 null 时 getMessage() -> " + nullCauseOnly.getMessage());
        System.out.println("cause 为 null 时 getCause() -> " + nullCauseOnly.getCause());

        section("constructors-catch");
        try {
            throw new BootstrapMethodError("直接抛出");
        } catch (LinkageError e) {
            System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}
