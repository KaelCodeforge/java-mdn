/**
 * ArrayStoreException 的构造器示例。
 */
public class ArrayStoreExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        ArrayStoreException noArg = new ArrayStoreException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        ArrayStoreException withMessage = new ArrayStoreException("不能存入该类型的元素");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        ArrayStoreException nullMessage = new ArrayStoreException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());

        section("constructors-unchecked");
        try {
            throw new ArrayStoreException("直接抛出");
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
        }
    }
}
