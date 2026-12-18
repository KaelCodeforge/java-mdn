/**
 * VirtualMachineError 类页示例。
 */
public class VirtualMachineErrorJob106 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class SimulatedVmFailure extends VirtualMachineError {
        SimulatedVmFailure(String message) {
            super(message);
        }

        SimulatedVmFailure(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public static void main(String[] args) {
        section("abstract-parent");
        VirtualMachineError vmError = new SimulatedVmFailure("模拟虚拟机故障");
        System.out.println("父类 -> " + vmError.getClass().getSuperclass().getName());
        System.out.println("更上层 -> " + vmError.getClass().getSuperclass().getSuperclass().getName());
        System.out.println("是 Error -> " + (vmError instanceof Error));
        Object asObject = vmError;
        System.out.println("是 Exception -> " + (asObject instanceof Exception));

        section("known-subclasses");
        System.out.println("OutOfMemoryError -> "
                + (new OutOfMemoryError("heap") instanceof VirtualMachineError));
        System.out.println("StackOverflowError -> "
                + (new StackOverflowError("stack") instanceof VirtualMachineError));
        System.out.println("InternalError -> "
                + (new InternalError("internal") instanceof VirtualMachineError));
        System.out.println("UnknownError -> "
                + (new UnknownError("unknown") instanceof VirtualMachineError));

        section("throw-and-catch");
        try {
            throw new SimulatedVmFailure("虚拟机资源耗尽", new OutOfMemoryError("no memory"));
        } catch (VirtualMachineError e) {
            System.out.println("按 VirtualMachineError 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
            System.out.println("cause -> " + e.getCause().getClass().getName());
        }
    }
}
