/**
 * Error 类页示例。
 */
public class ErrorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static void failWithoutThrowsClause() {
        throw new Error("方法没有声明 throws 也能抛出 Error");
    }

    public static void main(String[] args) {
        section("construct");
        Error error = new Error("严重问题");
        System.out.println("getMessage() -> " + error.getMessage());
        System.out.println("是 Throwable -> " + (error instanceof Throwable));
        Object asObject = error;
        System.out.println("是 Exception -> " + (asObject instanceof Exception));

        section("unchecked-no-throws");
        try {
            failWithoutThrowsClause();
        } catch (Error e) {
            System.out.println("无需 throws 声明 -> " + e.getMessage());
        }

        section("catch-exception-misses-error");
        boolean caughtByException = false;
        try {
            try {
                throw new Error("严重错误");
            } catch (Exception e) {
                caughtByException = true;
            }
        } catch (Error e) {
            System.out.println("catch (Exception) 接得住吗 -> " + caughtByException);
            System.out.println("catch (Error) 接住了 -> " + e.getClass().getName());
        }

        section("wrapping");
        Error wrapped = new Error(new IllegalStateException("根因"));
        System.out.println("消息取自 cause.toString() -> " + wrapped.getMessage());
        System.out.println("原因是传入的对象 -> " + (wrapped.getCause() instanceof IllegalStateException));
    }
}
