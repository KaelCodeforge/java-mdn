/**
 * IllegalAccessError 的层次与使用方式示例。
 */
public class IllegalAccessErrorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("hierarchy");
        System.out.println("父类 -> " + IllegalAccessError.class.getSuperclass().getName());
        System.out.println("是 Error -> " + Error.class.isAssignableFrom(IllegalAccessError.class));
        System.out.println("是 Exception -> " + Exception.class.isAssignableFrom(IllegalAccessError.class));

        section("construct-and-catch");
        try {
            throw new IllegalAccessError("访问了 private 成员");
        } catch (IllegalAccessError e) {
            System.out.println("捕获到 -> " + e);
            System.out.println("getMessage() -> " + e.getMessage());
        }

        section("catch-as-linkage-error");
        try {
            throw new IllegalAccessError("类定义不兼容");
        } catch (LinkageError e) {
            System.out.println("按父类 LinkageError 捕获 -> " + e.getClass().getName());
            System.out.println("说明 -> " + e.getMessage());
        }
    }
}
