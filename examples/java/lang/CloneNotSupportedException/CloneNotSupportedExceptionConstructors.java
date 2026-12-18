/**
 * CloneNotSupportedException 的构造器示例。
 */
public class CloneNotSupportedExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        CloneNotSupportedException noArg = new CloneNotSupportedException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        CloneNotSupportedException withMessage = new CloneNotSupportedException("对象不可克隆");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        CloneNotSupportedException nullMessage = new CloneNotSupportedException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());

        section("constructors-checked");
        try {
            throw new CloneNotSupportedException("受检异常需要捕获或声明");
        } catch (CloneNotSupportedException e) {
            System.out.println("按 CloneNotSupportedException 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}
