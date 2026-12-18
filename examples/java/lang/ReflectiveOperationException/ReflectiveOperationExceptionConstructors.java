/**
 * ReflectiveOperationException 的构造器示例。
 */
public class ReflectiveOperationExceptionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        ReflectiveOperationException noArg = new ReflectiveOperationException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        ReflectiveOperationException withMessage = new ReflectiveOperationException("无法加载类");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("getCause()   -> " + withMessage.getCause());
        withMessage.initCause(new ClassNotFoundException("Target"));
        System.out.println("initCause 之后 -> " + withMessage.getCause());

        section("constructors-message-cause");
        IllegalStateException root = new IllegalStateException("根因");
        ReflectiveOperationException withBoth = new ReflectiveOperationException("反射调用失败", root);
        System.out.println("getMessage() -> " + withBoth.getMessage());
        System.out.println("cause 是传入对象 -> " + (withBoth.getCause() == root));
        ReflectiveOperationException nullCause = new ReflectiveOperationException("没有原因", null);
        System.out.println("cause 传 null -> " + nullCause.getCause());

        section("constructors-cause");
        ReflectiveOperationException fromCause = new ReflectiveOperationException(root);
        System.out.println("消息取自 cause.toString() -> " + fromCause.getMessage());
        System.out.println("cause 是传入对象 -> " + (fromCause.getCause() == root));
        ReflectiveOperationException nullOnly = new ReflectiveOperationException((Throwable) null);
        System.out.println("cause 为 null 时消息 -> " + nullOnly.getMessage());

        section("constructors-wrapping");
        try {
            Class.forName("com.example.NotExist");
        } catch (ClassNotFoundException original) {
            ReflectiveOperationException wrapped =
                    new ReflectiveOperationException("构建失败", original);
            System.out.println("包装后类型 -> " + wrapped.getClass().getSimpleName());
            System.out.println("getCause() 是原异常 -> " + (wrapped.getCause() == original));
        }
    }
}
