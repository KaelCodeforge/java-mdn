/**
 * VirtualMachineError 的构造器示例。
 */
public class VirtualMachineErrorConstructorsJob106 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class VirtualMachineErrorSubclass extends VirtualMachineError {
        VirtualMachineErrorSubclass() {
            super();
        }

        VirtualMachineErrorSubclass(String message) {
            super(message);
        }

        VirtualMachineErrorSubclass(String message, Throwable cause) {
            super(message, cause);
        }

        VirtualMachineErrorSubclass(Throwable cause) {
            super(cause);
        }
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        VirtualMachineErrorSubclass noArg = new VirtualMachineErrorSubclass();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());

        section("constructors-message");
        VirtualMachineErrorSubclass withMessage = new VirtualMachineErrorSubclass("虚拟机内部错误");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString() 末尾 -> "
                + withMessage.toString().endsWith(": 虚拟机内部错误"));

        section("constructors-message-cause");
        Throwable root = new OutOfMemoryError("no memory");
        VirtualMachineErrorSubclass withBoth = new VirtualMachineErrorSubclass("资源耗尽", root);
        System.out.println("getMessage() -> " + withBoth.getMessage());
        System.out.println("cause 是 root -> " + (withBoth.getCause() == root));

        section("constructors-cause-only");
        VirtualMachineErrorSubclass causeOnly = new VirtualMachineErrorSubclass(root);
        System.out.println("getMessage() -> " + causeOnly.getMessage());
        System.out.println("消息等于 cause.toString() -> "
                + causeOnly.getMessage().equals(root.toString()));
        System.out.println("getCause() == root -> " + (causeOnly.getCause() == root));

        section("constructors-null-cause");
        VirtualMachineErrorSubclass nullCause = new VirtualMachineErrorSubclass("无原因", null);
        System.out.println("getMessage() -> " + nullCause.getMessage());
        System.out.println("getCause() -> " + nullCause.getCause());

        section("constructors-unchecked");
        try {
            throw new VirtualMachineErrorSubclass("直接抛出");
        } catch (Error e) {
            System.out.println("按 Error 捕获 -> " + e.getClass().getSuperclass().getName());
        }
    }
}
