import java.util.function.DoubleBinaryOperator;

/** DoubleBinaryOperator：两个 double 操作数的二元运算，以及参数顺序、NaN 与无穷大的处理 */
public class DoubleBinaryOperatorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        DoubleBinaryOperator add = (left, right) -> left + right;
        DoubleBinaryOperator max = Math::max;
        System.out.println("add.applyAsDouble(1.5, 2.25): " + add.applyAsDouble(1.5, 2.25));
        System.out.println("max.applyAsDouble(3.5, -2.0): " + max.applyAsDouble(3.5, -2.0));

        section("apply-as-double-basic");
        DoubleBinaryOperator multiply = (left, right) -> left * right;
        System.out.println("multiply(2.5, 4.0): " + multiply.applyAsDouble(2.5, 4.0));
        DoubleBinaryOperator addBasic = (left, right) -> left + right;
        System.out.println("add(0.1, 0.2): " + addBasic.applyAsDouble(0.1, 0.2));
        DoubleBinaryOperator hypot = Math::hypot;
        System.out.println("hypot(3.0, 4.0): " + hypot.applyAsDouble(3.0, 4.0));

        section("apply-as-double-order");
        DoubleBinaryOperator subtract = (left, right) -> left - right;
        System.out.println("subtract(10.0, 3.0): " + subtract.applyAsDouble(10.0, 3.0));
        System.out.println("subtract(3.0, 10.0): " + subtract.applyAsDouble(3.0, 10.0));

        section("apply-as-double-special");
        DoubleBinaryOperator divide = (left, right) -> left / right;
        System.out.println("divide(1.0, 0.0): " + divide.applyAsDouble(1.0, 0.0));
        System.out.println("divide(0.0, 0.0): " + divide.applyAsDouble(0.0, 0.0));
        System.out.println("multiply(NaN, 2.0): " + multiply.applyAsDouble(Double.NaN, 2.0));
    }
}
