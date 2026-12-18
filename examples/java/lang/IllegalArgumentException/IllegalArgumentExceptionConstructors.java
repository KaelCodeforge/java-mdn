/**
 * IllegalArgumentException 的四个构造器示例。
 */
public class IllegalArgumentExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        IllegalArgumentException noArg = new IllegalArgumentException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        IllegalArgumentException withMessage = new IllegalArgumentException("年龄不能为负数: -1");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-message-cause");
        IllegalStateException root = new IllegalStateException("底层校验失败");
        IllegalArgumentException withCause = new IllegalArgumentException("参数不合法", root);
        System.out.println("getMessage() -> " + withCause.getMessage());
        System.out.println("getCause() == root -> " + (withCause.getCause() == root));
        IllegalArgumentException nullCause = new IllegalArgumentException("参数不合法", null);
        System.out.println("cause 传 null 时 getMessage() -> " + nullCause.getMessage());
        System.out.println("cause 传 null 时 getCause() -> " + nullCause.getCause());

        section("constructors-cause");
        IllegalArgumentException wrapped = new IllegalArgumentException(root);
        System.out.println("getMessage() -> " + wrapped.getMessage());
        System.out.println("getCause() == root -> " + (wrapped.getCause() == root));
        IllegalArgumentException nullCauseOnly = new IllegalArgumentException((Throwable) null);
        System.out.println("cause 传 null 时 getMessage() -> " + nullCauseOnly.getMessage());
        System.out.println("cause 传 null 时 getCause() -> " + nullCauseOnly.getCause());

        section("constructors-unchecked");
        try {
            throw new IllegalArgumentException("直接抛出");
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
        }
    }
}
