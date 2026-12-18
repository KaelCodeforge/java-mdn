/**
 * InstantiationError：用 new 实例化抽象类或接口时的错误示例。
 */
public class InstantiationErrorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("manual-throw");
        try {
            throw new InstantiationError("不能实例化抽象类或接口");
        } catch (IncompatibleClassChangeError e) {
            System.out.println("按 IncompatibleClassChangeError 捕获 -> " + e.getClass().getName());
            System.out.println("是 LinkageError -> " + (e instanceof LinkageError));
            System.out.println("消息 -> " + e.getMessage());
        }

        section("vs-instantiation-exception");
        Error error = new InstantiationError();
        Exception checked = new InstantiationException();
        System.out.println("InstantiationError 是 Error -> " + (error instanceof Error));
        System.out.println("InstantiationException 是 Exception -> " + (checked instanceof Exception));
        System.out.println("两者无继承关系 -> "
                + !InstantiationError.class.isAssignableFrom(InstantiationException.class)
                + " / " + !InstantiationException.class.isAssignableFrom(InstantiationError.class));

        section("caught-as-error");
        try {
            throw new InstantiationError();
        } catch (Error e) {
            System.out.println("按 Error 捕获 -> " + e.getClass().getSimpleName());
            System.out.println("getMessage() -> " + e.getMessage());
        }
    }
}
