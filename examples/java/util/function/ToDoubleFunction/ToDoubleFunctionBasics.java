import java.util.function.ToIntFunction;
import java.util.function.ToDoubleFunction;

/** ToDoubleFunction：接收一个参数、返回一个 double 结果的函数 */
public class ToDoubleFunctionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-basics");
        ToDoubleFunction<String> length = text -> text.length();
        System.out.println("length.applyAsDouble(\"java\"): " + length.applyAsDouble("java"));
        ToDoubleFunction<Integer> half = value -> value / 2.0;
        System.out.println("half.applyAsDouble(5): " + half.applyAsDouble(5));
        System.out.println("是函数式接口: " + ToDoubleFunction.class.isAnnotationPresent(FunctionalInterface.class));

        section("apply-as-double-basic");
        ToDoubleFunction<Integer> celsiusToF = c -> c * 9.0 / 5 + 32;
        System.out.println("0C -> " + celsiusToF.applyAsDouble(0));
        System.out.println("100C -> " + celsiusToF.applyAsDouble(100));
        System.out.println("-40C -> " + celsiusToF.applyAsDouble(-40));
        ToDoubleFunction<Double> square = Math::sqrt;
        System.out.println("sqrt.applyAsDouble(16.0): " + square.applyAsDouble(16.0));

        section("apply-as-double-truncation");
        ToDoubleFunction<Integer> truncHalf = value -> value / 2;
        System.out.println("truncHalf.applyAsDouble(5): " + truncHalf.applyAsDouble(5));
        System.out.println("half.applyAsDouble(5): " + half.applyAsDouble(5));
        System.out.println("half.applyAsDouble(-5): " + half.applyAsDouble(-5));
        ToDoubleFunction<Integer> asDouble = value -> value;
        System.out.println("asDouble.applyAsDouble(Integer.MAX_VALUE): " + asDouble.applyAsDouble(Integer.MAX_VALUE));

        section("apply-as-double-special");
        ToDoubleFunction<Integer> reciprocal = value -> 1.0 / value;
        System.out.println("reciprocal.applyAsDouble(0): " + reciprocal.applyAsDouble(0));
        System.out.println("reciprocal.applyAsDouble(-4): " + reciprocal.applyAsDouble(-4));
        ToDoubleFunction<Double> log = Math::log;
        System.out.println("log.applyAsDouble(-1.0): " + log.applyAsDouble(-1.0));
        System.out.println("log.applyAsDouble(0.0): " + log.applyAsDouble(0.0));
        System.out.println("log.applyAsDouble(1.0): " + log.applyAsDouble(1.0));

        section("apply-as-double-null");
        ToDoubleFunction<String> parse = Double::parseDouble;
        System.out.println("parse.applyAsDouble(\"2.5\"): " + parse.applyAsDouble("2.5"));
        try {
            parse.applyAsDouble(null);
        } catch (NullPointerException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName());
        }

        section("apply-as-double-exception");
        ToDoubleFunction<String> maybeParse = text -> {
            if (text.isEmpty()) {
                throw new IllegalArgumentException("空字符串无法解析");
            }
            return Double.parseDouble(text);
        };
        System.out.println("maybeParse.applyAsDouble(\"3.5\"): " + maybeParse.applyAsDouble("3.5"));
        try {
            maybeParse.applyAsDouble("");
        } catch (IllegalArgumentException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
