/**
 * NoSuchMethodError 类页示例：构造、消息与继承关系。
 */
public class NoSuchMethodErrorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        NoSuchMethodError noArg = new NoSuchMethodError();
        System.out.println("无参构造的消息: " + noArg.getMessage());
        System.out.println("是 IncompatibleClassChangeError 吗: " + (noArg instanceof IncompatibleClassChangeError));
        System.out.println("是 LinkageError 吗: " + (noArg instanceof LinkageError));
        System.out.println("是 Error 吗: " + (noArg instanceof Error));
        System.out.println("是 Throwable 吗: " + (noArg instanceof Throwable));

        section("message");
        NoSuchMethodError withMessage = new NoSuchMethodError("方法 format(Ljava/lang/String;)V 在运行期已不存在");
        System.out.println("带消息构造: " + withMessage.getMessage());
        System.out.println("类名: " + withMessage.getClass().getName());

        section("catch-as-error");
        try {
            throw new NoSuchMethodError("模拟方法签名变化");
        } catch (Error e) {
            System.out.println("按 Error 捕获: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("catch-as-linkage-error");
        try {
            throw new NoSuchMethodError("模拟依赖版本不兼容");
        } catch (LinkageError e) {
            System.out.println("按 LinkageError 捕获: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("catch-exact");
        try {
            throw new NoSuchMethodError();
        } catch (NoSuchMethodError e) {
            System.out.println("按 NoSuchMethodError 精确捕获，消息: " + e.getMessage());
        }
    }
}
