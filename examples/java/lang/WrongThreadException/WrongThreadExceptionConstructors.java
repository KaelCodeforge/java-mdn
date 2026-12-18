// @require-jdk 21
/**
 * WrongThreadException 的四个构造器示例。
 */
public class WrongThreadExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        WrongThreadException noArg = new WrongThreadException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        WrongThreadException withMessage = new WrongThreadException("不允许的线程访问");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-message-cause");
        IllegalStateException root = new IllegalStateException("线程归属检查失败");
        WrongThreadException withCause = new WrongThreadException("在不允许的线程里访问", root);
        System.out.println("getMessage() -> " + withCause.getMessage());
        System.out.println("getCause() == root -> " + (withCause.getCause() == root));
        WrongThreadException nullCause = new WrongThreadException("在不允许的线程里访问", null);
        System.out.println("cause 传 null 时 getMessage() -> " + nullCause.getMessage());
        System.out.println("cause 传 null 时 getCause() -> " + nullCause.getCause());

        section("constructors-cause");
        WrongThreadException causeOnly = new WrongThreadException(root);
        System.out.println("getMessage() -> " + causeOnly.getMessage());
        System.out.println("getCause() == root -> " + (causeOnly.getCause() == root));

        section("constructors-null-message");
        WrongThreadException nullMessage = new WrongThreadException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("消息允许为 null -> " + (nullMessage.getMessage() == null));
    }
}
