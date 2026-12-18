import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/** Predicate：test 判断、and / or 短路组合、negate 取反、isEqual 相等判断 */
public class PredicateBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-basics");
        Predicate<String> isEmpty = s -> s.isEmpty();
        List<String> words = Arrays.asList("a", "", "abc", "");
        List<String> nonEmpty = words.stream().filter(isEmpty.negate()).collect(Collectors.toList());
        System.out.println("原列表: " + words);
        System.out.println("过滤掉空串: " + nonEmpty);
        System.out.println("是 Predicate 实例: " + (isEmpty instanceof Predicate));

        section("test-basic");
        Predicate<Integer> positive = n -> n > 0;
        System.out.println("test(5): " + positive.test(5));
        System.out.println("test(0): " + positive.test(0));
        System.out.println("test(-3): " + positive.test(-3));
        Predicate<String> startsWithA = s -> s.startsWith("A");
        System.out.println("test(\"Apple\"): " + startsWithA.test("Apple"));
        System.out.println("test(\"banana\"): " + startsWithA.test("banana"));

        section("test-null");
        Predicate<String> isNull = s -> s == null;
        System.out.println("isNull.test(null): " + isNull.test(null));
        System.out.println("startsWithA.test(null): ");
        try {
            startsWithA.test(null);
        } catch (NullPointerException e) {
            System.out.println("  lambda 内部解引用 null 抛出: " + e.getClass().getSimpleName());
        }

        section("and-basic");
        Predicate<Integer> andPositive = n -> n > 0;
        Predicate<Integer> andEven = n -> n % 2 == 0;
        Predicate<Integer> positiveEven = andPositive.and(andEven);
        System.out.println("and.test(4): " + positiveEven.test(4));
        System.out.println("and.test(3): " + positiveEven.test(3));
        System.out.println("and.test(-2): " + positiveEven.test(-2));

        section("and-short-circuit");
        final int[] calls = {0};
        Predicate<Integer> counting = n -> {
            calls[0]++;
            return n % 2 == 0;
        };
        Predicate<Integer> alwaysFalse = n -> false;
        Predicate<Integer> leftFalse = alwaysFalse.and(counting);
        System.out.println("左侧为 false 时结果: " + leftFalse.test(2) + "，右侧调用次数: " + calls[0]);
        Predicate<Integer> alwaysTrue = n -> true;
        final int[] calls2 = {0};
        Predicate<Integer> counting2 = n -> {
            calls2[0]++;
            return n > 0;
        };
        Predicate<Integer> leftTrue = alwaysTrue.and(counting2);
        System.out.println("左侧为 true 时结果: " + leftTrue.test(2) + "，右侧调用次数: " + calls2[0]);

        section("and-null");
        Predicate<Integer> positiveForNull = n -> n > 0;
        try {
            positiveForNull.and(null);
        } catch (NullPointerException e) {
            System.out.println("and(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("and-exception");
        Predicate<String> boom = s -> {
            throw new IllegalStateException("右侧出错");
        };
        Predicate<String> alwaysTrueStr = s -> true;
        try {
            alwaysTrueStr.and(boom).test("x");
        } catch (IllegalStateException e) {
            System.out.println("右侧抛出的异常原样传递: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        final int[] rightCalls = {0};
        Predicate<String> leftBoom = s -> {
            throw new IllegalStateException("左侧出错");
        };
        Predicate<String> rightCounting = s -> {
            rightCalls[0]++;
            return true;
        };
        try {
            leftBoom.and(rightCounting).test("x");
        } catch (IllegalStateException e) {
            System.out.println("左侧抛异常原样传递: " + e.getMessage() + "，右侧调用次数: " + rightCalls[0]);
        }

        section("or-basic");
        Predicate<Integer> negative = n -> n < 0;
        Predicate<Integer> zero = n -> n == 0;
        Predicate<Integer> nonPositive = negative.or(zero);
        System.out.println("or.test(-3): " + nonPositive.test(-3));
        System.out.println("or.test(0): " + nonPositive.test(0));
        System.out.println("or.test(3): " + nonPositive.test(3));

        section("or-short-circuit");
        final int[] orCalls = {0};
        Predicate<Integer> orCounting = n -> {
            orCalls[0]++;
            return n < 0;
        };
        Predicate<Integer> alwaysTrueOr = n -> true;
        Predicate<Integer> leftTrueOr = alwaysTrueOr.or(orCounting);
        System.out.println("左侧为 true 时结果: " + leftTrueOr.test(5) + "，右侧调用次数: " + orCalls[0]);
        final int[] orCalls2 = {0};
        Predicate<Integer> orCounting2 = n -> {
            orCalls2[0]++;
            return n < 0;
        };
        Predicate<Integer> alwaysFalseOr = n -> false;
        Predicate<Integer> leftFalseOr = alwaysFalseOr.or(orCounting2);
        System.out.println("左侧为 false 时结果: " + leftFalseOr.test(5) + "，右侧调用次数: " + orCalls2[0]);

        section("or-null");
        Predicate<Integer> negativeForNull = n -> n < 0;
        try {
            negativeForNull.or(null);
        } catch (NullPointerException e) {
            System.out.println("or(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("or-exception");
        final int[] orRightCalls = {0};
        Predicate<String> orLeftBoom = s -> {
            throw new IllegalStateException("左侧出错");
        };
        Predicate<String> orRightCounting = s -> {
            orRightCalls[0]++;
            return true;
        };
        try {
            orLeftBoom.or(orRightCounting).test("x");
        } catch (IllegalStateException e) {
            System.out.println("左侧抛异常原样传递: " + e.getMessage() + "，右侧调用次数: " + orRightCalls[0]);
        }
        Predicate<String> orBoom = s -> {
            throw new IllegalStateException("右侧出错");
        };
        Predicate<String> orAlwaysFalse = s -> false;
        try {
            orAlwaysFalse.or(orBoom).test("x");
        } catch (IllegalStateException e) {
            System.out.println("右侧抛出的异常原样传递: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        section("negate-basic");
        Predicate<String> negIsEmpty = s -> s.isEmpty();
        Predicate<String> notEmpty = negIsEmpty.negate();
        System.out.println("isEmpty.test(\"\"): " + negIsEmpty.test(""));
        System.out.println("notEmpty.test(\"\"): " + notEmpty.test(""));
        System.out.println("notEmpty.test(\"abc\"): " + notEmpty.test("abc"));
        Predicate<String> doubleNegate = notEmpty.negate();
        System.out.println("取反两次等价于原判断: " + (doubleNegate.test("") == negIsEmpty.test("")));

        section("negate-compose");
        Predicate<Integer> composePositive = n -> n > 0;
        Predicate<Integer> composeEven = n -> n % 2 == 0;
        Predicate<Integer> positiveOdd = composePositive.and(composeEven.negate());
        System.out.println("positive.and(even.negate()).test(3): " + positiveOdd.test(3));
        System.out.println("positive.and(even.negate()).test(4): " + positiveOdd.test(4));
        System.out.println("positive.and(even.negate()).test(-3): " + positiveOdd.test(-3));

        section("isEqual-basic");
        Predicate<String> isAbc = Predicate.isEqual("abc");
        System.out.println("isAbc.test(\"abc\"): " + isAbc.test("abc"));
        System.out.println("isAbc.test(\"abd\"): " + isAbc.test("abd"));
        System.out.println("按 equals 比较，内容相同的新对象也为 true: " + isAbc.test(new String("abc")));
        Predicate<Integer> isTen = Predicate.isEqual(Integer.valueOf(10));
        System.out.println("isTen.test(10): " + isTen.test(10));
        System.out.println("isTen.test(11): " + isTen.test(11));

        section("isEqual-null");
        Predicate<String> isEqualNull = Predicate.isEqual(null);
        System.out.println("目标为 null 时 test(null): " + isEqualNull.test(null));
        System.out.println("目标为 null 时 test(\"x\"): " + isEqualNull.test("x"));
        Predicate<String> isAbcForNull = Predicate.isEqual("abc");
        System.out.println("目标非 null 时 test(null) 不抛异常: " + isAbcForNull.test(null));
    }
}
