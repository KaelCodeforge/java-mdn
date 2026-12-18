/**
 * NoSuchFieldException 的构造器示例。
 */
public class NoSuchFieldExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        NoSuchFieldException noArg = new NoSuchFieldException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        NoSuchFieldException withMessage = new NoSuchFieldException("找不到字段 missing");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);
        System.out.println("getCause()   -> " + withMessage.getCause());

        section("constructors-null-message");
        NoSuchFieldException nullMessage = new NoSuchFieldException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("toString()   -> " + nullMessage);

        section("constructors-checked");
        try {
            throw new NoSuchFieldException("反射查找失败");
        } catch (ReflectiveOperationException e) {
            System.out.println("按 ReflectiveOperationException 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
            System.out.println("是受检异常 -> " + (e instanceof Exception));
        }

        section("constructors-exact-catch");
        try {
            throw new NoSuchFieldException();
        } catch (NoSuchFieldException e) {
            System.out.println("按 NoSuchFieldException 精确捕获 -> " + e.getClass().getSimpleName());
        }
    }
}
