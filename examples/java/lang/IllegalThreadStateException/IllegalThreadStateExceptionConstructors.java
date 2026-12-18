/**
 * IllegalThreadStateException 的构造器示例。
 */
public class IllegalThreadStateExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        IllegalThreadStateException noArg = new IllegalThreadStateException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());

        section("constructors-message");
        IllegalThreadStateException withMessage = new IllegalThreadStateException("线程已经启动，不能重复 start");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        IllegalThreadStateException nullMessage = new IllegalThreadStateException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("等同于不带消息 -> " + (nullMessage.getMessage() == null));

        section("constructors-unchecked");
        try {
            throw new IllegalThreadStateException("状态不对");
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
        }
    }
}
