public class ThreadClassJob021 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("thread-subclass");
        class PrimeThread extends Thread {
            final long minPrime;
            volatile String record;

            PrimeThread(long minPrime) {
                super("prime-thread");
                this.minPrime = minPrime;
            }

            @Override
            public void run() {
                record = "PrimeThread[" + getName() + "] minPrime=" + minPrime + " 正在运行";
            }
        }
        PrimeThread p = new PrimeThread(143);
        System.out.println("start 前 getState() -> " + p.getState());
        p.start();
        p.join();
        System.out.println("run 执行记录 -> " + p.record);
        System.out.println("join 后 getState() -> " + p.getState());

        section("thread-runnable");
        java.util.concurrent.atomic.AtomicReference<String> ranIn = new java.util.concurrent.atomic.AtomicReference<>();
        Runnable task = () -> ranIn.set("Runnable 在 " + Thread.currentThread().getName() + " 中运行");
        Thread t = new Thread(task, "runnable-worker");
        t.start();
        t.join();
        System.out.println("任务运行结果 -> " + ranIn.get());
        System.out.println("任务结束后 isAlive() -> " + t.isAlive());

        section("thread-inherit");
        Thread creator = Thread.currentThread();
        Thread child = new Thread(() -> {}, "inherit-child");
        System.out.println("继承创建者的优先级 -> " + (child.getPriority() == creator.getPriority()));
        System.out.println("守护属性与创建者一致 -> " + (child.isDaemon() == creator.isDaemon()));
    }
}
