import java.util.function.LongPredicate;

/** LongPredicate：判断一个 long 是否满足条件，以及 and / or / negate 组合与短路行为 */
public class LongPredicateBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        LongPredicate isLarge = value -> value > 1_000_000_000L;
        System.out.println("isLarge.test(3_000_000_000L): " + isLarge.test(3_000_000_000L));
        System.out.println("isLarge.test(42L): " + isLarge.test(42L));

        section("test-basic");
        LongPredicate isEven = value -> value % 2 == 0;
        System.out.println("isEven.test(4L): " + isEven.test(4L));
        System.out.println("isEven.test(3000000001L): " + isEven.test(3000000001L));
        System.out.println("isEven.test(0L): " + isEven.test(0L));

        section("and-basic");
        LongPredicate positive = value -> value > 0;
        LongPredicate even = value -> value % 2 == 0;
        LongPredicate positiveEven = positive.and(even);
        System.out.println("and.test(4L): " + positiveEven.test(4L));
        System.out.println("and.test(3000000001L): " + positiveEven.test(3000000001L));
        System.out.println("and.test(-2L): " + positiveEven.test(-2L));

        section("and-short-circuit");
        final int[] calls = {0};
        LongPredicate counting = value -> {
            calls[0]++;
            return value % 2 == 0;
        };
        LongPredicate alwaysFalse = value -> false;
        LongPredicate andComposed = alwaysFalse.and(counting);
        System.out.println("and 短路结果: " + andComposed.test(2L) + "，右侧调用次数: " + calls[0]);

        section("and-null");
        LongPredicate nonNull = value -> value > 0;
        try {
            nonNull.and(null);
        } catch (NullPointerException e) {
            System.out.println("and(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("or-basic");
        LongPredicate negative = value -> value < 0;
        LongPredicate zero = value -> value == 0;
        LongPredicate nonPositive = negative.or(zero);
        System.out.println("or.test(-3L): " + nonPositive.test(-3L));
        System.out.println("or.test(0L): " + nonPositive.test(0L));
        System.out.println("or.test(3000000000L): " + nonPositive.test(3000000000L));

        section("or-short-circuit");
        final int[] orCalls = {0};
        LongPredicate orCounting = value -> {
            orCalls[0]++;
            return value < 0;
        };
        LongPredicate alwaysTrue = value -> true;
        LongPredicate orComposed = alwaysTrue.or(orCounting);
        System.out.println("or 短路结果: " + orComposed.test(2L) + "，右侧调用次数: " + orCalls[0]);

        section("or-null");
        LongPredicate nonNullOr = value -> value > 0;
        try {
            nonNullOr.or(null);
        } catch (NullPointerException e) {
            System.out.println("or(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("negate-basic");
        LongPredicate isEvenNegate = value -> value % 2 == 0;
        LongPredicate isOdd = isEvenNegate.negate();
        System.out.println("原判断(4L): " + isEvenNegate.test(4L) + "，取反(4L): " + isOdd.test(4L));
        System.out.println("原判断(3000000001L): " + isEvenNegate.test(3000000001L) + "，取反: " + isOdd.test(3000000001L));
    }
}
