/**
 * IllegalStateException 的四个构造器示例。
 */
public class IllegalStateExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        IllegalStateException noArg = new IllegalStateException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        IllegalStateException withMessage = new IllegalStateException("连接已关闭，不能发送数据");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-message-cause");
        java.io.IOException root = new java.io.IOException("管道断开");
        IllegalStateException withCause = new IllegalStateException("数据发送失败", root);
        System.out.println("getMessage() -> " + withCause.getMessage());
        System.out.println("getCause() == root -> " + (withCause.getCause() == root));
        IllegalStateException nullCause = new IllegalStateException("数据发送失败", null);
        System.out.println("cause 传 null 时 getMessage() -> " + nullCause.getMessage());
        System.out.println("cause 传 null 时 getCause() -> " + nullCause.getCause());

        section("constructors-cause");
        IllegalStateException wrapped = new IllegalStateException(root);
        System.out.println("getMessage() -> " + wrapped.getMessage());
        System.out.println("getCause() == root -> " + (wrapped.getCause() == root));
        IllegalStateException nullCauseOnly = new IllegalStateException((Throwable) null);
        System.out.println("cause 传 null 时 getMessage() -> " + nullCauseOnly.getMessage());
        System.out.println("cause 传 null 时 getCause() -> " + nullCauseOnly.getCause());

        section("constructors-unchecked");
        try {
            throw new IllegalStateException("当前状态不允许此操作");
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
        }
    }
}
