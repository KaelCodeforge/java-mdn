/**
 * NoClassDefFoundError 类页与构造器页示例。
 */
public class NoClassDefFoundErrorBasics {

    static class BrokenConfig {
        static final int VALUE = load();

        static int load() {
            throw new IllegalStateException("配置加载失败");
        }
    }

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("initialization-failure");
        try {
            int value = BrokenConfig.VALUE;
            if (value < 0) {
                throw new AssertionError();
            }
        } catch (ExceptionInInitializerError e) {
            System.out.println("首次访问 -> " + e.getClass().getSimpleName());
        }
        try {
            int value = BrokenConfig.VALUE;
            if (value < 0) {
                throw new AssertionError();
            }
        } catch (NoClassDefFoundError e) {
            System.out.println("再次访问 -> " + e.getClass().getName());
            System.out.println("是 LinkageError -> " + (e instanceof LinkageError));
            System.out.println("是 Error -> " + (e instanceof Error));
        }

        section("throw-and-catch");
        try {
            throw new NoClassDefFoundError("找不到类的定义");
        } catch (LinkageError e) {
            System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
            System.out.println("getMessage() -> " + e.getMessage());
        }

        section("constructors-no-arg");
        NoClassDefFoundError noArg = new NoClassDefFoundError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        NoClassDefFoundError withMessage = new NoClassDefFoundError("com.example.Missing");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("getCause()   -> " + withMessage.getCause());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        NoClassDefFoundError nullMessage = new NoClassDefFoundError((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("等同于不带消息 -> " + (nullMessage.getMessage() == null));
    }
}
