/** Thread.yield：提示调度器当前线程愿意让出处理器，演示基本调用与状态 */
public class ThreadJob023Yield {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws InterruptedException {
        section("yield-basic");
        System.out.println("调用 yield 前: " + Thread.currentThread().getName());
        Thread.yield();
        System.out.println("调用 yield 后: " + Thread.currentThread().getName());

        section("yield-state");
        Thread.yield();
        System.out.println("yield 之后当前线程状态: " + Thread.currentThread().getState());

        section("yield-monitor");
        Object lock = new Object();
        synchronized (lock) {
            Thread.yield();
            System.out.println("yield 期间仍持有锁: " + Thread.holdsLock(lock));
        }

        section("yield-loop");
        int done = 0;
        for (int i = 0; i < 3; i++) {
            Thread.yield();
            done++;
        }
        System.out.println("循环中 yield 3 次后 done = " + done);

        section("yield-child-thread");
        Thread worker = new Thread(() -> {
            Thread.yield();
            System.out.println("子线程运行: " + Thread.currentThread().getName());
        }, "yield-worker");
        worker.start();
        worker.join();
        System.out.println("join 后子线程状态: " + worker.getState() + "，isAlive: " + worker.isAlive());
    }
}
