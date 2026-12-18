/**
 * IllegalStateException：对象状态不允许当前操作的示例。
 */
public class IllegalStateExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("custom-state-check");
        class Connection {
            private boolean open = true;

            void close() {
                open = false;
            }

            void send(String message) {
                if (!open) {
                    throw new IllegalStateException("连接已关闭，无法发送: " + message);
                }
            }
        }
        Connection connection = new Connection();
        connection.send("hello");
        System.out.println("打开状态下 send 正常返回");
        connection.close();
        try {
            connection.send("world");
        } catch (IllegalStateException e) {
            System.out.println("关闭后再发送 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        section("iterator-remove-twice");
        java.util.List<String> list = new java.util.ArrayList<>();
        list.add("a");
        list.add("b");
        java.util.Iterator<String> iterator = list.iterator();
        iterator.next();
        iterator.remove();
        try {
            iterator.remove();
        } catch (IllegalStateException e) {
            System.out.println("连续两次 remove() -> " + e.getClass().getName());
        }

        section("iterator-remove-before-next");
        java.util.List<String> list2 = new java.util.ArrayList<>();
        list2.add("a");
        list2.add("b");
        java.util.Iterator<String> fresh = list2.iterator();
        try {
            fresh.remove();
        } catch (IllegalStateException e) {
            System.out.println("next() 之前 remove() -> " + e.getClass().getName());
        }

        section("stream-reuse");
        java.util.stream.Stream<String> stream = java.util.Arrays.asList("x", "y").stream();
        System.out.println("第一次 count -> " + stream.count());
        try {
            stream.count();
        } catch (IllegalStateException e) {
            System.out.println("流再次使用 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
