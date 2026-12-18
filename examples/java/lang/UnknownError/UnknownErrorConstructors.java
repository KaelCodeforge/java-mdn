/**
 * UnknownError 的构造器示例。
 */
public class UnknownErrorConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        UnknownError noArg = new UnknownError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        UnknownError withMessage = new UnknownError("虚拟机内部未知错误");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        UnknownError nullMessage = new UnknownError((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());

        section("constructors-catch");
        try {
            throw new UnknownError("直接抛出");
        } catch (VirtualMachineError e) {
            System.out.println("按 VirtualMachineError 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}
