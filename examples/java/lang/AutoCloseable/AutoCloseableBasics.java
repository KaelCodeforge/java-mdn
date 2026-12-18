import java.util.ArrayList;
import java.util.List;

/**
 * AutoCloseable 类页示例。
 */
public class AutoCloseableBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("try-with-resources");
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
        System.out.println("退出 try 后，已关闭 -> " + resource.isClosed());

        section("explicit-close");
        class ManualResource implements AutoCloseable {
            private boolean closed = false;

            @Override
            public void close() {
                closed = true;
            }

            boolean isClosed() {
                return closed;
            }
        }
        ManualResource manual = new ManualResource();
        manual.close();
        System.out.println("手工调用 close() 后，已关闭 -> " + manual.isClosed());

        section("close-order");
        class NamedResource implements AutoCloseable {
            private final String id;
            private final List<String> log;

            NamedResource(String id, List<String> log) {
                this.id = id;
                this.log = log;
            }

            @Override
            public void close() {
                log.add(id);
            }
        }
        List<String> closedOrder = new ArrayList<String>();
        try (NamedResource first = new NamedResource("A", closedOrder);
             NamedResource second = new NamedResource("B", closedOrder)) {
            System.out.println("try 块内，关闭顺序记录 -> " + closedOrder);
        }
        System.out.println("退出 try 后关闭顺序 -> " + closedOrder);

        section("close-throws");
        class Failing implements AutoCloseable {
            @Override
            public void close() throws Exception {
                throw new Exception("关闭失败");
            }
        }
        try (Failing failing = new Failing()) {
            System.out.println("try 块正常结束");
        } catch (Exception e) {
            System.out.println("捕获 close() 抛出的异常 -> " + e.getMessage());
        }

        section("suppressed-exception");
        class Broken implements AutoCloseable {
            @Override
            public void close() throws Exception {
                throw new Exception("关闭时出错");
            }
        }
        try (Broken broken = new Broken()) {
            throw new IllegalStateException("主体操作失败");
        } catch (Exception e) {
            System.out.println("主体异常类型 -> " + e.getClass().getName());
            System.out.println("主体异常 -> " + e.getMessage());
            System.out.println("被抑制的异常数 -> " + e.getSuppressed().length);
            System.out.println("被抑制的异常 -> " + e.getSuppressed()[0].getMessage());
        }
    }
}
