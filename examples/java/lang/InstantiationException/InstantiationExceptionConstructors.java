/**
 * InstantiationException 的构造器示例。
 */
public class InstantiationExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        InstantiationException noArg = new InstantiationException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());

        section("constructors-message");
        InstantiationException withMessage = new InstantiationException("抽象类无法实例化");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        InstantiationException nullMessage = new InstantiationException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("等同于不带消息 -> " + (nullMessage.getMessage() == null));

        section("constructors-checked");
        try {
            throw new InstantiationException("实例化失败");
        } catch (ReflectiveOperationException e) {
            System.out.println("按 ReflectiveOperationException 捕获 -> " + e.getClass().getName());
        }
    }
}
