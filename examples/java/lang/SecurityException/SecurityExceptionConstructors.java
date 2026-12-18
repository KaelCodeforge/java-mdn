/**
 * SecurityException 的构造器示例。
 */
public class SecurityExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        SecurityException noArg = new SecurityException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        SecurityException withMessage = new SecurityException("无权访问该资源");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-message-cause");
        IllegalStateException root = new IllegalStateException("底层安全检查失败");
        SecurityException withCause = new SecurityException("访问被拒绝", root);
        System.out.println("getMessage() -> " + withCause.getMessage());
        System.out.println("getCause() == root -> " + (withCause.getCause() == root));
        SecurityException nullCause = new SecurityException("访问被拒绝", null);
        System.out.println("cause 传 null 时 getCause() -> " + nullCause.getCause());

        section("constructors-cause");
        SecurityException wrapped = new SecurityException(root);
        System.out.println("getMessage() -> " + wrapped.getMessage());
        System.out.println("getCause() == root -> " + (wrapped.getCause() == root));
        SecurityException nullCauseOnly = new SecurityException((Throwable) null);
        System.out.println("cause 传 null 时 getMessage() -> " + nullCauseOnly.getMessage());

        section("constructors-catch");
        try {
            throw new SecurityException("直接抛出");
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}
