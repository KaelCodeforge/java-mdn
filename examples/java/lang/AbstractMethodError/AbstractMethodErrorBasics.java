/** AbstractMethodError：构造、异常消息、以及它作为 Error 的分类 */
public class AbstractMethodErrorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        AbstractMethodError e1 = new AbstractMethodError();
        System.out.println("无参构造的消息: " + e1.getMessage());
        System.out.println("是 Error 吗: " + (e1 instanceof Error));
        System.out.println("是 Throwable 吗: " + (e1 instanceof Throwable));

        section("message");
        AbstractMethodError e2 = new AbstractMethodError("实现类没有覆盖新加的抽象方法");
        System.out.println("带消息构造: " + e2.getMessage());
        System.out.println("类名: " + e2.getClass().getName());

        section("catch-as-error");
        try {
            throw new AbstractMethodError("模拟调用到抽象方法");
        } catch (Error e) {
            System.out.println("按 Error 捕获: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("catch-exact");
        try {
            throw new AbstractMethodError();
        } catch (AbstractMethodError e) {
            System.out.println("按 AbstractMethodError 精确捕获，消息: " + e.getMessage());
        }
    }
}
