public class ThreadJob021Basics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("MAX_PRIORITY-basic");
        System.out.println("Thread.MAX_PRIORITY -> " + Thread.MAX_PRIORITY);
        Thread high = new Thread(() -> {}, "high-priority");
        high.setPriority(Thread.MAX_PRIORITY);
        System.out.println("setPriority(MAX_PRIORITY) 后 getPriority() -> " + high.getPriority());
        System.out.println("MAX_PRIORITY 是合法范围上限 -> " + (Thread.MAX_PRIORITY == 10));
        try {
            high.setPriority(Thread.MAX_PRIORITY + 1);
        } catch (IllegalArgumentException ex) {
            System.out.println("setPriority(11) -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }

        section("MIN_PRIORITY-basic");
        System.out.println("Thread.MIN_PRIORITY -> " + Thread.MIN_PRIORITY);
        Thread low = new Thread(() -> {}, "low-priority");
        low.setPriority(Thread.MIN_PRIORITY);
        System.out.println("setPriority(MIN_PRIORITY) 后 getPriority() -> " + low.getPriority());
        System.out.println("MIN_PRIORITY 是合法范围下限 -> " + (Thread.MIN_PRIORITY == 1));
        try {
            low.setPriority(Thread.MIN_PRIORITY - 1);
        } catch (IllegalArgumentException ex) {
            System.out.println("setPriority(0) -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }

        section("NORM_PRIORITY-basic");
        System.out.println("Thread.NORM_PRIORITY -> " + Thread.NORM_PRIORITY);
        Thread normal = new Thread(() -> {}, "normal-priority");
        System.out.println("新线程默认继承创建者优先级 -> " + normal.getPriority());
        System.out.println("当前线程优先级 -> " + Thread.currentThread().getPriority());
        System.out.println("默认值等于 NORM_PRIORITY -> " + (normal.getPriority() == Thread.NORM_PRIORITY));

        section("constructors-basic");
        java.util.List<String> ranIn = new java.util.ArrayList<>();
        Runnable task = () -> ranIn.add(Thread.currentThread().getName());
        ThreadGroup group = Thread.currentThread().getThreadGroup();
        Thread t0 = new Thread();
        System.out.println("new Thread() 自动命名以 Thread- 开头 -> " + t0.getName().startsWith("Thread-"));
        Thread t1 = new Thread(task, "worker-1");
        System.out.println("new Thread(Runnable, String) -> " + t1.getName());
        Thread t2 = new Thread(task);
        System.out.println("new Thread(Runnable) 自动命名以 Thread- 开头 -> " + t2.getName().startsWith("Thread-"));
        Thread t3 = new Thread("named");
        System.out.println("new Thread(String) -> " + t3.getName());
        Thread t4 = new Thread(group, task);
        System.out.println("new Thread(ThreadGroup, Runnable) 自动命名以 Thread- 开头 -> " + t4.getName().startsWith("Thread-"));
        Thread t5 = new Thread(group, task, "group-worker");
        System.out.println("new Thread(ThreadGroup, Runnable, String) -> " + t5.getName() + "，属于传入的组 -> " + (t5.getThreadGroup() == group));
        Thread t6 = new Thread(group, task, "sized-worker", 0L);
        System.out.println("new Thread(ThreadGroup, Runnable, String, long) stackSize=0 -> " + t6.getName());
        Thread t7 = new Thread(group, "group-named");
        System.out.println("new Thread(ThreadGroup, String) -> " + t7.getName());
        t1.start();
        t1.join();
        t5.start();
        t5.join();
        System.out.println("带 target 的线程实际运行在 -> " + ranIn);
        System.out.println("t1 运行结束后 isAlive() -> " + t1.isAlive());

        section("constructors-null-name");
        try {
            new Thread((String) null);
        } catch (NullPointerException ex) {
            System.out.println("new Thread((String) null) -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }

        section("UncaughtExceptionHandler-basic");
        java.util.concurrent.atomic.AtomicReference<String> seen = new java.util.concurrent.atomic.AtomicReference<>();
        Thread.UncaughtExceptionHandler handler = (thread, error) ->
                seen.set(thread.getName() + " 抛出 " + error.getClass().getSimpleName() + ": " + error.getMessage());
        Thread worker = new Thread(() -> {
            throw new IllegalStateException("boom");
        }, "handler-worker");
        worker.setUncaughtExceptionHandler(handler);
        System.out.println("getUncaughtExceptionHandler() == handler -> " + (worker.getUncaughtExceptionHandler() == handler));
        worker.start();
        worker.join();
        System.out.println("handler 收到 -> " + seen.get());
        System.out.println("嵌套接口全名 -> " + Thread.UncaughtExceptionHandler.class.getName());

        section("State-basic");
        System.out.println("State 常量 -> " + java.util.Arrays.toString(Thread.State.values()));
        Thread fresh = new Thread(() -> {}, "state-fresh");
        System.out.println("未启动 -> " + fresh.getState());
        fresh.start();
        fresh.join();
        System.out.println("执行完毕 -> " + fresh.getState());
        System.out.println("嵌套枚举全名 -> " + Thread.State.class.getName());

        section("State-waiting");
        java.util.concurrent.CountDownLatch release = new java.util.concurrent.CountDownLatch(1);
        Thread waiting = new Thread(() -> {
            try {
                release.await();
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }, "state-waiting");
        waiting.start();
        while (waiting.getState() != Thread.State.WAITING) {
            Thread.yield();
        }
        System.out.println("无限等待 -> " + waiting.getState());
        release.countDown();
        waiting.join();
        Thread sleeper = new Thread(() -> {
            try {
                Thread.sleep(200L);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }, "state-sleeper");
        sleeper.start();
        while (sleeper.getState() != Thread.State.TIMED_WAITING) {
            Thread.yield();
        }
        System.out.println("限时等待 -> " + sleeper.getState());
        sleeper.join();
        System.out.println("sleeper 结束后 -> " + sleeper.getState());

        section("getName-basic");
        Thread named = new Thread(() -> {}, "data-loader");
        Thread unnamed = new Thread();
        System.out.println("显式名称 -> " + named.getName());
        System.out.println("自动生成名称以 Thread- 开头 -> " + unnamed.getName().startsWith("Thread-"));
        System.out.println("当前线程名称 -> " + Thread.currentThread().getName());
        unnamed.setName("renamed-worker");
        System.out.println("setName 之后 -> " + unnamed.getName());

        section("getPriority-basic");
        Thread thread = new Thread(() -> {}, "priority-demo");
        System.out.println("新线程默认优先级 -> " + thread.getPriority());
        thread.setPriority(8);
        System.out.println("setPriority(8) 后 -> " + thread.getPriority());
        System.out.println("当前线程优先级 -> " + Thread.currentThread().getPriority());
        System.out.println("8 不等于 NORM_PRIORITY -> " + (thread.getPriority() != Thread.NORM_PRIORITY));

        section("getId-basic");
        Thread a = new Thread(() -> {}, "id-a");
        Thread b = new Thread(() -> {}, "id-b");
        System.out.println("a.getId() 为正数 -> " + (a.getId() > 0));
        System.out.println("同一线程多次调用返回相同 ID -> " + (a.getId() == a.getId()));
        System.out.println("不同线程的 ID 不同 -> " + (a.getId() != b.getId()));
        System.out.println("当前线程 ID 为正数 -> " + (Thread.currentThread().getId() > 0));

        section("currentThread-basic");
        Thread main = Thread.currentThread();
        System.out.println("当前线程名称 -> " + main.getName());
        System.out.println("两次调用返回同一对象 -> " + (Thread.currentThread() == main));
        java.util.concurrent.atomic.AtomicReference<Thread> seenThread = new java.util.concurrent.atomic.AtomicReference<>();
        Thread selfWorker = new Thread(() -> seenThread.set(Thread.currentThread()), "self-thread");
        selfWorker.start();
        selfWorker.join();
        System.out.println("run 内 currentThread() == selfWorker -> " + (seenThread.get() == selfWorker));
        System.out.println("run 内取到的线程名称 -> " + seenThread.get().getName());

        section("getState-basic");
        Thread stateDemo = new Thread(() -> {}, "getstate-fresh");
        System.out.println("新建未启动 -> " + stateDemo.getState());
        stateDemo.start();
        stateDemo.join();
        System.out.println("join 返回后 -> " + stateDemo.getState());
        System.out.println("状态是 Thread.State 枚举 -> " + (stateDemo.getState() instanceof Thread.State));
    }
}
