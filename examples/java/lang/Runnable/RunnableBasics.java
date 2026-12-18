/**
 * Runnable 类页示例。
 */
public class RunnableBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class GreetingTask implements Runnable {
        private final String name;
        String output;

        GreetingTask(String name) {
            this.name = name;
        }

        public void run() {
            output = "Hello, " + name + "（线程: " + Thread.currentThread().getName() + "）";
        }
    }

    public static void main(String[] args) throws InterruptedException {
        section("lambda-run");
        int[] lambdaRuns = {0};
        Runnable lambda = () -> lambdaRuns[0]++;
        lambda.run();
        System.out.println("lambda 任务在 run() 中执行 -> " + (lambdaRuns[0] == 1));

        section("thread-with-runnable");
        GreetingTask workerTask = new GreetingTask("Runnable");
        Thread worker = new Thread(workerTask, "worker-thread");
        worker.start();
        worker.join();
        System.out.println(workerTask.output);

        section("implement-without-extending-thread");
        GreetingTask task = new GreetingTask("直接调用");
        task.run();
        System.out.println(task.output);
        System.out.println("GreetingTask 是 Thread 子类 -> " + ((Object) task instanceof Thread));
        System.out.println("GreetingTask 实现了 Runnable -> " + (task instanceof Runnable));

        section("is-functional-interface");
        System.out.println("Runnable 是接口 -> " + Runnable.class.isInterface());
        System.out.println("只有一个抽象方法 run -> "
                + (Runnable.class.getMethods().length == 1
                && "run".equals(Runnable.class.getMethods()[0].getName())));

        section("exception-in-run");
        Runnable failing = () -> {
            throw new IllegalStateException("run 内部失败");
        };
        try {
            failing.run();
        } catch (RuntimeException e) {
            System.out.println("直接调用 run 时异常向外传播 -> " + e.getClass().getSimpleName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("shared-state");
        int[] counter = {0};
        Runnable increment = () -> counter[0]++;
        increment.run();
        increment.run();
        increment.run();
        System.out.println("执行三次后的计数 -> " + counter[0]);
    }
}
