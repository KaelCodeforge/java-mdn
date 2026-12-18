/**
 * StackOverflowError 的基本用法示例。
 */
public class StackOverflowErrorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static int recurse(int depth) {
        return recurse(depth + 1) + 1;
    }

    public static void main(String[] args) {
        section("deep-recursion");
        try {
            recurse(0);
        } catch (StackOverflowError e) {
            System.out.println("捕获类型 -> " + e.getClass().getName());
            System.out.println("是 VirtualMachineError -> " + (e instanceof VirtualMachineError));
            System.out.println("是 Error -> " + (e instanceof Error));
            System.out.println("不是 Exception 子类 -> "
                    + !Exception.class.isAssignableFrom(StackOverflowError.class));
        }

        section("manual-throw");
        try {
            throw new StackOverflowError("调用栈过深");
        } catch (VirtualMachineError e) {
            System.out.println("按 VirtualMachineError 捕获 -> " + e.getClass().getSimpleName());
            System.out.println("getMessage() -> " + e.getMessage());
        }

        section("hierarchy");
        System.out.println("直接父类 -> " + StackOverflowError.class.getSuperclass().getName());
        System.out.println("祖父类 -> "
                + StackOverflowError.class.getSuperclass().getSuperclass().getName());
    }
}
