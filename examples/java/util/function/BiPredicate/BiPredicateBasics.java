import java.util.function.BiPredicate;

/** BiPredicate：接收两个参数的判断，以及 and / or / negate 组合与短路行为 */
public class BiPredicateBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        BiPredicate<String, String> sameLength = (first, second) -> first.length() == second.length();
        System.out.println("sameLength.test(\"cat\", \"dog\"): " + sameLength.test("cat", "dog"));
        System.out.println("sameLength.test(\"cat\", \"bird\"): " + sameLength.test("cat", "bird"));

        section("test-basic");
        BiPredicate<Integer, Integer> greaterThan = (first, second) -> first > second;
        System.out.println("greaterThan.test(5, 3): " + greaterThan.test(5, 3));
        System.out.println("greaterThan.test(3, 5): " + greaterThan.test(3, 5));
        System.out.println("greaterThan.test(4, 4): " + greaterThan.test(4, 4));
        BiPredicate<String, Integer> longerThan = (text, length) -> text.length() > length;
        System.out.println("longerThan.test(\"hello\", 3): " + longerThan.test("hello", 3));
        System.out.println("longerThan.test(\"hi\", 3): " + longerThan.test("hi", 3));

        section("test-exception");
        BiPredicate<Integer, Integer> divides = (dividend, divisor) -> dividend % divisor == 0;
        System.out.println("divides.test(10, 2): " + divides.test(10, 2));
        try {
            divides.test(10, 0);
        } catch (ArithmeticException e) {
            System.out.println("test(10, 0) 抛出: " + e.getClass().getSimpleName());
        }

        section("and-basic");
        BiPredicate<Integer, Integer> greater = (first, second) -> first > second;
        BiPredicate<Integer, Integer> evenSum = (first, second) -> (first + second) % 2 == 0;
        BiPredicate<Integer, Integer> greaterAndEvenSum = greater.and(evenSum);
        System.out.println("and.test(5, 3): " + greaterAndEvenSum.test(5, 3));
        System.out.println("and.test(5, 4): " + greaterAndEvenSum.test(5, 4));
        System.out.println("and.test(2, 5): " + greaterAndEvenSum.test(2, 5));

        section("and-short-circuit");
        final int[] calls = {0};
        BiPredicate<String, String> counting = (first, second) -> {
            calls[0]++;
            return first.length() == second.length();
        };
        BiPredicate<String, String> alwaysFalse = (first, second) -> false;
        BiPredicate<String, String> andComposed = alwaysFalse.and(counting);
        System.out.println("and 短路结果: " + andComposed.test("cat", "dog") + "，右侧调用次数: " + calls[0]);

        section("and-null");
        BiPredicate<String, String> nonNull = (first, second) -> true;
        try {
            nonNull.and(null);
        } catch (NullPointerException e) {
            System.out.println("and(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("or-basic");
        BiPredicate<Integer, Integer> hasNegative = (first, second) -> first < 0 || second < 0;
        BiPredicate<Integer, Integer> bothZero = (first, second) -> first == 0 && second == 0;
        BiPredicate<Integer, Integer> negativeOrBothZero = hasNegative.or(bothZero);
        System.out.println("or.test(1, -2): " + negativeOrBothZero.test(1, -2));
        System.out.println("or.test(0, 0): " + negativeOrBothZero.test(0, 0));
        System.out.println("or.test(1, 2): " + negativeOrBothZero.test(1, 2));

        section("or-short-circuit");
        final int[] orCalls = {0};
        BiPredicate<String, String> orCounting = (first, second) -> {
            orCalls[0]++;
            return first.isEmpty();
        };
        BiPredicate<String, String> alwaysTrue = (first, second) -> true;
        BiPredicate<String, String> orComposed = alwaysTrue.or(orCounting);
        System.out.println("or 短路结果: " + orComposed.test("x", "y") + "，右侧调用次数: " + orCalls[0]);

        section("or-null");
        BiPredicate<String, String> nonNullOr = (first, second) -> true;
        try {
            nonNullOr.or(null);
        } catch (NullPointerException e) {
            System.out.println("or(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("negate-basic");
        BiPredicate<String, String> sameLengthNegate = (first, second) -> first.length() == second.length();
        BiPredicate<String, String> differentLength = sameLengthNegate.negate();
        System.out.println("原判断(\"cat\", \"dog\"): " + sameLengthNegate.test("cat", "dog")
                + "，取反: " + differentLength.test("cat", "dog"));
        System.out.println("原判断(\"cat\", \"bird\"): " + sameLengthNegate.test("cat", "bird")
                + "，取反: " + differentLength.test("cat", "bird"));
    }
}
