/**
 * Error 的构造器示例。
 */
public class ErrorConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class SuppressedOffError extends Error {
        SuppressedOffError(String message, Throwable cause) {
            super(message, cause, false, false);
        }
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        Error noArg = new Error();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        Error withMessage = new Error("内存不足");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("getCause()   -> " + withMessage.getCause());
        withMessage.initCause(new IllegalStateException("之后补原因"));
        System.out.println("initCause 之后 -> " + withMessage.getCause());

        section("constructors-message-cause");
        IllegalStateException root = new IllegalStateException("根因");
        Error withBoth = new Error("外层错误", root);
        System.out.println("getMessage() -> " + withBoth.getMessage());
        System.out.println("cause 是传入对象 -> " + (withBoth.getCause() == root));
        Error nullCause = new Error("没有原因", null);
        System.out.println("cause 传 null -> " + nullCause.getCause());

        section("constructors-cause");
        Error fromCause = new Error(root);
        System.out.println("消息取自 cause.toString() -> " + fromCause.getMessage());
        System.out.println("cause 是传入对象 -> " + (fromCause.getCause() == root));
        Error nullOnly = new Error((Throwable) null);
        System.out.println("cause 为 null 时消息 -> " + nullOnly.getMessage());

        section("constructors-protected");
        SuppressedOffError immutable = new SuppressedOffError("不可变错误", root);
        immutable.addSuppressed(new IllegalStateException("被忽略"));
        immutable.setStackTrace(new StackTraceElement[] {
                new StackTraceElement("Fake", "call", "Fake.java", 1)});
        System.out.println("消息 -> " + immutable.getMessage());
        System.out.println("cause 是传入对象 -> " + (immutable.getCause() == root));
        System.out.println("禁用抑制后 suppressed 长度 -> " + immutable.getSuppressed().length);
        System.out.println("栈回溯不可写后长度 -> " + immutable.getStackTrace().length);
    }
}
