// @require-jdk 17
/**
 * IllegalCallerException 的四个构造器示例。
 */
public class IllegalCallerExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        IllegalCallerException noArg = new IllegalCallerException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        IllegalCallerException withMessage = new IllegalCallerException("不允许的调用方");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-message-cause");
        IllegalStateException root = new IllegalStateException("调用者检查失败");
        IllegalCallerException withCause = new IllegalCallerException("调用方不合法", root);
        System.out.println("getMessage() -> " + withCause.getMessage());
        System.out.println("getCause() == root -> " + (withCause.getCause() == root));
        IllegalCallerException nullCause = new IllegalCallerException("调用方不合法", null);
        System.out.println("cause 传 null 时 getMessage() -> " + nullCause.getMessage());
        System.out.println("cause 传 null 时 getCause() -> " + nullCause.getCause());

        section("constructors-cause");
        IllegalCallerException wrapped = new IllegalCallerException(root);
        System.out.println("getMessage() -> " + wrapped.getMessage());
        System.out.println("getCause() == root -> " + (wrapped.getCause() == root));
        IllegalCallerException nullCauseOnly = new IllegalCallerException((Throwable) null);
        System.out.println("cause 传 null 时 getMessage() -> " + nullCauseOnly.getMessage());
        System.out.println("cause 传 null 时 getCause() -> " + nullCauseOnly.getCause());

        section("constructors-null-message");
        IllegalCallerException nullMessage = new IllegalCallerException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("消息允许为 null -> " + (nullMessage.getMessage() == null));
    }
}
