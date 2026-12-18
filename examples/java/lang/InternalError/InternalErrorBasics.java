/**
 * InternalError：虚拟机内部错误示例。
 */
public class InternalErrorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("manual-throw");
        try {
            throw new InternalError("虚拟机内部断言失败");
        } catch (VirtualMachineError e) {
            System.out.println("按 VirtualMachineError 捕获 -> " + e.getClass().getName());
            System.out.println("是 Error -> " + (e instanceof Error));
            System.out.println("消息 -> " + e.getMessage());
        }

        section("hierarchy");
        InternalError error = new InternalError();
        System.out.println("直接父类 -> " + error.getClass().getSuperclass().getName());
        System.out.println("祖父类 -> " + error.getClass().getSuperclass().getSuperclass().getName());

        section("wrap-cause");
        IllegalStateException cause = new IllegalStateException("底层状态异常");
        InternalError wrapped = new InternalError("内部错误", cause);
        System.out.println("getCause() == cause -> " + (wrapped.getCause() == cause));
        System.out.println("getMessage() -> " + wrapped.getMessage());

        section("caught-as-error");
        try {
            throw new InternalError();
        } catch (Error e) {
            System.out.println("按 Error 捕获 -> " + e.getClass().getSimpleName());
            System.out.println("getMessage() -> " + e.getMessage());
        }
    }
}
