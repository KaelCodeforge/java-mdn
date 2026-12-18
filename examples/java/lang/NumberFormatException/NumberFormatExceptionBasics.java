/**
 * NumberFormatException 类页示例：字符串转数字失败时抛出。
 */
public class NumberFormatExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("parse-int-invalid");
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("Integer.parseInt(\"abc\") -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("parse-long-overflow");
        try {
            Long.parseLong("99999999999999999999");
        } catch (NumberFormatException e) {
            System.out.println("Long.parseLong 溢出 -> " + e.getClass().getSimpleName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("parse-double-invalid");
        try {
            Double.parseDouble("1.2.3");
        } catch (NumberFormatException e) {
            System.out.println("Double.parseDouble(\"1.2.3\") -> " + e.getClass().getSimpleName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("parse-int-whitespace");
        try {
            Integer.parseInt(" 42 ");
        } catch (NumberFormatException e) {
            System.out.println("带空白的输入 -> " + e.getClass().getSimpleName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("catch-as-illegal-argument-exception");
        try {
            Integer.valueOf("12x");
        } catch (IllegalArgumentException e) {
            System.out.println("按 IllegalArgumentException 捕获 -> " + e.getClass().getName());
            System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
        }

        section("explicit-throw");
        try {
            throw new NumberFormatException("无法解析 {\"id\":\"x\"}");
        } catch (IllegalArgumentException e) {
            System.out.println("显式抛出并捕获 -> " + e.getClass().getName() + ": " + e.getMessage());
        }
    }
}
