/**
 * IllegalAccessError 的构造器示例。
 */
public class IllegalAccessErrorConstructors {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        IllegalAccessError noArg = new IllegalAccessError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        IllegalAccessError withMessage = new IllegalAccessError("字段已无法访问");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        IllegalAccessError nullMessage = new IllegalAccessError((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("等同于不带消息的构造器 -> " + (nullMessage.getMessage() == null));

        section("constructors-unchecked");
        try {
            throw new IllegalAccessError("运行期访问被拒绝");
        } catch (IllegalAccessError e) {
            System.out.println("无需声明 throws 即可抛出 -> " + e.getMessage());
            System.out.println("是 Error 的子类 -> " + (e instanceof Error));
            System.out.println("是 LinkageError 的子类 -> " + (e instanceof LinkageError));
        }
    }
}
