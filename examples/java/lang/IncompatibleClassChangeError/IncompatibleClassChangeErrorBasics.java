/**
 * IncompatibleClassChangeError：类定义发生不兼容变更时的错误示例。
 */
public class IncompatibleClassChangeErrorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("manual-throw");
        try {
            throw new IncompatibleClassChangeError("类定义发生了不兼容变更");
        } catch (LinkageError e) {
            System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
            System.out.println("是 Error -> " + (e instanceof Error));
        }

        section("hierarchy");
        IncompatibleClassChangeError error = new IncompatibleClassChangeError();
        System.out.println("直接父类 -> " + error.getClass().getSuperclass().getName());
        System.out.println("祖父类 -> " + error.getClass().getSuperclass().getSuperclass().getName());

        section("caught-as-error");
        try {
            throw new IncompatibleClassChangeError();
        } catch (Error e) {
            System.out.println("按 Error 捕获 -> " + e.getClass().getSimpleName());
            System.out.println("getMessage() -> " + e.getMessage());
        }
    }
}
