/**
 * ThreadDeath 的构造器示例。
 */
public class ThreadDeathConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        ThreadDeath error = new ThreadDeath();
        System.out.println("直接父类 -> " + error.getClass().getSuperclass().getName());
        System.out.println("getMessage() -> " + error.getMessage());
        System.out.println("getCause()   -> " + error.getCause());
        System.out.println("toString()   -> " + error);
        System.out.println("带有调用栈 -> " + (error.getStackTrace().length > 0));

        section("constructors-catch-as-error");
        try {
            throw new ThreadDeath();
        } catch (Error e) {
            System.out.println("按 Error 捕获 -> " + e.getClass().getSimpleName());
        }

        section("constructors-catch-as-thread-death");
        try {
            throw new ThreadDeath();
        } catch (ThreadDeath e) {
            System.out.println("按 ThreadDeath 捕获 -> " + e.getClass().getName());
            System.out.println("getMessage() -> " + e.getMessage());
        }
    }
}
