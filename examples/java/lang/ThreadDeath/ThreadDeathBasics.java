/**
 * ThreadDeath 的基本用法示例。
 */
public class ThreadDeathBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static void abort() {
        throw new ThreadDeath();
    }

    public static void main(String[] args) {
        section("manual-throw");
        try {
            throw new ThreadDeath();
        } catch (ThreadDeath e) {
            System.out.println("捕获类型 -> " + e.getClass().getName());
            System.out.println("是 Error -> " + (e instanceof Error));
            System.out.println("是 Exception 子类 -> "
                    + Exception.class.isAssignableFrom(ThreadDeath.class));
            System.out.println("getMessage() -> " + e.getMessage());
        }

        section("cleanup-and-rethrow");
        try {
            try {
                abort();
            } catch (ThreadDeath e) {
                System.out.println("内层捕获并清理资源");
                throw e;
            }
        } catch (ThreadDeath e) {
            System.out.println("重新抛出后由外层接住 -> " + e.getClass().getSimpleName());
        }

        section("hierarchy");
        System.out.println("直接父类 -> " + ThreadDeath.class.getSuperclass().getName());
        System.out.println("祖父类 -> " + ThreadDeath.class.getSuperclass().getSuperclass().getName());
        System.out.println("不是 Exception 子类 -> "
                + !Exception.class.isAssignableFrom(ThreadDeath.class));
    }
}
