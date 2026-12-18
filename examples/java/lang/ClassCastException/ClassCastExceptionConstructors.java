/**
 * ClassCastException 的构造器示例。
 */
public class ClassCastExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        ClassCastException noArg = new ClassCastException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        ClassCastException withMessage = new ClassCastException("类型不匹配");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        ClassCastException nullMessage = new ClassCastException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());

        section("constructors-unchecked");
        try {
            throw new ClassCastException("不能这样强转");
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
        }
    }
}
