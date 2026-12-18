import java.util.function.ToDoubleBiFunction;

/** ToDoubleBiFunction：接收两个参数、返回一个 double 结果的函数 */
public class ToDoubleBiFunctionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-basics");
        ToDoubleBiFunction<Integer, Integer> average = (left, right) -> (left + right) / 2.0;
        System.out.println("average.applyAsDouble(3, 4): " + average.applyAsDouble(3, 4));
        ToDoubleBiFunction<Double, Double> divide = (dividend, divisor) -> dividend / divisor;
        System.out.println("divide.applyAsDouble(7.0, 2.0): " + divide.applyAsDouble(7.0, 2.0));
        System.out.println("是函数式接口: " + ToDoubleBiFunction.class.isAnnotationPresent(FunctionalInterface.class));

        section("apply-as-double-basic");
        ToDoubleBiFunction<Integer, Integer> power = (base, exponent) -> Math.pow(base, exponent);
        System.out.println("power.applyAsDouble(2, 10): " + power.applyAsDouble(2, 10));
        ToDoubleBiFunction<Double, Double> weighted = (price, rate) -> price * (1 + rate);
        System.out.println("weighted.applyAsDouble(100.0, 0.15): " + weighted.applyAsDouble(100.0, 0.15));
        ToDoubleBiFunction<String, Integer> chars = (text, times) -> (double) text.length() * times;
        System.out.println("chars.applyAsDouble(\"abc\", 3): " + chars.applyAsDouble("abc", 3));

        section("apply-as-double-truncation");
        ToDoubleBiFunction<Integer, Integer> intDivide = (left, right) -> left / right;
        System.out.println("intDivide.applyAsDouble(7, 2): " + intDivide.applyAsDouble(7, 2));
        ToDoubleBiFunction<Integer, Integer> doubleDivide = (left, right) -> (double) left / right;
        System.out.println("doubleDivide.applyAsDouble(7, 2): " + doubleDivide.applyAsDouble(7, 2));
        System.out.println("doubleDivide.applyAsDouble(-7, 2): " + doubleDivide.applyAsDouble(-7, 2));
        System.out.println("doubleDivide.applyAsDouble(0, 0): " + doubleDivide.applyAsDouble(0, 0));
        System.out.println("doubleDivide.applyAsDouble(1, 0): " + doubleDivide.applyAsDouble(1, 0));
        System.out.println("doubleDivide.applyAsDouble(-1, 0): " + doubleDivide.applyAsDouble(-1, 0));

        section("apply-as-double-null");
        ToDoubleBiFunction<String, Integer> parseDouble = (text, radix) -> radix == 10
                ? Double.parseDouble(text)
                : (double) Integer.parseInt(text, radix);
        System.out.println("parseDouble.applyAsDouble(\"1.5\", 10): " + parseDouble.applyAsDouble("1.5", 10));
        System.out.println("parseDouble.applyAsDouble(\"ff\", 16): " + parseDouble.applyAsDouble("ff", 16));
        try {
            parseDouble.applyAsDouble(null, 10);
        } catch (NullPointerException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName());
        }

        section("apply-as-double-exception");
        ToDoubleBiFunction<String, String> ratio = (left, right) -> {
            int a = Integer.parseInt(left);
            int b = Integer.parseInt(right);
            if (b == 0) {
                throw new ArithmeticException("除数不能为零");
            }
            return (double) a / b;
        };
        System.out.println("ratio.applyAsDouble(\"6\", \"4\"): " + ratio.applyAsDouble("6", "4"));
        try {
            ratio.applyAsDouble("1", "0");
        } catch (ArithmeticException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            ratio.applyAsDouble("x", "2");
        } catch (NumberFormatException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
