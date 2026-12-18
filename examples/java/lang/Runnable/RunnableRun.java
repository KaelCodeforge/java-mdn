/**
 * Runnable.run() 成员页示例。
 */
public class RunnableRun {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Countdown implements Runnable {
        private final int from;

        Countdown(int from) {
            this.from = from;
        }

        public void run() {
            for (int i = from; i > 0; i--) {
                System.out.println("倒计时 " + i);
            }
            System.out.println("任务完成，线程 -> " + Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) throws InterruptedException {
        section("run-direct");
        Countdown countdown = new Countdown(3);
        countdown.run();

        section("run-in-new-thread");
        Runnable task = new Countdown(2);
        Thread thread = new Thread(task, "countdown-thread");
        thread.start();
        thread.join();

        section("run-lambda");
        Runnable r = () -> System.out.println("无参、无返回值的方法体");
        r.run();
        System.out.println("run 的返回类型是 void");

        section("run-exception");
        Runnable bad = () -> {
            throw new IllegalArgumentException("任务参数非法");
        };
        try {
            bad.run();
        } catch (IllegalArgumentException e) {
            System.out.println("run 抛出未受检异常 -> " + e.getClass().getSimpleName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("run-multiple-times");
        int[] runs = {0};
        Runnable reusable = () -> runs[0]++;
        reusable.run();
        reusable.run();
        System.out.println("同一个 Runnable 被调用次数 -> " + runs[0]);

        section("run-thread-identity");
        final Thread caller = Thread.currentThread();
        Thread newThread = new Thread(new Runnable() {
            public void run() {
                System.out.println("运行在独立线程中 -> " + (Thread.currentThread() != caller));
                System.out.println("当前线程名 -> " + Thread.currentThread().getName());
            }
        }, "custom-name");
        newThread.start();
        newThread.join();
    }
}
