import java.util.function.ToLongBiFunction;

/** ToLongBiFunction：接收两个参数、返回一个 long 结果的函数 */
public class ToLongBiFunctionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-basics");
        ToLongBiFunction<Integer, Integer> product = (left, right) -> (long) left * right;
        System.out.println("product.applyAsLong(100000, 100000): " + product.applyAsLong(100000, 100000));
        System.out.println("是函数式接口: " + ToLongBiFunction.class.isAnnotationPresent(FunctionalInterface.class));

        section("apply-as-long-basic");
        ToLongBiFunction<String, Integer> repeatCount = (text, times) -> (long) text.length() * times;
        System.out.println("repeatCount.applyAsLong(\"abc\", 1_000_000_000): "
                + repeatCount.applyAsLong("abc", 1_000_000_000));
        ToLongBiFunction<Long, Long> max = Math::max;
        System.out.println("max.applyAsLong(-5L, 8L): " + max.applyAsLong(-5L, 8L));
        ToLongBiFunction<Integer, Integer> toLongSum = (left, right) -> (long) left + right;
        System.out.println("toLongSum.applyAsLong(Integer.MAX_VALUE, Integer.MAX_VALUE): "
                + toLongSum.applyAsLong(Integer.MAX_VALUE, Integer.MAX_VALUE));

        section("apply-as-long-overflow");
        ToLongBiFunction<Integer, Integer> intProduct = (left, right) -> left * right;
        System.out.println("intProduct.applyAsLong(100000, 100000): " + intProduct.applyAsLong(100000, 100000));
        ToLongBiFunction<Long, Long> longAdd = (left, right) -> left + right;
        System.out.println("longAdd.applyAsLong(Long.MAX_VALUE, 1L): " + longAdd.applyAsLong(Long.MAX_VALUE, 1L));
        ToLongBiFunction<Integer, Integer> powers = (base, exponent) -> {
            long result = 1;
            for (int i = 0; i < exponent; i++) {
                result *= base;
            }
            return result;
        };
        System.out.println("powers.applyAsLong(2, 10): " + powers.applyAsLong(2, 10));
        System.out.println("powers.applyAsLong(2, 63): " + powers.applyAsLong(2, 63));

        section("apply-as-long-null");
        ToLongBiFunction<String, Long> lengthOrFallback = (text, fallback) -> text == null ? fallback : text.length();
        System.out.println("lengthOrFallback.applyAsLong(null, -1L): " + lengthOrFallback.applyAsLong(null, -1L));
        System.out.println("lengthOrFallback.applyAsLong(\"abcd\", -1L): " + lengthOrFallback.applyAsLong("abcd", -1L));

        section("apply-as-long-exception");
        ToLongBiFunction<String, Integer> parseLong = (text, radix) -> {
            if (radix < Character.MIN_RADIX || radix > Character.MAX_RADIX) {
                throw new IllegalArgumentException("基数必须在 2 到 36 之间: " + radix);
            }
            return Long.parseLong(text, radix);
        };
        System.out.println("parseLong.applyAsLong(\"7fffffffffffffff\", 16): "
                + parseLong.applyAsLong("7fffffffffffffff", 16));
        try {
            parseLong.applyAsLong("ffffffffffffffff", 16);
        } catch (NumberFormatException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            parseLong.applyAsLong("10", 37);
        } catch (IllegalArgumentException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            parseLong.applyAsLong("zz", 10);
        } catch (NumberFormatException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
