public class ThreadJob021Runtime {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("activeCount-basic");
        int before = Thread.activeCount();
        java.util.concurrent.CountDownLatch ready = new java.util.concurrent.CountDownLatch(1);
        java.util.concurrent.CountDownLatch release = new java.util.concurrent.CountDownLatch(1);
        Thread worker = new Thread(() -> {
            ready.countDown();
            try {
                release.await();
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }, "activeCount-worker");
        worker.start();
        ready.await();
        int during = Thread.activeCount();
        release.countDown();
        worker.join();
        int after = Thread.activeCount();
        System.out.println("估算值至少为 1 -> " + (during >= 1));
        System.out.println("有存活子线程时计数大于启动前 -> " + (during > before));
        System.out.println("子线程结束后计数回落 -> " + (after <= during));

        section("enumerate-basic");
        Thread[] array = new Thread[16];
        int count = Thread.enumerate(array);
        boolean foundCurrent = false;
        for (int i = 0; i < count; i++) {
            if (array[i] == Thread.currentThread()) {
                foundCurrent = true;
            }
        }
        System.out.println("复制到数组的线程数不超过数组长度 -> " + (count <= array.length));
        System.out.println("数组里包含当前线程 -> " + foundCurrent);
        Thread[] tiny = new Thread[0];
        System.out.println("长度 0 的数组返回 0 -> " + Thread.enumerate(tiny));
        Thread[] one = new Thread[1];
        int filled = Thread.enumerate(one);
        System.out.println("长度 1 的数组最多填入 1 个 -> " + (filled <= 1));

        section("getAllStackTraces-basic");
        java.util.Map<Thread, StackTraceElement[]> all = Thread.getAllStackTraces();
        Thread currentThreadKey = Thread.currentThread();
        System.out.println("映射非空 -> " + !all.isEmpty());
        System.out.println("包含当前线程作为键 -> " + all.containsKey(currentThreadKey));
        StackTraceElement[] mine = all.get(currentThreadKey);
        System.out.println("当前线程的栈非空 -> " + (mine != null && mine.length > 0));
        boolean hasMain = false;
        for (StackTraceElement element : mine) {
            if ("main".equals(element.getMethodName())) {
                hasMain = true;
            }
        }
        System.out.println("当前线程栈顶 -> " + mine[0].getClassName() + "." + mine[0].getMethodName());
        System.out.println("当前线程的栈包含 main 方法 -> " + hasMain);
        boolean valuesAreArrays = true;
        for (StackTraceElement[] stack : all.values()) {
            if (stack == null) {
                valuesAreArrays = false;
            }
        }
        System.out.println("每个值都是 StackTraceElement 数组 -> " + valuesAreArrays);

        section("getStackTrace-basic");
        Thread neverStarted = new Thread(() -> {}, "never-started");
        System.out.println("未启动线程的栈长度 -> " + neverStarted.getStackTrace().length);
        StackTraceElement[] frames = Thread.currentThread().getStackTrace();
        boolean hasMainFrame = false;
        for (StackTraceElement element : frames) {
            if ("main".equals(element.getMethodName())) {
                hasMainFrame = true;
            }
        }
        System.out.println("当前线程栈包含 main 方法 -> " + hasMainFrame);
        System.out.println("栈顶元素所在类 -> " + frames[0].getClassName());
        java.util.concurrent.CountDownLatch stackReady = new java.util.concurrent.CountDownLatch(1);
        java.util.concurrent.CountDownLatch stackRelease = new java.util.concurrent.CountDownLatch(1);
        Thread sleeper = new Thread(() -> {
            stackReady.countDown();
            try {
                stackRelease.await();
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }, "stack-sleeper");
        sleeper.start();
        stackReady.await();
        StackTraceElement[] other = sleeper.getStackTrace();
        boolean hasThisClass = false;
        for (StackTraceElement element : other) {
            if (element.getClassName().endsWith("ThreadJob021Runtime")) {
                hasThisClass = true;
            }
        }
        System.out.println("运行中线程的栈非空 -> " + (other.length > 0));
        System.out.println("运行中线程的栈包含创建它的类 -> " + hasThisClass);
        stackRelease.countDown();
        sleeper.join();
        System.out.println("线程终止后的栈长度 -> " + sleeper.getStackTrace().length);

        section("dumpStack-basic");
        java.io.ByteArrayOutputStream captured = new java.io.ByteArrayOutputStream();
        java.io.PrintStream originalErr = System.err;
        System.setErr(new java.io.PrintStream(captured, true));
        try {
            Thread.dumpStack();
        } finally {
            System.setErr(originalErr);
        }
        String dumped = captured.toString();
        System.out.println("dumpStack() 写到标准错误的第一行 -> " + dumped.split("\\r?\\n")[0]);
        System.out.println("堆栈中包含当前类 -> " + dumped.contains("ThreadJob021Runtime"));
        System.out.println("堆栈中包含 main 方法 -> " + dumped.contains(".main("));

        section("checkAccess-basic");
        Thread accessThread = new Thread(() -> {}, "check-access");
        accessThread.checkAccess();
        Thread.currentThread().checkAccess();
        System.out.println("未安装 SecurityManager -> " + (System.getSecurityManager() == null));
        System.out.println("checkAccess() 无返回值，有权限时正常返回");

        section("countStackFrames-basic");
        Thread countFresh = new Thread(() -> {}, "never-started");
        System.out.println("未启动线程的栈帧数 -> " + countFresh.countStackFrames());
        java.util.concurrent.CountDownLatch countRelease = new java.util.concurrent.CountDownLatch(1);
        Thread running = new Thread(() -> {
            try {
                countRelease.await();
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }, "not-suspended");
        running.start();
        try {
            running.countStackFrames();
        } catch (IllegalThreadStateException ex) {
            System.out.println("运行中且未 suspend 的线程 -> " + ex.getClass().getName() + ": " + ex.getMessage());
        } finally {
            countRelease.countDown();
            running.join();
        }

        section("clone-basic");
        class CloneableThread extends Thread {
            Object copy() throws CloneNotSupportedException {
                return super.clone();
            }
        }
        CloneableThread original = new CloneableThread();
        original.setName("original");
        try {
            original.copy();
        } catch (CloneNotSupportedException ex) {
            System.out.println("clone() -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        Thread replacement = new Thread(() -> {}, original.getName());
        System.out.println("替代做法是新建线程并沿用名称 -> " + replacement.getName());

        section("destroy-basic");
        Thread thread = new Thread(() -> {}, "to-destroy");
        try {
            thread.destroy();
            System.out.println("destroy() 正常返回");
        } catch (NoSuchMethodError err) {
            System.out.println("destroy() -> " + err.getClass().getName() + ": " + err.getMessage());
        }
    }
}
