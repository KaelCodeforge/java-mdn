/**
 * InternalError 的构造器示例。
 */
public class InternalErrorConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        InternalError noArg = new InternalError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());

        section("constructors-message");
        InternalError withMessage = new InternalError("虚拟机内部错误");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-message-cause");
        IllegalStateException root = new IllegalStateException("底层状态异常");
        InternalError withCause = new InternalError("内部错误", root);
        System.out.println("getMessage() -> " + withCause.getMessage());
        System.out.println("getCause() == root -> " + (withCause.getCause() == root));
        InternalError nullCause = new InternalError("内部错误", null);
        System.out.println("cause 传 null 时 getCause() -> " + nullCause.getCause());

        section("constructors-cause");
        InternalError wrapped = new InternalError(root);
        System.out.println("getMessage() -> " + wrapped.getMessage());
        System.out.println("getCause() == root -> " + (wrapped.getCause() == root));
        InternalError nullCauseOnly = new InternalError((Throwable) null);
        System.out.println("cause 传 null 时 getMessage() -> " + nullCauseOnly.getMessage());

        section("constructors-unchecked");
        try {
            throw new InternalError("直接抛出");
        } catch (VirtualMachineError e) {
            System.out.println("按 VirtualMachineError 捕获 -> " + e.getClass().getName());
        }
    }
}
