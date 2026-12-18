/**
 * IllegalThreadStateException：线程状态不允许当前操作的示例。
 */
public class IllegalThreadStateExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("thread-start-twice");
        Thread thread = new Thread(new Runnable() {
            public void run() {
                System.out.println("线程体执行完毕");
            }
        });
        thread.start();
        try {
            thread.join();
        } catch (InterruptedException e) {
            System.out.println("被中断 -> " + e.getClass().getName());
        }
        System.out.println("线程已结束 -> " + (thread.getState() == Thread.State.TERMINATED));
        try {
            thread.start();
        } catch (IllegalThreadStateException e) {
            System.out.println("已结束的线程再次 start -> " + e.getClass().getName());
            System.out.println("是 IllegalArgumentException -> " + (e instanceof IllegalArgumentException));
        }

        section("caught-as-illegal-argument");
        try {
            throw new IllegalThreadStateException("线程当前状态不允许该操作");
        } catch (IllegalArgumentException e) {
            System.out.println("按 IllegalArgumentException 捕获 -> " + e.getClass().getSimpleName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}
