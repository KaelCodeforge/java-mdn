/**
 * OutOfMemoryError 的构造器示例。
 */
public class OutOfMemoryErrorConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        OutOfMemoryError noArg = new OutOfMemoryError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        OutOfMemoryError withMessage = new OutOfMemoryError("Java heap space");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("getCause()   -> " + withMessage.getCause());
        System.out.println("toString()   -> " + withMessage);
        System.out.println("是 Error -> " + (withMessage instanceof Error));

        section("constructors-message-in-catch");
        try {
            throw new OutOfMemoryError("无法为对象分配内存");
        } catch (Error e) {
            System.out.println("按 Error 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}
