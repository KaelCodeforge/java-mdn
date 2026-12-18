/**
 * InterruptedException 类页与构造器页示例。
 */
public class InterruptedExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("sleep-interrupted");
        Thread.currentThread().interrupt();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println("sleep 被中断 -> " + e.getClass().getName());
            System.out.println("是 Exception -> " + (e instanceof Exception));
            System.out.println("getMessage() -> " + e.getMessage());
        }

        section("interrupted-flag-cleared");
        System.out.println("捕获后 isInterrupted() -> " + Thread.currentThread().isInterrupted());
        System.out.println("Thread.interrupted() -> " + Thread.interrupted());
        Thread.currentThread().interrupt();
        if (Thread.interrupted()) {
            System.out.println("Thread.interrupted() 读到中断并清除了标志 -> 可以抛 InterruptedException");
        }

        section("wait-interrupted");
        Object lock = new Object();
        Thread.currentThread().interrupt();
        try {
            synchronized (lock) {
                lock.wait();
            }
        } catch (InterruptedException e) {
            System.out.println("wait 被中断 -> " + e.getClass().getSimpleName());
            System.out.println("捕获后再次 isInterrupted() -> " + Thread.currentThread().isInterrupted());
        }

        section("constructors-no-arg");
        InterruptedException noArg = new InterruptedException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        InterruptedException withMessage = new InterruptedException("线程被中断");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("getCause()   -> " + withMessage.getCause());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        InterruptedException nullMessage = new InterruptedException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("等同于不带消息 -> " + (nullMessage.getMessage() == null));

        section("throw-and-catch");
        try {
            throw new InterruptedException("手工抛出");
        } catch (Exception e) {
            System.out.println("按 Exception 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}
