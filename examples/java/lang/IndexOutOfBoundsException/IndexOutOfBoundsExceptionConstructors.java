/**
 * IndexOutOfBoundsException 的构造器示例。
 */
public class IndexOutOfBoundsExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        IndexOutOfBoundsException noArg = new IndexOutOfBoundsException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());

        section("constructors-message");
        IndexOutOfBoundsException withMessage = new IndexOutOfBoundsException("下标 5 超出范围");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        IndexOutOfBoundsException nullMessage = new IndexOutOfBoundsException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("等同于不带消息 -> " + (nullMessage.getMessage() == null));

        section("constructors-unchecked");
        try {
            throw new IndexOutOfBoundsException("越界");
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
        }
    }
}
