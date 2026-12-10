// wait / notify / notifyAll：必须在 synchronized 里调用，wait 与 notify 配对使用
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class ObjectWait {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {

        section("wait-illegal-monitor");
        final Object lock = new Object();
        boolean waitThrew = false;
        try {
            lock.wait();
        } catch (IllegalMonitorStateException e) {
            waitThrew = true;
        }
        System.out.println("不持锁就调 wait()，抛 IllegalMonitorStateException：" + waitThrew);
        boolean notifyThrew = false;
        try {
            lock.notify();
        } catch (IllegalMonitorStateException e) {
            notifyThrew = true;
        }
        System.out.println("不持锁就调 notify()，同样抛 IllegalMonitorStateException：" + notifyThrew);

        section("wait-notify");
        final Object lock2 = new Object();
        final List<String> log = Collections.synchronizedList(new ArrayList<String>());
        Thread waiter = new Thread(new Runnable() {
            public void run() {
                synchronized (lock2) {
                    log.add("waiter: 拿到锁，进入 wait，锁随之释放");
                    try { lock2.wait(); } catch (InterruptedException e) { }
                    log.add("waiter: 被 notify 唤醒，重新拿到锁");
                }
            }
        });
        waiter.start();
        while (waiter.getState() != Thread.State.WAITING) Thread.yield();
        synchronized (lock2) {
            log.add("main: 拿到锁，notify");
            lock2.notify();
        }
        waiter.join();
        for (String line : log) {
            System.out.println(line);
        }

        section("wait-timeout");
        Object lock3 = new Object();
        long t0 = System.nanoTime();
        synchronized (lock3) {
            lock3.wait(50);      // 最多等 50ms，没人 notify 也会自己醒来
        }
        long elapsed = (System.nanoTime() - t0) / 1_000_000;
        System.out.println("等满了吗（40ms <= 实际耗时 < 5000ms）：" + (elapsed >= 40 && elapsed < 5000));

        section("notify-all");
        final Object lock4 = new Object();
        final AtomicInteger ready = new AtomicInteger();
        final AtomicInteger woke = new AtomicInteger();
        List<Thread> waiters = new ArrayList<Thread>();
        for (int i = 0; i < 3; i++) {
            Thread t = new Thread(new Runnable() {
                public void run() {
                    synchronized (lock4) {
                        ready.incrementAndGet();
                        try { lock4.wait(); } catch (InterruptedException e) { }
                        woke.incrementAndGet();
                    }
                }
            });
            t.start();
            waiters.add(t);
        }
        while (ready.get() < 3) Thread.yield();
        synchronized (lock4) {
            System.out.println("三个线程都在 wait，用 notifyAll 一次唤醒全部");
            lock4.notifyAll();
        }
        for (Thread t : waiters) {
            t.join();
        }
        System.out.println("醒过来的线程数：" + woke.get());

        section("wait-signature");
        Method w0 = Object.class.getDeclaredMethod("wait");
        Method w1 = Object.class.getDeclaredMethod("wait", long.class);
        Method w2 = Object.class.getDeclaredMethod("wait", long.class, int.class);
        System.out.println(w0.toGenericString());
        System.out.println("wait(long) 的参数：" + w1.getParameterTypes()[0].getSimpleName()
                + "（毫秒），final 修饰：" + Modifier.isFinal(w1.getModifiers()));
        System.out.println(w2.toGenericString());
    }
}
