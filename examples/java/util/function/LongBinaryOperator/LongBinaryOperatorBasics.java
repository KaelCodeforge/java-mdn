import java.util.function.LongBinaryOperator;

/** LongBinaryOperator：两个 long 操作数算出一个 long 结果 */
public class LongBinaryOperatorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        LongBinaryOperator add = (left, right) -> left + right;
        System.out.println("add.applyAsLong(3000000000L, 4000000000L): "
                + add.applyAsLong(3000000000L, 4000000000L));
        LongBinaryOperator max = Math::max;
        System.out.println("max.applyAsLong(-1L, 1L): " + max.applyAsLong(-1L, 1L));

        section("apply-as-long-basic");
        LongBinaryOperator subtract = (a, b) -> a - b;
        System.out.println("subtract(10, 3): " + subtract.applyAsLong(10, 3));
        System.out.println("subtract(3, 10): " + subtract.applyAsLong(3, 10));
        LongBinaryOperator product = (a, b) -> a * b;
        System.out.println("product(2000000, 3000000): " + product.applyAsLong(2000000L, 3000000L));

        section("apply-as-long-order");
        LongBinaryOperator divide = (left, right) -> left / right;
        System.out.println("divide(100, 4): " + divide.applyAsLong(100L, 4L));
        System.out.println("divide(4, 100): " + divide.applyAsLong(4L, 100L));

        section("apply-as-long-overflow");
        LongBinaryOperator wrappingAdd = (a, b) -> a + b;
        System.out.println("Long.MAX_VALUE + 1: " + wrappingAdd.applyAsLong(Long.MAX_VALUE, 1L));
        System.out.println("Long.MIN_VALUE - 1: " + wrappingAdd.applyAsLong(Long.MIN_VALUE, -1L));

        section("apply-as-long-division-by-zero");
        LongBinaryOperator safeDivide = (left, right) -> left / right;
        try {
            safeDivide.applyAsLong(10L, 0L);
        } catch (ArithmeticException e) {
            System.out.println("除以 0 抛出: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
    }
}
