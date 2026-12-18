/**
 * StringIndexOutOfBoundsException 的构造器示例。
 */
public class StringIndexOutOfBoundsExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        StringIndexOutOfBoundsException noArg = new StringIndexOutOfBoundsException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        StringIndexOutOfBoundsException withMessage =
                new StringIndexOutOfBoundsException("字符串下标非法");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-index");
        StringIndexOutOfBoundsException withIndex = new StringIndexOutOfBoundsException(7);
        System.out.println("getMessage() -> " + withIndex.getMessage());

        section("constructors-catch");
        try {
            throw new StringIndexOutOfBoundsException(2);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("按 IndexOutOfBoundsException 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}
