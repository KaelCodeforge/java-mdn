public class ThreadJob021Handlers {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("getContextClassLoader-basic");
        Thread current = Thread.currentThread();
        ClassLoader context = current.getContextClassLoader();
        System.out.println("当前线程有上下文类加载器 -> " + (context != null));
        Thread child = new Thread(() -> {}, "ctx-child");
        System.out.println("新线程默认继承创建者的上下文类加载器 -> " + (child.getContextClassLoader() == context));
        child.setContextClassLoader(null);
        System.out.println("子线程 setContextClassLoader(null) 后 getContextClassLoader() -> " + child.getContextClassLoader());
        System.out.println("当前线程的上下文类加载器不受影响 -> " + (current.getContextClassLoader() == context));

        section("getContextClassLoader-restore");
        Thread mainThread = Thread.currentThread();
        ClassLoader originalLoader = mainThread.getContextClassLoader();
        ClassLoader customLoader = new ClassLoader(originalLoader) {};
        mainThread.setContextClassLoader(customLoader);
        try {
            System.out.println("setContextClassLoader(custom) 后 getContextClassLoader() == custom -> "
                    + (mainThread.getContextClassLoader() == customLoader));
        } finally {
            mainThread.setContextClassLoader(originalLoader);
        }
        System.out.println("恢复后 getContextClassLoader() == original -> "
                + (mainThread.getContextClassLoader() == originalLoader));

        section("getDefaultUncaughtExceptionHandler-basic");
        Thread.UncaughtExceptionHandler saved = Thread.getDefaultUncaughtExceptionHandler();
        java.util.concurrent.atomic.AtomicReference<String> seen = new java.util.concurrent.atomic.AtomicReference<>();
        Thread.UncaughtExceptionHandler custom = (thread, error) ->
                seen.set(thread.getName() + " -> " + error);
        try {
            Thread.setDefaultUncaughtExceptionHandler(custom);
            System.out.println("设置后 getDefaultUncaughtExceptionHandler() == custom -> "
                    + (Thread.getDefaultUncaughtExceptionHandler() == custom));
            Thread worker = new Thread(() -> {
                throw new RuntimeException("from-worker");
            }, "default-handler-worker");
            worker.start();
            worker.join();
            System.out.println("默认处理器收到 -> " + seen.get());
        } finally {
            Thread.setDefaultUncaughtExceptionHandler(saved);
        }
        System.out.println("恢复后与保存的处理器相同 -> "
                + (Thread.getDefaultUncaughtExceptionHandler() == saved));
    }
}
