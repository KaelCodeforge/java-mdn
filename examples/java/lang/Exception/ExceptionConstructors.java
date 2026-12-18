/**
 * Exception 的构造器示例。
 */
public class ExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class SuppressedOffException extends Exception {
        SuppressedOffException(String message, Throwable cause) {
            super(message, cause, false, false);
        }
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        Exception noArg = new Exception();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        Exception withMessage = new Exception("参数不合法");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("getCause()   -> " + withMessage.getCause());
        withMessage.initCause(new IllegalStateException("之后补原因"));
        System.out.println("initCause 之后 -> " + withMessage.getCause());

        section("constructors-message-cause");
        IllegalStateException root = new IllegalStateException("根因");
        Exception withBoth = new Exception("外层异常", root);
        System.out.println("getMessage() -> " + withBoth.getMessage());
        System.out.println("cause 是传入对象 -> " + (withBoth.getCause() == root));
        Exception nullCause = new Exception("没有原因", null);
        System.out.println("cause 传 null -> " + nullCause.getCause());

        section("constructors-cause");
        Exception fromCause = new Exception(root);
        System.out.println("消息取自 cause.toString() -> " + fromCause.getMessage());
        System.out.println("cause 是传入对象 -> " + (fromCause.getCause() == root));
        Exception nullOnly = new Exception((Throwable) null);
        System.out.println("cause 为 null 时消息 -> " + nullOnly.getMessage());

        section("constructors-protected");
        SuppressedOffException immutable = new SuppressedOffException("不可变异常", root);
        immutable.addSuppressed(new IllegalStateException("被忽略"));
        immutable.setStackTrace(new StackTraceElement[] {
                new StackTraceElement("Fake", "call", "Fake.java", 1)});
        System.out.println("消息 -> " + immutable.getMessage());
        System.out.println("cause 是传入对象 -> " + (immutable.getCause() == root));
        System.out.println("禁用抑制后 suppressed 长度 -> " + immutable.getSuppressed().length);
        System.out.println("栈回溯不可写后长度 -> " + immutable.getStackTrace().length);
    }
}
