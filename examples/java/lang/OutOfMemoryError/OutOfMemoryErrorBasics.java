/**
 * OutOfMemoryError 类页示例。
 */
public class OutOfMemoryErrorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("construct-and-throw");
        OutOfMemoryError oom = new OutOfMemoryError("模拟堆内存耗尽");
        System.out.println("getMessage() -> " + oom.getMessage());
        System.out.println("getCause()   -> " + oom.getCause());
        System.out.println("toString()   -> " + oom);

        section("type-hierarchy");
        OutOfMemoryError direct = new OutOfMemoryError();
        System.out.println("是 VirtualMachineError -> " + (direct instanceof VirtualMachineError));
        System.out.println("是 Error             -> " + (direct instanceof Error));
        System.out.println("是 Throwable         -> " + (direct instanceof Throwable));
        System.out.println("是 Exception         -> " + ((Object) direct instanceof Exception));

        section("catch-error");
        try {
            throw new OutOfMemoryError("堆空间不足");
        } catch (OutOfMemoryError e) {
            System.out.println("按 OutOfMemoryError 捕获 -> " + e.getMessage());
        }

        section("catch-virtual-machine-error");
        try {
            throw new OutOfMemoryError("虚拟机内部错误");
        } catch (VirtualMachineError e) {
            System.out.println("按 VirtualMachineError 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("manual-stack-trace");
        OutOfMemoryError manual = new OutOfMemoryError("手工构造");
        System.out.println("手工构造的栈轨迹非空 -> " + (manual.getStackTrace().length > 0));
        manual.setStackTrace(new StackTraceElement[0]);
        System.out.println("清空后栈轨迹长度 -> " + manual.getStackTrace().length);
    }
}
