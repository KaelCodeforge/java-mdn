/**
 * InstantiationError 的构造器示例。
 */
public class InstantiationErrorConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        InstantiationError noArg = new InstantiationError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());

        section("constructors-message");
        InstantiationError withMessage = new InstantiationError("试图 new 一个接口");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        InstantiationError nullMessage = new InstantiationError((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("等同于不带消息 -> " + (nullMessage.getMessage() == null));

        section("constructors-caught-as-incompatible-class-change");
        try {
            throw new InstantiationError("抽象类不可实例化");
        } catch (IncompatibleClassChangeError e) {
            System.out.println("按 IncompatibleClassChangeError 捕获 -> " + e.getClass().getName());
        }
    }
}
