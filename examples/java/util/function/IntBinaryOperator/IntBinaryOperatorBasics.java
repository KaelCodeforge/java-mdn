import java.util.function.IntBinaryOperator;

/** IntBinaryOperator：两个 int 操作数的二元运算，以及参数顺序、溢出回绕与除零异常 */
public class IntBinaryOperatorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        IntBinaryOperator add = (left, right) -> left + right;
        IntBinaryOperator max = Math::max;
        System.out.println("add.applyAsInt(15, 27): " + add.applyAsInt(15, 27));
        System.out.println("max.applyAsInt(15, 27): " + max.applyAsInt(15, 27));

        section("apply-as-int-basic");
        IntBinaryOperator multiply = (left, right) -> left * right;
        System.out.println("multiply(6, 7): " + multiply.applyAsInt(6, 7));
        IntBinaryOperator gcd = IntBinaryOperatorBasics::gcd;
        System.out.println("gcd(48, 18): " + gcd.applyAsInt(48, 18));

        section("apply-as-int-order");
        IntBinaryOperator subtract = (left, right) -> left - right;
        System.out.println("subtract(10, 3): " + subtract.applyAsInt(10, 3));
        System.out.println("subtract(3, 10): " + subtract.applyAsInt(3, 10));
        IntBinaryOperator divide = (left, right) -> left / right;
        System.out.println("divide(100, 4): " + divide.applyAsInt(100, 4));
        System.out.println("divide(4, 100): " + divide.applyAsInt(4, 100));

        section("apply-as-int-overflow");
        IntBinaryOperator addOverflow = (left, right) -> left + right;
        System.out.println("MAX_VALUE + 1: " + addOverflow.applyAsInt(Integer.MAX_VALUE, 1));
        IntBinaryOperator multiplyOverflow = (left, right) -> left * right;
        System.out.println("100000 * 100000: " + multiplyOverflow.applyAsInt(100000, 100000));

        section("apply-as-int-exception");
        IntBinaryOperator divideZero = (left, right) -> left / right;
        try {
            divideZero.applyAsInt(1, 0);
        } catch (ArithmeticException e) {
            System.out.println("除以 0 抛出: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
