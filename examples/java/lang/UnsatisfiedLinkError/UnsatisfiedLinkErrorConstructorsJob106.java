/**
 * UnsatisfiedLinkError 的构造器示例。
 */
public class UnsatisfiedLinkErrorConstructorsJob106 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        UnsatisfiedLinkError noArg = new UnsatisfiedLinkError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        UnsatisfiedLinkError withMessage = new UnsatisfiedLinkError("找不到本地方法实现");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        UnsatisfiedLinkError nullMessage = new UnsatisfiedLinkError((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());

        section("constructors-throw");
        try {
            throw new UnsatisfiedLinkError("模拟 native 方法缺少实现");
        } catch (LinkageError e) {
            System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
        }
    }
}
