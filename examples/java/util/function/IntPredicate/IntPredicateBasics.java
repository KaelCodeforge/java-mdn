import java.util.function.IntPredicate;

/** IntPredicate：判断一个 int 是否满足条件，以及 and / or / negate 组合与短路行为 */
public class IntPredicateBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        IntPredicate isPositive = value -> value > 0;
        System.out.println("isPositive.test(7): " + isPositive.test(7));
        System.out.println("isPositive.test(-1): " + isPositive.test(-1));

        section("test-basic");
        IntPredicate isEven = value -> value % 2 == 0;
        System.out.println("isEven.test(4): " + isEven.test(4));
        System.out.println("isEven.test(5): " + isEven.test(5));
        System.out.println("isEven.test(0): " + isEven.test(0));

        section("and-basic");
        IntPredicate positive = value -> value > 0;
        IntPredicate even = value -> value % 2 == 0;
        IntPredicate positiveEven = positive.and(even);
        System.out.println("and.test(4): " + positiveEven.test(4));
        System.out.println("and.test(3): " + positiveEven.test(3));
        System.out.println("and.test(-2): " + positiveEven.test(-2));

        section("and-short-circuit");
        final int[] calls = {0};
        IntPredicate counting = value -> {
            calls[0]++;
            return value % 2 == 0;
        };
        IntPredicate alwaysFalse = value -> false;
        IntPredicate andComposed = alwaysFalse.and(counting);
        System.out.println("and 短路结果: " + andComposed.test(2) + "，右侧调用次数: " + calls[0]);

        section("and-null");
        IntPredicate nonNull = value -> value > 0;
        try {
            nonNull.and(null);
        } catch (NullPointerException e) {
            System.out.println("and(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("or-basic");
        IntPredicate negative = value -> value < 0;
        IntPredicate zero = value -> value == 0;
        IntPredicate nonPositive = negative.or(zero);
        System.out.println("or.test(-3): " + nonPositive.test(-3));
        System.out.println("or.test(0): " + nonPositive.test(0));
        System.out.println("or.test(3): " + nonPositive.test(3));

        section("or-short-circuit");
        final int[] orCalls = {0};
        IntPredicate orCounting = value -> {
            orCalls[0]++;
            return value < 0;
        };
        IntPredicate alwaysTrue = value -> true;
        IntPredicate orComposed = alwaysTrue.or(orCounting);
        System.out.println("or 短路结果: " + orComposed.test(2) + "，右侧调用次数: " + orCalls[0]);

        section("or-null");
        IntPredicate nonNullOr = value -> value > 0;
        try {
            nonNullOr.or(null);
        } catch (NullPointerException e) {
            System.out.println("or(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("negate-basic");
        IntPredicate isEvenNegate = value -> value % 2 == 0;
        IntPredicate isOdd = isEvenNegate.negate();
        System.out.println("原判断(4): " + isEvenNegate.test(4) + "，取反(4): " + isOdd.test(4));
        System.out.println("原判断(3): " + isEvenNegate.test(3) + "，取反(3): " + isOdd.test(3));
    }
}
