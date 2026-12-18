/**
 * Runnable.run() 成员页示例。
 */
public class RunnableRun {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Countdown implements Runnable {
        private final int from;
        String output = "";

        Countdown(int from) {
            this.from = from;
        }

        public void run() {
            StringBuilder sb = new StringBuilder();
            for (int i = from; i > 0; i--) {
                sb.append("倒计时 ").append(i).append('\n');
            }
            sb.append("任务完成，线程 -> ").append(Thread.currentThread().getName());
            output = sb.toString();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        section("run-direct");
        Countdown countdown = new Countdown(3);
        countdown.run();
        System.out.println(countdown.output);

        section("run-in-new-thread");
        Countdown countdownTask = new Countdown(2);
        Runnable runnable = countdownTask;
        Thread thread = new Thread(runnable, "countdown-thread");
        thread.start();
        thread.join();
        System.out.println(countdownTask.output);

        section("run-lambda");
        int[] runs = {0};
        Runnable r = () -> runs[0]++;
        r.run();
        System.out.println("无参、无返回值的方法体执行次数 -> " + runs[0]);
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
        int[] counted = {0};
        Runnable reusable = () -> counted[0]++;
        reusable.run();
        reusable.run();
        System.out.println("同一个 Runnable 被调用次数 -> " + counted[0]);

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
