/**
 * StackOverflowError 的构造器示例。
 */
public class StackOverflowErrorConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        StackOverflowError noArg = new StackOverflowError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        StackOverflowError withMessage = new StackOverflowError("递归过深导致栈溢出");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        StackOverflowError nullMessage = new StackOverflowError((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());

        section("constructors-catch");
        try {
            throw new StackOverflowError("手工构造");
        } catch (VirtualMachineError e) {
            System.out.println("按 VirtualMachineError 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}
