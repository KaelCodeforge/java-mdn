/**
 * ArithmeticException 的构造器示例。
 */
public class ArithmeticExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        ArithmeticException noArg = new ArithmeticException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        ArithmeticException withMessage = new ArithmeticException("除数不能为 0");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        ArithmeticException nullMessage = new ArithmeticException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("等同于不带消息 -> " + (nullMessage.getMessage() == null));

        section("constructors-unchecked");
        try {
            throw new ArithmeticException("直接抛出");
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
        }
    }
}
