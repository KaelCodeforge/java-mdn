// @require-jdk 21
import java.lang.reflect.Modifier;
import java.util.concurrent.atomic.AtomicReference;

/**
 * WrongThreadException 的类概述、抛出与捕获，以及跨线程访问被拒绝的示例。
 */
public class WrongThreadExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 只在创建它的线程里可用，其他线程访问时抛出 WrongThreadException。 */
    static class ThreadBound {
        private final Thread owner = Thread.currentThread();

        boolean use() {
            if (Thread.currentThread() != owner) {
                throw new WrongThreadException("对象只能在创建它的线程里访问");
            }
            return true;
        }
    }

    public static void main(String[] args) throws Exception {
        section("class-hierarchy");
        System.out.println("父类 -> " + WrongThreadException.class.getSuperclass().getName());
        System.out.println("是 RuntimeException -> "
                + RuntimeException.class.isAssignableFrom(WrongThreadException.class));
        System.out.println("是否 final -> " + Modifier.isFinal(WrongThreadException.class.getModifiers()));

        section("throw-and-catch");
        try {
            throw new WrongThreadException("不允许的线程");
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
            System.out.println("getMessage() -> " + e.getMessage());
        }

        section("wrong-thread-rejected");
        ThreadBound bound = new ThreadBound();
        System.out.println("在 owner 线程访问 -> " + (bound.use() ? "通过" : "失败"));
        final AtomicReference<Throwable> caught = new AtomicReference<Throwable>();
        Thread other = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    bound.use();
                } catch (Throwable t) {
                    caught.set(t);
                }
            }
        });
        other.start();
        other.join();
        Throwable t = caught.get();
        System.out.println("另一线程访问抛出 -> " + (t == null ? "null" : t.getClass().getName()));
        System.out.println("异常消息 -> " + (t == null ? "null" : t.getMessage()));
    }
}
