/**
 * UnknownError 的基本用法示例。
 */
public class UnknownErrorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("manual-throw");
        try {
            throw new UnknownError("虚拟机内部出现未知严重异常");
        } catch (VirtualMachineError e) {
            System.out.println("捕获类型 -> " + e.getClass().getName());
            System.out.println("是 Error -> " + (e instanceof Error));
            System.out.println("getMessage() -> " + e.getMessage());
        }

        section("wrap-cause");
        IllegalStateException root = new IllegalStateException("底层状态异常");
        UnknownError wrapped = new UnknownError("未知错误");
        wrapped.initCause(root);
        System.out.println("getMessage() -> " + wrapped.getMessage());
        System.out.println("getCause() == root -> " + (wrapped.getCause() == root));

        section("hierarchy");
        System.out.println("直接父类 -> " + UnknownError.class.getSuperclass().getName());
        System.out.println("祖父类 -> " + UnknownError.class.getSuperclass().getSuperclass().getName());
    }
}
