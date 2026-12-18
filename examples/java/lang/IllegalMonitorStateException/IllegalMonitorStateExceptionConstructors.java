/**
 * IllegalMonitorStateException 的构造器示例。
 */
public class IllegalMonitorStateExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        IllegalMonitorStateException noArg = new IllegalMonitorStateException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        IllegalMonitorStateException withMessage = new IllegalMonitorStateException("调用 wait 前必须持有对象监视器");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        IllegalMonitorStateException nullMessage = new IllegalMonitorStateException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("等同于不带消息的构造器 -> " + (nullMessage.getMessage() == null));

        section("constructors-unchecked");
        try {
            throw new IllegalMonitorStateException("没有持有锁");
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
        }
    }
}
