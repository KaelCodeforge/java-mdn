/**
 * NullPointerException 的构造器示例。
 */
public class NullPointerExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        NullPointerException noArg = new NullPointerException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        NullPointerException withMessage = new NullPointerException("参数 name 不能为空");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);
        System.out.println("getCause()   -> " + withMessage.getCause());

        section("constructors-null-message");
        NullPointerException nullMessage = new NullPointerException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("toString()   -> " + nullMessage);

        section("constructors-unchecked");
        try {
            throw new NullPointerException("直接抛出");
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("constructors-exact-catch");
        try {
            throw new NullPointerException();
        } catch (NullPointerException e) {
            System.out.println("按 NullPointerException 精确捕获 -> " + e.getClass().getSimpleName());
        }
    }
}
