import java.util.function.ToLongFunction;

/** ToLongFunction：接收一个参数、产生 long 结果的函数式接口 */
public class ToLongFunctionJob113 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-basics");
        ToLongFunction<String> length = String::length;
        System.out.println("length.applyAsLong(\"java\"): " + length.applyAsLong("java"));
        System.out.println("length.applyAsLong(\"\"): " + length.applyAsLong(""));
        ToLongFunction<Integer> squared = value -> (long) value * value;
        System.out.println("squared.applyAsLong(10): " + squared.applyAsLong(10));
        System.out.println("是函数式接口: " + ToLongFunction.class.isAnnotationPresent(FunctionalInterface.class));
        java.util.List<String> words = java.util.Arrays.asList("a", "bb", "ccc");
        System.out.println("mapToLong 求和: " + words.stream().mapToLong(length).sum());

        section("apply-as-long-basic");
        ToLongFunction<String> parse = Long::parseLong;
        System.out.println("parse.applyAsLong(\"1234567890123\"): " + parse.applyAsLong("1234567890123"));
        ToLongFunction<Integer> factorial = value -> {
            long result = 1;
            for (int i = 2; i <= value; i++) {
                result *= i;
            }
            return result;
        };
        System.out.println("factorial.applyAsLong(10): " + factorial.applyAsLong(10));
        System.out.println("factorial.applyAsLong(20): " + factorial.applyAsLong(20));

        section("apply-as-long-conversion");
        ToLongFunction<Integer> widen = value -> value;
        System.out.println("widen.applyAsLong(42): " + widen.applyAsLong(42));
        System.out.println("widen.applyAsLong(Integer.MAX_VALUE): " + widen.applyAsLong(Integer.MAX_VALUE));
        ToLongFunction<Double> truncate = value -> (long) (double) value;
        System.out.println("truncate.applyAsLong(3.9): " + truncate.applyAsLong(3.9));
        System.out.println("truncate.applyAsLong(-3.9): " + truncate.applyAsLong(-3.9));
        System.out.println("truncate.applyAsLong(Double.NaN): " + truncate.applyAsLong(Double.NaN));
        System.out.println("truncate.applyAsLong(Double.POSITIVE_INFINITY): " + truncate.applyAsLong(Double.POSITIVE_INFINITY));

        section("apply-as-long-overflow");
        ToLongFunction<Long> increment = value -> value + 1;
        System.out.println("increment.applyAsLong(Long.MAX_VALUE): " + increment.applyAsLong(Long.MAX_VALUE));
        System.out.println("increment.applyAsLong(Long.MIN_VALUE): " + increment.applyAsLong(Long.MIN_VALUE));

        section("apply-as-long-null");
        ToLongFunction<String> safeLength = text -> text == null ? 0L : text.length();
        System.out.println("safeLength.applyAsLong(null): " + safeLength.applyAsLong(null));
        try {
            length.applyAsLong(null);
        } catch (NullPointerException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName());
        }

        section("apply-as-long-exception");
        try {
            parse.applyAsLong("12.5");
        } catch (NumberFormatException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
