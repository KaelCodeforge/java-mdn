import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/** TimerTask 的成员示例：构造器、run、cancel 与 scheduledExecutionTime */
public class TimerTaskBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class NamedTask extends TimerTask {
        final String name;

        NamedTask(String name) {
            this.name = name;
        }

        public void run() {
            System.out.println("任务 " + name + " 执行");
        }
    }

    public static void main(String[] args) throws Exception {
        section("class-demo");
        final CountDownLatch demoLatch = new CountDownLatch(1);
        Timer demoTimer = new Timer("class-demo", true);
        demoTimer.schedule(new TimerTask() {
            public void run() {
                System.out.println("Timer 调用了 TimerTask.run");
                demoLatch.countDown();
            }
        }, 10);
        System.out.println("等待任务执行 -> " + demoLatch.await(2, TimeUnit.SECONDS));
        demoTimer.cancel();

        section("constructor");
        NamedTask named = new NamedTask("named");
        System.out.println("子类实例也是 TimerTask -> " + (named instanceof TimerTask));
        System.out.println("实现了 Runnable -> " + (named instanceof Runnable));
        System.out.println("从未调度就取消 -> " + named.cancel());

        section("run");
        final CountDownLatch runLatch = new CountDownLatch(1);
        Timer runTimer = new Timer("run-demo", true);
        runTimer.schedule(new TimerTask() {
            public void run() {
                System.out.println("run 方法在 Timer 的线程里被调用");
                runLatch.countDown();
            }
        }, 10);
        System.out.println("等待 run 完成 -> " + runLatch.await(2, TimeUnit.SECONDS));
        runTimer.cancel();

        section("cancel");
        Timer cancelTimer = new Timer("cancel-demo", true);
        NamedTask pending = new NamedTask("pending");
        cancelTimer.schedule(pending, 60000);
        System.out.println("调度后首次取消 -> " + pending.cancel());
        System.out.println("再次取消 -> " + pending.cancel());

        final CountDownLatch onceDone = new CountDownLatch(1);
        Timer onceTimer = new Timer("once-demo", true);
        TimerTask once = new TimerTask() {
            public void run() {
                System.out.println("一次性任务已经执行");
                onceDone.countDown();
            }
        };
        onceTimer.schedule(once, 10);
        onceDone.await(2, TimeUnit.SECONDS);
        System.out.println("已执行的一次性任务再取消 -> " + once.cancel());

        final CountDownLatch repeatDone = new CountDownLatch(2);
        final boolean[] cancelInRun = {false};
        Timer repeatTimer = new Timer("repeat-cancel-demo", true);
        TimerTask repeating = new TimerTask() {
            int count = 0;

            public void run() {
                count++;
                if (count == 2) {
                    cancelInRun[0] = cancel();
                }
                repeatDone.countDown();
            }
        };
        repeatTimer.scheduleAtFixedRate(repeating, 10, 30);
        System.out.println("重复任务执行两次 -> " + repeatDone.await(2, TimeUnit.SECONDS));
        System.out.println("在 run 内取消的返回值 -> " + cancelInRun[0]);
        System.out.println("run 内取消后再次取消 -> " + repeating.cancel());
        cancelTimer.cancel();
        onceTimer.cancel();
        repeatTimer.cancel();

        section("scheduled-execution-time");
        final long[] scheduled = new long[1];
        final long[] actual = new long[1];
        final CountDownLatch timeLatch = new CountDownLatch(1);
        Timer timeTimer = new Timer("time-demo", true);
        timeTimer.schedule(new TimerTask() {
            public void run() {
                scheduled[0] = scheduledExecutionTime();
                actual[0] = System.currentTimeMillis();
                timeLatch.countDown();
            }
        }, 10);
        System.out.println("任务已执行 -> " + timeLatch.await(2, TimeUnit.SECONDS));
        System.out.println("调度时间已设置 -> " + (scheduled[0] > 0));
        System.out.println("调度时间不晚于实际执行时间 -> " + (scheduled[0] <= actual[0]));
        System.out.println("延迟在五秒以内 -> " + (actual[0] - scheduled[0] < 5000));
        timeTimer.cancel();

        final long[] times = new long[2];
        final CountDownLatch repeatLatch = new CountDownLatch(2);
        Timer fixedRateTimer = new Timer("fixed-rate-demo", true);
        fixedRateTimer.scheduleAtFixedRate(new TimerTask() {
            int count = 0;

            public void run() {
                times[count++] = scheduledExecutionTime();
                repeatLatch.countDown();
            }
        }, 10, 50);
        System.out.println("固定速率任务执行两次 -> " + repeatLatch.await(2, TimeUnit.SECONDS));
        System.out.println("相邻两次调度时间相差一个周期 -> " + (times[1] - times[0] == 50));
        fixedRateTimer.cancel();
    }
}
