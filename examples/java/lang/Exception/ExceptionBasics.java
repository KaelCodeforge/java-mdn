/**
 * Exception 类页示例。
 */
public class ExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static void checkedMethod() throws Exception {
        throw new Exception("受检异常");
    }

    static void uncheckedMethod() {
        throw new IllegalStateException("非受检异常");
    }

    public static void main(String[] args) {
        section("construct-and-catch");
        Exception e = new Exception("普通异常");
        System.out.println("getMessage() -> " + e.getMessage());
        System.out.println("是 Throwable -> " + (e instanceof Throwable));
        System.out.println("是 Exception -> " + (e instanceof Exception));

        section("checked-requires-declaration");
        try {
            checkedMethod();
        } catch (Exception ex) {
            System.out.println("必须 catch 或 throws -> " + ex.getMessage());
            System.out.println("类名 -> " + ex.getClass().getName());
        }

        section("unchecked-subclass");
        try {
            uncheckedMethod();
        } catch (Exception ex) {
            System.out.println("RuntimeException 也是 Exception 子类 -> " + (ex instanceof RuntimeException));
            System.out.println("方法无需声明 throws -> " + ex.getMessage());
        }

        section("wrapping-cause");
        IllegalStateException root = new IllegalStateException("根本原因");
        Exception wrapped = new Exception("外层信息", root);
        System.out.println("getMessage() -> " + wrapped.getMessage());
        System.out.println("cause 是传入对象 -> " + (wrapped.getCause() == root));
        System.out.println("消息不自动并入 cause 的消息 -> " + !wrapped.getMessage().contains(root.getMessage()));
    }
}
