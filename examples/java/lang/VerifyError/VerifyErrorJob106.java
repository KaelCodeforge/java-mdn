/**
 * VerifyError 类页示例。
 */
public class VerifyErrorJob106 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("hierarchy");
        VerifyError noArg = new VerifyError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("是 LinkageError -> " + (noArg instanceof LinkageError));
        System.out.println("是 Error -> " + (noArg instanceof Error));
        Object asObject = noArg;
        System.out.println("是 Exception -> " + (asObject instanceof Exception));

        section("with-message");
        VerifyError withMessage = new VerifyError("Expecting a stackmap frame at branch target 12");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("throw-and-catch");
        try {
            throw new VerifyError("字节码校验失败");
        } catch (LinkageError e) {
            System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}
