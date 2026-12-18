/**
 * IllegalAccessException 的构造器示例。
 */
public class IllegalAccessExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        IllegalAccessException noArg = new IllegalAccessException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        IllegalAccessException withMessage = new IllegalAccessException("调用方无权访问私有成员");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        IllegalAccessException nullMessage = new IllegalAccessException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("等同于不带消息的构造器 -> " + (nullMessage.getMessage() == null));

        section("constructors-checked");
        try {
            throw new IllegalAccessException("作为受检异常抛出");
        } catch (IllegalAccessException e) {
            System.out.println("作为受检异常被捕获 -> " + e.getMessage());
            System.out.println("是 ReflectiveOperationException -> " + (e instanceof ReflectiveOperationException));
        }
    }
}
