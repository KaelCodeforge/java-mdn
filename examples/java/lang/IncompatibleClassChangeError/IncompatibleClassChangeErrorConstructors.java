/**
 * IncompatibleClassChangeError 的构造器示例。
 */
public class IncompatibleClassChangeErrorConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        IncompatibleClassChangeError noArg = new IncompatibleClassChangeError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());

        section("constructors-message");
        IncompatibleClassChangeError withMessage =
                new IncompatibleClassChangeError("方法已从静态改为实例方法");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        IncompatibleClassChangeError nullMessage = new IncompatibleClassChangeError((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("等同于不带消息 -> " + (nullMessage.getMessage() == null));

        section("constructors-caught-as-linkage-error");
        try {
            throw new IncompatibleClassChangeError("类定义不兼容");
        } catch (LinkageError e) {
            System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
        }
    }
}
