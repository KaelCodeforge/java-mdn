/**
 * SecurityException 的基本用法示例。
 */
public class SecurityExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("manual-throw");
        try {
            throw new SecurityException("无权读取该文件");
        } catch (SecurityException e) {
            System.out.println("捕获类型 -> " + e.getClass().getName());
            System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
            System.out.println("是 RuntimeException 子类 -> "
                    + RuntimeException.class.isAssignableFrom(SecurityException.class));
            System.out.println("getMessage() -> " + e.getMessage());
            System.out.println("getCause() -> " + e.getCause());
        }

        section("wrap-cause");
        IllegalStateException root = new IllegalStateException("安全检查失败");
        SecurityException wrapped = new SecurityException("拒绝操作", root);
        System.out.println("getMessage() -> " + wrapped.getMessage());
        System.out.println("getCause() == root -> " + (wrapped.getCause() == root));

        section("hierarchy");
        System.out.println("直接父类 -> " + SecurityException.class.getSuperclass().getName());
        System.out.println("祖父类 -> "
                + SecurityException.class.getSuperclass().getSuperclass().getName());
    }
}
