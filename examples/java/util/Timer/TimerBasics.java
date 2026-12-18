import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/** Timer 的成员示例：构造器的线程属性、cancel、purge、schedule 与 scheduleAtFixedRate */
public class TimerBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static Thread findThread(String name) {
        for (Thread t : Thread.getAllStackTraces().keySet()) {
            if (name.equals(t.getName())) {
                return t;
            }
        }
        return null;
    }

    public static void main(String[] args) throws Exception {
        section("class-demo");
        final Timer demo = new Timer("class-demo", true);
        final CountDownLatch demoLatch = new CountDownLatch(1);
        demo.schedule(new TimerTask() {
            public void run() {
                System.out.println("定时任务在后台线程执行");
                demoLatch.countDown();
            }
        }, 10);
        System.out.println("等待任务完成 -> " + demoLatch.await(2, TimeUnit.SECONDS));
        demo.cancel();

        section("constructors-basic");
        final Timer named = new Timer("ctor-demo-named");
        Thread namedThread = findThread("ctor-demo-named");
        System.out.println("Timer(String) 关联线程名 -> " + (namedThread != null));
        System.out.println("默认不是守护线程 -> " + (namedThread != null && !namedThread.isDaemon()));
        named.cancel();

        final Timer daemon = new Timer("ctor-demo-daemon", true);
        Thread daemonThread = findThread("ctor-demo-daemon");
        System.out.println("Timer(String, boolean) 是守护线程 -> " + (daemonThread != null && daemonThread.isDaemon()));
        daemon.cancel();

        final Timer defaultTimer = new Timer();
        final CountDownLatch defaultLatch = new CountDownLatch(1);
        defaultTimer.schedule(new TimerTask() {
            public void run() {
                defaultLatch.countDown();
            }
        }, 10);
        System.out.println("Timer() 创建后可以正常调度 -> " + defaultLatch.await(2, TimeUnit.SECONDS));
        defaultTimer.cancel();

        final Timer daemonOnly = new Timer(true);
        final CountDownLatch daemonLatch = new CountDownLatch(1);
        daemonOnly.schedule(new TimerTask() {
            public void run() {
                daemonLatch.countDown();
            }
        }, 10);
        System.out.println("Timer(boolean) 创建后可以正常调度 -> " + daemonLatch.await(2, TimeUnit.SECONDS));
        daemonOnly.cancel();

        try {
            new Timer(null);
        } catch (NullPointerException ex) {
            System.out.println("Timer((String) null) -> " + ex.getClass().getSimpleName());
        }
        try {
            new Timer(null, true);
        } catch (NullPointerException ex) {
            System.out.println("Timer(null, true) -> " + ex.getClass().getSimpleName());
        }

        section("cancel-basic");
        Timer cancelTimer = new Timer("cancel-demo", true);
        final AtomicBoolean ran = new AtomicBoolean(false);
        cancelTimer.schedule(new TimerTask() {
            public void run() {
                ran.set(true);
            }
        }, 60000);
        cancelTimer.cancel();
        System.out.println("cancel 丢弃尚未执行的任务 -> " + !ran.get());
        cancelTimer.cancel();
        System.out.println("重复 cancel 无副作用");
        try {
            cancelTimer.schedule(new TimerTask() {
                public void run() {
                }
            }, 10);
        } catch (IllegalStateException ex) {
            System.out.println("已终止的 Timer 再调度 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
        }

        section("purge-basic");
        final Timer purgeTimer = new Timer("purge-demo", true);
        final CountDownLatch blockerStarted = new CountDownLatch(1);
        final CountDownLatch releaseBlocker = new CountDownLatch(1);
        purgeTimer.schedule(new TimerTask() {
            public void run() {
                blockerStarted.countDown();
                try {
                    releaseBlocker.await();
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }
            }
        }, 0);
        System.out.println("计时线程正忙（任务执行中）-> " + blockerStarted.await(2, TimeUnit.SECONDS));
        TimerTask cancelled1 = new TimerTask() {
            public void run() {
            }
        };
        TimerTask cancelled2 = new TimerTask() {
            public void run() {
            }
        };
        TimerTask alive = new TimerTask() {
            public void run() {
            }
        };
        purgeTimer.schedule(cancelled1, 60000);
        purgeTimer.schedule(cancelled2, 60000);
        purgeTimer.schedule(alive, 60000);
        System.out.println("首次 cancel 任务 -> " + cancelled1.cancel());
        System.out.println("再次 cancel 同一任务 -> " + cancelled1.cancel());
        cancelled2.cancel();
        System.out.println("purge 移除的已取消任务数 -> " + purgeTimer.purge());
        System.out.println("再次 purge -> " + purgeTimer.purge());
        releaseBlocker.countDown();
        purgeTimer.cancel();

        section("schedule-basic");
        Timer timer = new Timer("schedule-demo", true);
        final CountDownLatch delayLatch = new CountDownLatch(1);
        final AtomicInteger delayCount = new AtomicInteger();
        TimerTask delayed = new TimerTask() {
            public void run() {
                delayCount.incrementAndGet();
                delayLatch.countDown();
            }
        };
        timer.schedule(delayed, 20);
        System.out.println("延迟执行一次 -> " + delayLatch.await(2, TimeUnit.SECONDS) + "，次数 " + delayCount.get());

        final CountDownLatch dateLatch = new CountDownLatch(1);
        TimerTask atDate = new TimerTask() {
            public void run() {
                dateLatch.countDown();
            }
        };
        timer.schedule(atDate, new Date(System.currentTimeMillis() + 20));
        System.out.println("指定日期时刻执行一次 -> " + dateLatch.await(2, TimeUnit.SECONDS));

        final CountDownLatch pastLatch = new CountDownLatch(1);
        TimerTask pastDate = new TimerTask() {
            public void run() {
                pastLatch.countDown();
            }
        };
        timer.schedule(pastDate, new Date(System.currentTimeMillis() - 1000));
        System.out.println("过去的日期安排为立即执行 -> " + pastLatch.await(2, TimeUnit.SECONDS));

        final CountDownLatch repeatLatch = new CountDownLatch(3);
        final AtomicInteger repeatCount = new AtomicInteger();
        TimerTask repeating = new TimerTask() {
            public void run() {
                if (repeatCount.incrementAndGet() == 3) {
                    cancel();
                }
                repeatLatch.countDown();
            }
        };
        timer.schedule(repeating, 0, 20);
        System.out.println("固定延迟重复执行 3 次 -> " + repeatLatch.await(2, TimeUnit.SECONDS)
                + "，总次数 " + repeatCount.get());

        final TimerTask neverRun = new TimerTask() {
            public void run() {
            }
        };
        try {
            timer.schedule(neverRun, -1);
        } catch (IllegalArgumentException ex) {
            System.out.println("负延迟 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
        }
        try {
            timer.schedule(neverRun, 0, 0);
        } catch (IllegalArgumentException ex) {
            System.out.println("非正周期 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
        }
        try {
            timer.schedule(neverRun, new Date(-1));
        } catch (IllegalArgumentException ex) {
            System.out.println("负的时刻 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
        }
        try {
            timer.schedule(null, 10);
        } catch (NullPointerException ex) {
            System.out.println("task 为 null -> " + ex.getClass().getSimpleName());
        }
        try {
            timer.schedule(null, new Date());
        } catch (NullPointerException ex) {
            System.out.println("task 和 Date 版本 task 为 null -> " + ex.getClass().getSimpleName());
        }
        TimerTask duplicate = new TimerTask() {
            public void run() {
            }
        };
        timer.schedule(duplicate, 60000);
        try {
            timer.schedule(duplicate, 60000);
        } catch (IllegalStateException ex) {
            System.out.println("任务重复调度 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
        }
        duplicate.cancel();
        timer.cancel();

        section("scheduleAtFixedRate-basic");
        Timer rateTimer = new Timer("rate-demo", true);
        final CountDownLatch rateLatch = new CountDownLatch(3);
        final AtomicInteger rateCount = new AtomicInteger();
        TimerTask rateTask = new TimerTask() {
            public void run() {
                if (rateCount.incrementAndGet() == 3) {
                    cancel();
                }
                rateLatch.countDown();
            }
        };
        rateTimer.scheduleAtFixedRate(rateTask, 0, 20);
        System.out.println("固定速率重复执行 3 次 -> " + rateLatch.await(2, TimeUnit.SECONDS)
                + "，总次数 " + rateCount.get());

        final CountDownLatch rateDateLatch = new CountDownLatch(2);
        final AtomicInteger rateDateCount = new AtomicInteger();
        TimerTask rateAtDate = new TimerTask() {
            public void run() {
                if (rateDateCount.incrementAndGet() == 2) {
                    cancel();
                }
                rateDateLatch.countDown();
            }
        };
        rateTimer.scheduleAtFixedRate(rateAtDate, new Date(System.currentTimeMillis() + 20), 20);
        System.out.println("指定首次时刻的固定速率执行 -> " + rateDateLatch.await(2, TimeUnit.SECONDS)
                + "，总次数 " + rateDateCount.get());

        final TimerTask invalidRateTask = new TimerTask() {
            public void run() {
            }
        };
        try {
            rateTimer.scheduleAtFixedRate(invalidRateTask, -1, 10);
        } catch (IllegalArgumentException ex) {
            System.out.println("负延迟 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
        }
        try {
            rateTimer.scheduleAtFixedRate(invalidRateTask, 0, 0);
        } catch (IllegalArgumentException ex) {
            System.out.println("非正周期 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
        }
        try {
            rateTimer.scheduleAtFixedRate(invalidRateTask, new Date(-1), 10);
        } catch (IllegalArgumentException ex) {
            System.out.println("负的首次时刻 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
        }
        try {
            rateTimer.scheduleAtFixedRate(null, 10, 10);
        } catch (NullPointerException ex) {
            System.out.println("task 为 null -> " + ex.getClass().getSimpleName());
        }
        TimerTask duplicateRate = new TimerTask() {
            public void run() {
            }
        };
        rateTimer.scheduleAtFixedRate(duplicateRate, 60000, 10);
        try {
            rateTimer.scheduleAtFixedRate(duplicateRate, 60000, 10);
        } catch (IllegalStateException ex) {
            System.out.println("任务重复调度 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
        }
        duplicateRate.cancel();
        rateTimer.cancel();
        try {
            rateTimer.scheduleAtFixedRate(new TimerTask() {
                public void run() {
                }
            }, 0, 10);
        } catch (IllegalStateException ex) {
            System.out.println("已终止的 Timer 再调度 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
        }
    }
}
