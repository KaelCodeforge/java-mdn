/**
 * NoSuchFieldError 类页示例：构造、消息与继承关系。
 */
public class NoSuchFieldErrorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        NoSuchFieldError noArg = new NoSuchFieldError();
        System.out.println("无参构造的消息: " + noArg.getMessage());
        System.out.println("是 IncompatibleClassChangeError 吗: " + (noArg instanceof IncompatibleClassChangeError));
        System.out.println("是 LinkageError 吗: " + (noArg instanceof LinkageError));
        System.out.println("是 Error 吗: " + (noArg instanceof Error));
        System.out.println("是 Throwable 吗: " + (noArg instanceof Throwable));

        section("message");
        NoSuchFieldError withMessage = new NoSuchFieldError("字段 value 在运行期已不存在");
        System.out.println("带消息构造: " + withMessage.getMessage());
        System.out.println("类名: " + withMessage.getClass().getName());

        section("catch-as-error");
        try {
            throw new NoSuchFieldError("模拟字段被删除");
        } catch (Error e) {
            System.out.println("按 Error 捕获: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("catch-as-linkage-error");
        try {
            throw new NoSuchFieldError("模拟二进制不兼容");
        } catch (LinkageError e) {
            System.out.println("按 LinkageError 捕获: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("catch-exact");
        try {
            throw new NoSuchFieldError();
        } catch (NoSuchFieldError e) {
            System.out.println("按 NoSuchFieldError 精确捕获，消息: " + e.getMessage());
        }
    }
}
