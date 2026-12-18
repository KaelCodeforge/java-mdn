/**
 * VerifyError 的构造器示例。
 */
public class VerifyErrorConstructorsJob106 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        VerifyError noArg = new VerifyError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        VerifyError withMessage = new VerifyError("Bad type on operand stack");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        VerifyError nullMessage = new VerifyError((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());

        section("constructors-throw");
        try {
            throw new VerifyError("模拟类文件校验失败");
        } catch (LinkageError e) {
            System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
        }
    }
}
