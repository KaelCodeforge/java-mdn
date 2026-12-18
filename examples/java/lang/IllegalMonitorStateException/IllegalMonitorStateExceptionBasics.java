/**
 * IllegalMonitorStateException：未持有对象监视器就 wait / notify 的示例。
 */
public class IllegalMonitorStateExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("wait-without-lock");
        Object lock = new Object();
        try {
            lock.wait();
        } catch (IllegalMonitorStateException e) {
            System.out.println("未持有监视器直接 wait -> " + e.getClass().getName());
        } catch (InterruptedException e) {
            System.out.println("被中断 -> " + e.getClass().getName());
        }

        section("notify-without-lock");
        Object lock2 = new Object();
        try {
            lock2.notify();
        } catch (IllegalMonitorStateException e) {
            System.out.println("未持有监视器直接 notify -> " + e.getClass().getName());
        }

        section("wrong-monitor");
        Object a = new Object();
        Object b = new Object();
        try {
            synchronized (a) {
                b.wait(10);
            }
        } catch (IllegalMonitorStateException e) {
            System.out.println("锁的是 a 却等 b -> " + e.getClass().getSimpleName());
        } catch (InterruptedException e) {
            System.out.println("被中断 -> " + e.getClass().getSimpleName());
        }

        section("with-lock");
        Object lock3 = new Object();
        synchronized (lock3) {
            lock3.notifyAll();
            System.out.println("持有监视器调用 notifyAll -> 正常返回");
        }
    }
}
