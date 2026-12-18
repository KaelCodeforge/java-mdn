import java.util.function.LongFunction;

/** LongFunction：把 long 映射成任意类型的结果 */
public class LongFunctionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        LongFunction<String> format = v -> "值=" + v;
        System.out.println("format.apply(9000000000L): " + format.apply(9000000000L));
        LongFunction<Long> plusOne = v -> v + 1;
        System.out.println("plusOne.apply(41L): " + plusOne.apply(41L));

        section("apply-basic");
        LongFunction<String> classify = v -> v < 0 ? "负数" : (v == 0 ? "零" : "正数");
        System.out.println("classify.apply(Long.MIN_VALUE): " + classify.apply(Long.MIN_VALUE));
        System.out.println("classify.apply(0L): " + classify.apply(0L));
        System.out.println("classify.apply(3000000000L): " + classify.apply(3000000000L));
        LongFunction<String> describe = v -> "long:" + v;
        System.out.println("describe.apply(42L): " + describe.apply(42L));

        section("apply-overflow");
        System.out.println("plusOne.apply(Long.MAX_VALUE): " + plusOne.apply(Long.MAX_VALUE));
        System.out.println("plusOne.apply(Long.MIN_VALUE): " + plusOne.apply(Long.MIN_VALUE));
        LongFunction<Long> negate = v -> -v;
        System.out.println("negate.apply(Long.MIN_VALUE): " + negate.apply(Long.MIN_VALUE));

        section("apply-to-int");
        LongFunction<Integer> narrow = v -> (int) v;
        System.out.println("narrow.apply(3000000000L): " + narrow.apply(3000000000L));
        LongFunction<Integer> exact = Math::toIntExact;
        try {
            exact.apply(3000000000L);
        } catch (ArithmeticException e) {
            System.out.println("toIntExact 超出 int 范围抛出: " + e.getClass().getSimpleName()
                    + "，消息: " + e.getMessage());
        }

        section("apply-null-result");
        LongFunction<String> onlyEven = v -> v % 2 == 0 ? "偶数" : null;
        System.out.println("onlyEven.apply(4L): " + onlyEven.apply(4L));
        System.out.println("onlyEven.apply(3L): " + onlyEven.apply(3L));
    }
}
