/**
 * BootstrapMethodError 类页示例。
 */
public class BootstrapMethodErrorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("throw-and-catch");
        try {
            throw new BootstrapMethodError("bootstrap 方法返回的目标类型不正确");
        } catch (BootstrapMethodError e) {
            System.out.println("捕获 -> " + e.getClass().getName());
            System.out.println("getMessage() -> " + e.getMessage());
            System.out.println("是 LinkageError -> " + (e instanceof LinkageError));
            System.out.println("是 Error -> " + (e instanceof Error));
        }

        section("not-an-exception");
        BootstrapMethodError error = new BootstrapMethodError();
        System.out.println("是 Exception -> " + Exception.class.isInstance(error));
        System.out.println("是 Throwable -> " + (error instanceof Throwable));

        section("wrap-cause");
        IllegalStateException root = new IllegalStateException("bootstrap 方法执行失败");
        BootstrapMethodError wrapped = new BootstrapMethodError(root);
        System.out.println("getMessage() -> " + wrapped.getMessage());
        System.out.println("getCause() == root -> " + (wrapped.getCause() == root));

        section("catch-as-linkage-error");
        try {
            throw new BootstrapMethodError("链接阶段失败");
        } catch (LinkageError e) {
            System.out.println("按 LinkageError 捕获 -> " + e.getMessage());
        }
    }
}
