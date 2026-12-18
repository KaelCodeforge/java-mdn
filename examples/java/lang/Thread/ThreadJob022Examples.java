import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class ThreadJob022Examples {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("getThreadGroup-basic");
        Thread groupDemo = new Thread(() -> {}, "group-demo");
        ThreadGroup current = Thread.currentThread().getThreadGroup();
        System.out.println("新建线程属于当前线程的线程组 -> " + (groupDemo.getThreadGroup() == current));
        System.out.println("线程组名 -> " + groupDemo.getThreadGroup().getName());
        groupDemo.start();
        groupDemo.join();
        System.out.println("线程结束后 getThreadGroup() -> " + groupDemo.getThreadGroup());

        section("getUncaughtExceptionHandler-basic");
        Thread handlerDemo = new Thread(() -> {}, "handler-demo");
        System.out.println("未显式设置时返回线程组 -> " + (handlerDemo.getUncaughtExceptionHandler() == handlerDemo.getThreadGroup()));
        Thread.UncaughtExceptionHandler custom = (thread, error) -> {};
        handlerDemo.setUncaughtExceptionHandler(custom);
        System.out.println("显式设置后返回同一实例 -> " + (handlerDemo.getUncaughtExceptionHandler() == custom));
        handlerDemo.start();
        handlerDemo.join();
        System.out.println("线程终止后 getUncaughtExceptionHandler() -> " + handlerDemo.getUncaughtExceptionHandler());

        section("holdsLock-basic");
        Object lock = new Object();
        System.out.println("加锁前 -> " + Thread.holdsLock(lock));
        synchronized (lock) {
            System.out.println("synchronized 块内 -> " + Thread.holdsLock(lock));
        }
        System.out.println("释放后 -> " + Thread.holdsLock(lock));
        try {
            Thread.holdsLock(null);
        } catch (NullPointerException ex) {
            System.out.println("holdsLock(null) -> " + ex.getClass().getName());
        }

        section("interrupt-sleep");
        final String[] sleepResult = new String[1];
        final CountDownLatch enteredSleep = new CountDownLatch(1);
        Thread sleeper = new Thread(() -> {
            enteredSleep.countDown();
            try {
                Thread.sleep(5000);
                sleepResult[0] = "正常结束";
            } catch (InterruptedException ex) {
                sleepResult[0] = ex.getClass().getSimpleName() + "，中断状态=" + Thread.currentThread().isInterrupted();
            }
        }, "sleeper");
        sleeper.start();
        enteredSleep.await();
        sleeper.interrupt();
        sleeper.join();
        System.out.println("sleep 中被 interrupt -> " + sleepResult[0]);

        section("interrupt-flag");
        Thread.currentThread().interrupt();
        System.out.println("interrupt 自身后 isInterrupted -> " + Thread.currentThread().isInterrupted());
        System.out.println("再次读取仍为 -> " + Thread.currentThread().isInterrupted());
        Thread.interrupted();
        System.out.println("清除后 isInterrupted -> " + Thread.currentThread().isInterrupted());

        section("interrupted-clears");
        Thread.currentThread().interrupt();
        System.out.println("第一次 interrupted() -> " + Thread.interrupted());
        System.out.println("第二次 interrupted() -> " + Thread.interrupted());
        final boolean[] childResult = new boolean[2];
        Thread child = new Thread(() -> {
            Thread.currentThread().interrupt();
            childResult[0] = Thread.interrupted();
            childResult[1] = Thread.interrupted();
        }, "self-interrupt");
        child.start();
        child.join();
        System.out.println("子线程连续两次 interrupted() -> " + childResult[0] + ", " + childResult[1]);

        section("isAlive-lifecycle");
        final CountDownLatch aliveStarted = new CountDownLatch(1);
        final CountDownLatch aliveRelease = new CountDownLatch(1);
        Thread aliveDemo = new Thread(() -> {
            aliveStarted.countDown();
            try {
                aliveRelease.await();
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }, "alive-demo");
        System.out.println("start 前 -> " + aliveDemo.isAlive());
        aliveDemo.start();
        aliveStarted.await();
        System.out.println("运行中 -> " + aliveDemo.isAlive());
        aliveRelease.countDown();
        aliveDemo.join();
        System.out.println("结束后 -> " + aliveDemo.isAlive());

        section("isDaemon-basic");
        Thread daemonCheck = new Thread(() -> {}, "daemon-check");
        System.out.println("新线程默认 daemon -> " + daemonCheck.isDaemon());
        daemonCheck.setDaemon(true);
        System.out.println("setDaemon(true) 后 -> " + daemonCheck.isDaemon());
        System.out.println("main 线程 daemon -> " + Thread.currentThread().isDaemon());

        section("isInterrupted-preserves");
        Thread self = Thread.currentThread();
        self.interrupt();
        System.out.println("第一次 isInterrupted() -> " + self.isInterrupted());
        System.out.println("第二次 isInterrupted() -> " + self.isInterrupted());
        System.out.println("isInterrupted 不清除状态，interrupted() 读到的仍是 -> " + Thread.interrupted());
        System.out.println("清除后再读 -> " + self.isInterrupted());

        section("join-basic");
        final CountDownLatch joinStarted = new CountDownLatch(1);
        Thread joinDemo = new Thread(() -> {
            joinStarted.countDown();
            try {
                Thread.sleep(50);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }, "join-demo");
        joinDemo.start();
        joinStarted.await();
        joinDemo.join();
        System.out.println("join() 返回后 isAlive -> " + joinDemo.isAlive());

        section("join-timeout");
        Thread timeoutDemo = new Thread(() -> {
            try {
                Thread.sleep(300);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }, "join-timeout-demo");
        timeoutDemo.start();
        timeoutDemo.join(10);
        System.out.println("join(10) 返回时仍存活 -> " + timeoutDemo.isAlive());
        timeoutDemo.join();
        System.out.println("再次 join() 后存活 -> " + timeoutDemo.isAlive());

        section("join-invalid");
        Thread neverStarted = new Thread(() -> {});
        try {
            neverStarted.join(-1);
        } catch (IllegalArgumentException ex) {
            System.out.println("join(-1) -> " + ex.getClass().getName());
        }
        try {
            neverStarted.join(10, 1_000_000);
        } catch (IllegalArgumentException ex) {
            System.out.println("join(10, 1000000) -> " + ex.getClass().getName());
        }

        section("join-interrupted");
        final Thread mainThread = Thread.currentThread();
        Thread interrupter = new Thread(() -> {
            try {
                Thread.sleep(50);
            } catch (InterruptedException ignored) {
            }
            mainThread.interrupt();
        }, "interrupter");
        Thread longSleeper = new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ignored) {
            }
        }, "long-sleeper");
        longSleeper.start();
        interrupter.start();
        String joinOutcome;
        try {
            longSleeper.join();
            joinOutcome = "join 未被中断";
        } catch (InterruptedException ex) {
            joinOutcome = "join 被中断 -> " + ex.getClass().getSimpleName() + "，中断状态=" + Thread.currentThread().isInterrupted();
        }
        System.out.println(joinOutcome);
        longSleeper.interrupt();
        longSleeper.join();
        interrupter.join();

        section("resume-basic");
        Thread resumeDemo = new Thread(() -> {}, "resume-demo");
        resumeDemo.resume();
        resumeDemo.start();
        resumeDemo.join();
        System.out.println("对未挂起的线程调用 resume 无副作用 -> " + !resumeDemo.isAlive());

        section("run-runnable");
        final String[] runner = new String[1];
        Thread runnableDemo = new Thread(() -> runner[0] = "Runnable.run 在线程 " + Thread.currentThread().getName() + " 上执行", "worker");
        runnableDemo.run();
        System.out.println("直接调用 run() -> " + runner[0]);
        System.out.println("run() 返回后线程未启动 isAlive -> " + runnableDemo.isAlive());

        section("run-override");
        final String[] overridden = new String[1];
        class NamedThread extends Thread {
            NamedThread() {
                super("named-runner");
            }

            @Override
            public void run() {
                overridden[0] = "子类 run 在线程 " + Thread.currentThread().getName() + " 中执行";
            }
        }
        NamedThread namedThread = new NamedThread();
        namedThread.run();
        System.out.println("直接调用子类 run() -> " + overridden[0]);
        Thread plain = new Thread();
        plain.run();
        System.out.println("无 Runnable 的 Thread.run() 无操作，isAlive -> " + plain.isAlive());

        section("setContextClassLoader-basic");
        ClassLoader original = Thread.currentThread().getContextClassLoader();
        Thread clDemo = new Thread(() -> {}, "cl-demo");
        System.out.println("新线程默认继承当前线程的上下文类加载器 -> " + (clDemo.getContextClassLoader() == original));
        clDemo.setContextClassLoader(null);
        System.out.println("设为 null 后 getContextClassLoader() -> " + clDemo.getContextClassLoader());
        clDemo.setContextClassLoader(original);
        System.out.println("恢复后与原加载器相同 -> " + (clDemo.getContextClassLoader() == original));

        section("setDaemon-basic");
        final CountDownLatch daemonRelease = new CountDownLatch(1);
        Thread daemonDemo = new Thread(() -> {
            try {
                daemonRelease.await();
            } catch (InterruptedException ignored) {
            }
        }, "daemon-demo");
        daemonDemo.setDaemon(true);
        System.out.println("setDaemon(true) 后 isDaemon -> " + daemonDemo.isDaemon());
        daemonDemo.start();
        try {
            daemonDemo.setDaemon(false);
        } catch (IllegalThreadStateException ex) {
            System.out.println("运行中 setDaemon -> " + ex.getClass().getName());
        }
        daemonRelease.countDown();
        daemonDemo.join();
        System.out.println("设置后一直保持 daemon -> " + daemonDemo.isDaemon());

        section("setDefaultUncaughtExceptionHandler-basic");
        Thread.UncaughtExceptionHandler previous = Thread.getDefaultUncaughtExceptionHandler();
        final String[] defaultCaptured = new String[2];
        try {
            Thread.setDefaultUncaughtExceptionHandler((thread, error) -> {
                defaultCaptured[0] = thread.getName();
                defaultCaptured[1] = error.getClass().getSimpleName();
            });
            System.out.println("设置后默认处理器非空 -> " + (Thread.getDefaultUncaughtExceptionHandler() != null));
            Thread boom = new Thread(() -> {
                throw new IllegalStateException("boom");
            }, "default-handler-demo");
            boom.start();
            boom.join();
            System.out.println("默认处理器收到 -> " + defaultCaptured[0] + " / " + defaultCaptured[1]);
        } finally {
            Thread.setDefaultUncaughtExceptionHandler(previous);
        }
        Thread.setDefaultUncaughtExceptionHandler(null);
        System.out.println("设为 null 后 getDefaultUncaughtExceptionHandler() -> " + Thread.getDefaultUncaughtExceptionHandler());

        section("setName-basic");
        Thread nameDemo = new Thread(() -> {}, "before-name");
        System.out.println("初始名称 -> " + nameDemo.getName());
        nameDemo.setName("worker-1");
        System.out.println("setName 后 -> " + nameDemo.getName());
        try {
            nameDemo.setName(null);
        } catch (NullPointerException ex) {
            System.out.println("setName(null) -> " + ex.getClass().getName());
        }

        section("setPriority-basic");
        Thread priorityDemo = new Thread(() -> {}, "priority-demo");
        System.out.println("默认优先级 -> " + priorityDemo.getPriority());
        priorityDemo.setPriority(Thread.MIN_PRIORITY);
        System.out.println("MIN_PRIORITY -> " + priorityDemo.getPriority());
        priorityDemo.setPriority(Thread.MAX_PRIORITY);
        System.out.println("MAX_PRIORITY -> " + priorityDemo.getPriority());
        try {
            priorityDemo.setPriority(11);
        } catch (IllegalArgumentException ex) {
            System.out.println("setPriority(11) -> " + ex.getClass().getName());
        }
        try {
            priorityDemo.setPriority(0);
        } catch (IllegalArgumentException ex) {
            System.out.println("setPriority(0) -> " + ex.getClass().getName());
        }

        section("setUncaughtExceptionHandler-basic");
        final String[] handlerCaptured = new String[2];
        Thread.UncaughtExceptionHandler handler = (thread, error) -> {
            handlerCaptured[0] = thread.getName();
            handlerCaptured[1] = error.getClass().getSimpleName() + ": " + error.getMessage();
        };
        Thread boomDemo = new Thread(() -> {
            throw new RuntimeException("boom");
        }, "explicit-handler-demo");
        boomDemo.setUncaughtExceptionHandler(handler);
        System.out.println("getUncaughtExceptionHandler 返回同一实例 -> " + (boomDemo.getUncaughtExceptionHandler() == handler));
        boomDemo.start();
        boomDemo.join();
        System.out.println("处理器收到 -> " + handlerCaptured[0] + " / " + handlerCaptured[1]);
        Thread resetDemo = new Thread(() -> {});
        resetDemo.setUncaughtExceptionHandler(handler);
        resetDemo.setUncaughtExceptionHandler(null);
        System.out.println("设为 null 后回到线程组 -> " + (resetDemo.getUncaughtExceptionHandler() == resetDemo.getThreadGroup()));

        section("sleep-basic");
        Thread.sleep(0);
        Thread.sleep(20);
        Thread.sleep(1, 500000);
        System.out.println("sleep 正常返回，未抛异常 -> true");
        System.out.println("sleep 后当前线程仍存活 -> " + Thread.currentThread().isAlive());

        section("sleep-invalid");
        try {
            Thread.sleep(-1);
        } catch (IllegalArgumentException ex) {
            System.out.println("sleep(-1) -> " + ex.getClass().getName());
        }
        try {
            Thread.sleep(1, -1);
        } catch (IllegalArgumentException ex) {
            System.out.println("sleep(1, -1) -> " + ex.getClass().getName());
        }
        try {
            Thread.sleep(1, 1_000_000);
        } catch (IllegalArgumentException ex) {
            System.out.println("sleep(1, 1000000) -> " + ex.getClass().getName());
        }

        section("sleep-interrupted");
        final String[] interruptedSleep = new String[2];
        Thread.currentThread().interrupt();
        try {
            Thread.sleep(1000);
            interruptedSleep[0] = "未抛出";
        } catch (InterruptedException ex) {
            interruptedSleep[0] = ex.getClass().getSimpleName();
            interruptedSleep[1] = "抛出后中断状态=" + Thread.currentThread().isInterrupted();
        }
        System.out.println("已中断线程调用 sleep -> " + interruptedSleep[0]);
        System.out.println(interruptedSleep[1]);

        section("start-basic");
        final String[] startRan = new String[1];
        Thread startDemo = new Thread(() -> startRan[0] = "run() 在线程 " + Thread.currentThread().getName() + " 中执行", "start-demo");
        System.out.println("start 前 isAlive -> " + startDemo.isAlive());
        startDemo.start();
        startDemo.join();
        System.out.println("start 后执行结果 -> " + startRan[0]);
        System.out.println("join 后 isAlive -> " + startDemo.isAlive());

        section("start-twice");
        Thread twiceDemo = new Thread(() -> {}, "start-twice-demo");
        twiceDemo.start();
        twiceDemo.join();
        try {
            twiceDemo.start();
        } catch (IllegalThreadStateException ex) {
            System.out.println("重复 start -> " + ex.getClass().getName());
        }

        section("stop-basic");
        Thread stopDemo = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ignored) {
                }
            }
        }, "stop-demo");
        stopDemo.start();
        Thread.sleep(20);
        stopDemo.stop();
        stopDemo.join(2000);
        System.out.println("stop 后 isAlive -> " + stopDemo.isAlive());

        section("stop-throwable");
        Thread throwableDemo = new Thread(() -> {}, "stop-throwable-demo");
        try {
            throwableDemo.stop(new RuntimeException("ignored"));
        } catch (UnsupportedOperationException ex) {
            System.out.println("stop(Throwable) -> " + ex.getClass().getName());
        }

        section("suspend-basic");
        Thread suspendDemo = new Thread(() -> {}, "suspend-demo");
        suspendDemo.suspend();
        suspendDemo.resume();
        suspendDemo.start();
        suspendDemo.join();
        System.out.println("未启动线程 suspend/resume 后仍可正常启动结束 -> " + !suspendDemo.isAlive());

        section("suspend-resume");
        final AtomicBoolean stopFlag = new AtomicBoolean(false);
        final AtomicInteger counter = new AtomicInteger();
        Thread pauseWorker = new Thread(() -> {
            while (!stopFlag.get()) {
                counter.incrementAndGet();
                Thread.yield();
            }
        }, "suspend-resume-demo");
        pauseWorker.start();
        Thread.sleep(20);
        pauseWorker.suspend();
        long pausedAt = counter.get();
        Thread.sleep(50);
        long afterPause = counter.get();
        System.out.println("挂起期间计数未增长 -> " + (pausedAt == afterPause));
        pauseWorker.resume();
        stopFlag.set(true);
        pauseWorker.join(2000);
        System.out.println("resume 后线程正常结束 -> " + !pauseWorker.isAlive());

        section("toString-basic");
        Thread toStringDemo = new Thread(() -> {}, "worker");
        System.out.println("默认优先级与线程组 -> " + toStringDemo);
        toStringDemo.setPriority(Thread.MIN_PRIORITY);
        System.out.println("调整优先级后 -> " + toStringDemo);
        System.out.println("当前线程 -> " + Thread.currentThread());
    }
}
