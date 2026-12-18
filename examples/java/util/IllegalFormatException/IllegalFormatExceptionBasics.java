import java.util.IllegalFormatException;

/**
 * IllegalFormatException 类页示例：作为格式错误异常族的公共父类被捕获。
 */
public class IllegalFormatExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("IllegalFormatException-class");
        System.out.println("是类 -> " + !IllegalFormatException.class.isInterface());
        System.out.println("父类是 IllegalArgumentException -> "
                + (IllegalFormatException.class.getSuperclass() == IllegalArgumentException.class));
        System.out.println("是 RuntimeException 子类 -> "
                + RuntimeException.class.isAssignableFrom(IllegalFormatException.class));
        System.out.println("public 构造器数量 -> " + IllegalFormatException.class.getConstructors().length);

        section("IllegalFormatException-conversion");
        try {
            String.format("%d", "not a number");
        } catch (IllegalFormatException e) {
            System.out.println("类型 -> " + e.getClass().getSimpleName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("IllegalFormatException-unknown-conversion");
        try {
            String.format("%q", "abc");
        } catch (IllegalFormatException e) {
            System.out.println("类型 -> " + e.getClass().getSimpleName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("IllegalFormatException-missing-argument");
        try {
            String.format("%s %s", "only-one");
        } catch (IllegalFormatException e) {
            System.out.println("类型 -> " + e.getClass().getSimpleName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("IllegalFormatException-catch-supertype");
        try {
            String.format("%d", "x");
        } catch (IllegalArgumentException e) {
            System.out.println("可被 IllegalArgumentException 捕获 -> true");
            System.out.println("捕获到的具体类型 -> " + e.getClass().getSimpleName());
        }
        System.out.println("格式化正常时不受影响 -> " + String.format("%s=%d", "answer", 42));
    }
}
