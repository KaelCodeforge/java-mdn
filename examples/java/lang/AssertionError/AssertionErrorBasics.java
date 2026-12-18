/**
 * AssertionError 类页示例。
 */
public class AssertionErrorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("throw-and-catch");
        try {
            throw new AssertionError("余额不能为负");
        } catch (AssertionError e) {
            System.out.println("捕获 -> " + e.getClass().getName());
            System.out.println("getMessage() -> " + e.getMessage());
            System.out.println("是 Error -> " + (e instanceof Error));
            System.out.println("是 Exception -> " + Exception.class.isInstance(e));
        }

        section("primitive-message");
        try {
            throw new AssertionError(42);
        } catch (AssertionError e) {
            System.out.println("new AssertionError(42).getMessage() -> " + e.getMessage());
        }

        section("throwable-becomes-cause");
        IllegalStateException root = new IllegalStateException("底层状态错误");
        AssertionError wrapped = new AssertionError((Object) root);
        System.out.println("getMessage() -> " + wrapped.getMessage());
        System.out.println("getCause() == root -> " + (wrapped.getCause() == root));

        section("error-hierarchy");
        AssertionError error = new AssertionError();
        System.out.println("是 Throwable -> " + (error instanceof Throwable));
        System.out.println("是 Error -> " + (error instanceof Error));
    }
}
