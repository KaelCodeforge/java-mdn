/**
 * UnsupportedOperationException 的构造器示例。
 */
public class UnsupportedOperationExceptionConstructorsJob106 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        UnsupportedOperationException noArg = new UnsupportedOperationException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        UnsupportedOperationException withMessage =
                new UnsupportedOperationException("当前集合不支持 add");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-message-cause");
        Throwable root = new IllegalStateException("底层原因");
        UnsupportedOperationException withBoth = new UnsupportedOperationException("操作被拒绝", root);
        System.out.println("getMessage() -> " + withBoth.getMessage());
        System.out.println("cause 是 root -> " + (withBoth.getCause() == root));
        System.out.println("cause 的消息 -> " + withBoth.getCause().getMessage());

        section("constructors-cause-only");
        UnsupportedOperationException causeOnly = new UnsupportedOperationException(root);
        System.out.println("getMessage() -> " + causeOnly.getMessage());
        System.out.println("消息等于 cause.toString() -> "
                + causeOnly.getMessage().equals(root.toString()));
        System.out.println("getCause() == root -> " + (causeOnly.getCause() == root));

        section("constructors-null-cause");
        UnsupportedOperationException nullCause = new UnsupportedOperationException("无原因", null);
        System.out.println("getMessage() -> " + nullCause.getMessage());
        System.out.println("getCause() -> " + nullCause.getCause());
        UnsupportedOperationException nullCauseOnly = new UnsupportedOperationException((Throwable) null);
        System.out.println("仅传 null cause 时 getMessage() -> " + nullCauseOnly.getMessage());

        section("constructors-null-message");
        UnsupportedOperationException nullMessage = new UnsupportedOperationException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());

        section("constructors-unchecked");
        try {
            throw new UnsupportedOperationException("直接抛出");
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
        }
    }
}
