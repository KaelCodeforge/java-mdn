/**
 * ArrayIndexOutOfBoundsException 的构造器示例。
 */
public class ArrayIndexOutOfBoundsExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        ArrayIndexOutOfBoundsException noArg = new ArrayIndexOutOfBoundsException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        ArrayIndexOutOfBoundsException withMessage =
                new ArrayIndexOutOfBoundsException("下标不能为负数");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-index");
        ArrayIndexOutOfBoundsException withIndex = new ArrayIndexOutOfBoundsException(5);
        System.out.println("getMessage() -> " + withIndex.getMessage());
        System.out.println("toString()   -> " + withIndex);

        section("constructors-null-message");
        ArrayIndexOutOfBoundsException nullMessage =
                new ArrayIndexOutOfBoundsException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());

        section("constructors-catch");
        try {
            throw new ArrayIndexOutOfBoundsException(2);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("按 IndexOutOfBoundsException 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}
