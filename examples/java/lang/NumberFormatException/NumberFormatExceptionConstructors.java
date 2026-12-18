/**
 * NumberFormatException 的构造器示例。
 */
public class NumberFormatExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        NumberFormatException noArg = new NumberFormatException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        NumberFormatException withMessage = new NumberFormatException("For input string: \"abc\"");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);
        System.out.println("getCause()   -> " + withMessage.getCause());

        section("constructors-null-message");
        NumberFormatException nullMessage = new NumberFormatException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("toString()   -> " + nullMessage);

        section("constructors-catch");
        try {
            throw new NumberFormatException("非法数字: xyz");
        } catch (IllegalArgumentException e) {
            System.out.println("按 IllegalArgumentException 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("constructors-catch-as-runtime-exception");
        try {
            throw new NumberFormatException();
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
        }
    }
}
