// @require-jdk 21
/**
 * MatchException 类页与构造器页示例。
 */
public class MatchExceptionBasics {

    record BrokenAccessor(String value) {
        @Override
        public String value() {
            throw new IllegalStateException("访问器读取失败");
        }
    }

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("accessor-throws");
        BrokenAccessor broken = new BrokenAccessor("x");
        try {
            if (broken instanceof BrokenAccessor(String s)) {
                throw new AssertionError("不应匹配到: " + s);
            }
        } catch (MatchException e) {
            System.out.println("抛出 -> " + e.getClass().getName());
            System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
            System.out.println("getCause() -> " + e.getCause());
            System.out.println("getCause().getMessage() -> " + e.getCause().getMessage());
        }

        section("throw-and-catch");
        try {
            throw new MatchException("模式匹配失败", new IllegalStateException("根因"));
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
            System.out.println("getMessage() -> " + e.getMessage());
        }

        section("constructor-message-cause");
        IllegalStateException cause = new IllegalStateException("根因异常");
        MatchException built = new MatchException("模式匹配意外失败", cause);
        System.out.println("getMessage() -> " + built.getMessage());
        System.out.println("getCause() == cause -> " + (built.getCause() == cause));
        System.out.println("toString() -> " + built);

        section("constructor-null-values");
        MatchException nullMessage = new MatchException(null, cause);
        System.out.println("message 为 null 时 getMessage() -> " + nullMessage.getMessage());
        System.out.println("getCause() == cause -> " + (nullMessage.getCause() == cause));
        MatchException nullCause = new MatchException("只有消息", null);
        System.out.println("cause 为 null 时 getCause() -> " + nullCause.getCause());
        System.out.println("cause 为 null 时 getMessage() -> " + nullCause.getMessage());
    }
}
