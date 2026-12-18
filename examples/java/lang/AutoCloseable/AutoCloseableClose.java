/**
 * AutoCloseable.close() 的示例。
 */
public class AutoCloseableClose {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("close-on-exit");
        class Resource implements AutoCloseable {
            private boolean closed = false;

            @Override
            public void close() {
                closed = true;
            }

            boolean isClosed() {
                return closed;
            }
        }
        Resource resource = new Resource();
        try (Resource managed = resource) {
            System.out.println("try 块内，已关闭 -> " + managed.isClosed());
        }
        System.out.println("离开 try 后，已关闭 -> " + resource.isClosed());

        section("close-exception-suppressed");
        class Broken implements AutoCloseable {
            @Override
            public void close() throws Exception {
                throw new Exception("关闭失败");
            }
        }
        try (Broken broken = new Broken()) {
            throw new IllegalStateException("主体失败");
        } catch (Exception e) {
            System.out.println("主体异常类型 -> " + e.getClass().getName());
            System.out.println("主体异常消息 -> " + e.getMessage());
            System.out.println("被抑制的异常数 -> " + e.getSuppressed().length);
            System.out.println("被抑制的异常 -> " + e.getSuppressed()[0].getMessage());
        }

        section("not-required-idempotent");
        class Counter implements AutoCloseable {
            private int closeCount = 0;

            @Override
            public void close() {
                closeCount++;
            }

            int closeCount() {
                return closeCount;
            }
        }
        Counter counter = new Counter();
        counter.close();
        counter.close();
        System.out.println("close() 调用两次后计数 -> " + counter.closeCount());

        section("specific-exception");
        class Failing implements AutoCloseable {
            @Override
            public void close() throws java.io.IOException {
                throw new java.io.IOException("磁盘已满");
            }
        }
        try {
            new Failing().close();
        } catch (java.io.IOException e) {
            System.out.println("捕获更具体的异常 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}
