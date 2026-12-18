import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * ArithmeticException 类页示例。
 */
public class ArithmeticExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("integer-divide-by-zero");
        int divisor = 0;
        try {
            int result = 10 / divisor;
            divisor = result;
        } catch (ArithmeticException e) {
            System.out.println("10 / 0 -> " + e.getClass().getName());
            System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
        }

        section("modulo-by-zero");
        try {
            int rest = 10 % divisor;
            divisor = rest;
        } catch (ArithmeticException e) {
            System.out.println("10 % 0 -> " + e.getClass().getName());
        }

        section("bigdecimal-divide");
        BigDecimal one = new BigDecimal("1");
        BigDecimal three = new BigDecimal("3");
        try {
            one.divide(three);
        } catch (ArithmeticException e) {
            System.out.println("1 / 3 未指定舍入模式 -> " + e.getClass().getSimpleName());
        }
        System.out.println("指定舍入模式后 -> "
                + one.divide(three, 4, RoundingMode.HALF_UP).toPlainString());

        section("exact-overflow");
        try {
            Math.addExact(Integer.MAX_VALUE, 1);
        } catch (ArithmeticException e) {
            System.out.println("Math.addExact 溢出 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("throw-and-catch");
        try {
            throw new ArithmeticException("手工构造的算术异常");
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getMessage());
        }
    }
}
