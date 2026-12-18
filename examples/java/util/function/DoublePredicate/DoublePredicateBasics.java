import java.util.function.DoublePredicate;

/** DoublePredicate：判断一个 double 是否满足条件，以及 and / or / negate 组合与短路行为 */
public class DoublePredicateBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        DoublePredicate isPositive = value -> value > 0.0;
        System.out.println("isPositive.test(3.5): " + isPositive.test(3.5));
        System.out.println("isPositive.test(-1.25): " + isPositive.test(-1.25));

        section("test-basic");
        DoublePredicate isEvenInteger = value -> value == Math.rint(value) && Math.abs(value % 2.0) == 0.0;
        System.out.println("isEvenInteger.test(4.0): " + isEvenInteger.test(4.0));
        System.out.println("isEvenInteger.test(4.5): " + isEvenInteger.test(4.5));
        System.out.println("isEvenInteger.test(3.0): " + isEvenInteger.test(3.0));

        section("test-special-values");
        DoublePredicate isZero = value -> value == 0.0;
        System.out.println("isZero.test(0.0): " + isZero.test(0.0));
        System.out.println("isZero.test(-0.0): " + isZero.test(-0.0));
        System.out.println("isZero.test(Double.NaN): " + isZero.test(Double.NaN));
        System.out.println("isZero.test(Double.POSITIVE_INFINITY): " + isZero.test(Double.POSITIVE_INFINITY));

        section("and-basic");
        DoublePredicate positive = value -> value > 0.0;
        DoublePredicate belowTen = value -> value < 10.0;
        DoublePredicate positiveBelowTen = positive.and(belowTen);
        System.out.println("and.test(5.5): " + positiveBelowTen.test(5.5));
        System.out.println("and.test(12.0): " + positiveBelowTen.test(12.0));
        System.out.println("and.test(-3.0): " + positiveBelowTen.test(-3.0));

        section("and-short-circuit");
        final int[] calls = {0};
        DoublePredicate counting = value -> {
            calls[0]++;
            return value < 10.0;
        };
        DoublePredicate alwaysFalse = value -> false;
        DoublePredicate andComposed = alwaysFalse.and(counting);
        System.out.println("and 短路结果: " + andComposed.test(5.0) + "，右侧调用次数: " + calls[0]);

        section("and-null");
        DoublePredicate nonNull = value -> value > 0.0;
        try {
            nonNull.and(null);
        } catch (NullPointerException e) {
            System.out.println("and(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("or-basic");
        DoublePredicate negative = value -> value < 0.0;
        DoublePredicate isZeroOr = value -> value == 0.0;
        DoublePredicate nonPositive = negative.or(isZeroOr);
        System.out.println("or.test(-2.5): " + nonPositive.test(-2.5));
        System.out.println("or.test(0.0): " + nonPositive.test(0.0));
        System.out.println("or.test(2.5): " + nonPositive.test(2.5));

        section("or-short-circuit");
        final int[] orCalls = {0};
        DoublePredicate orCounting = value -> {
            orCalls[0]++;
            return value < 0.0;
        };
        DoublePredicate alwaysTrue = value -> true;
        DoublePredicate orComposed = alwaysTrue.or(orCounting);
        System.out.println("or 短路结果: " + orComposed.test(5.0) + "，右侧调用次数: " + orCalls[0]);

        section("or-null");
        DoublePredicate nonNullOr = value -> value > 0.0;
        try {
            nonNullOr.or(null);
        } catch (NullPointerException e) {
            System.out.println("or(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("negate-basic");
        DoublePredicate isEvenNegate = value -> value == Math.rint(value) && Math.abs(value % 2.0) == 0.0;
        DoublePredicate isNotEven = isEvenNegate.negate();
        System.out.println("原判断(4.0): " + isEvenNegate.test(4.0) + "，取反(4.0): " + isNotEven.test(4.0));
        System.out.println("原判断(3.0): " + isEvenNegate.test(3.0) + "，取反(3.0): " + isNotEven.test(3.0));
    }
}
