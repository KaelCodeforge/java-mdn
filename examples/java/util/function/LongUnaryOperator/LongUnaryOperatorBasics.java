import java.util.function.LongUnaryOperator;

/** LongUnaryOperator：long 到 long 的一元运算，以及 compose / andThen 的先后顺序与 identity */
public class LongUnaryOperatorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        LongUnaryOperator doubleIt = x -> x * 2;
        System.out.println("doubleIt.applyAsLong(3000000000L): " + doubleIt.applyAsLong(3000000000L));

        section("apply-as-long-basic");
        LongUnaryOperator square = x -> x * x;
        System.out.println("applyAsLong(3000000000L): " + square.applyAsLong(3000000000L));
        LongUnaryOperator increment = x -> x + 1;
        System.out.println("applyAsLong(3000000000L): " + increment.applyAsLong(3000000000L));
        LongUnaryOperator abs = x -> x < 0 ? -x : x;
        System.out.println("applyAsLong(-5000000000L): " + abs.applyAsLong(-5000000000L));

        section("and-then-basic");
        LongUnaryOperator doubleFirst = x -> x * 2;
        LongUnaryOperator addOneAfter = x -> x + 1;
        LongUnaryOperator doubleThenAdd = doubleFirst.andThen(addOneAfter);
        System.out.println("(3L * 2) + 1 = " + doubleThenAdd.applyAsLong(3L));
        LongUnaryOperator addThenDouble = addOneAfter.andThen(doubleFirst);
        System.out.println("(3L + 1) * 2 = " + addThenDouble.applyAsLong(3L));

        section("and-then-null");
        LongUnaryOperator doubleNonNull = x -> x * 2;
        try {
            doubleNonNull.andThen(null);
        } catch (NullPointerException e) {
            System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("and-then-exception");
        LongUnaryOperator boom = x -> {
            throw new IllegalStateException("boom at " + x);
        };
        LongUnaryOperator safe = x -> x + 1;
        LongUnaryOperator boomThenSafe = boom.andThen(safe);
        try {
            boomThenSafe.applyAsLong(5L);
        } catch (IllegalStateException e) {
            System.out.println("异常原样传给调用方: " + e.getMessage());
        }

        section("compose-basic");
        LongUnaryOperator doubleSecond = x -> x * 2;
        LongUnaryOperator addOneFirst = x -> x + 1;
        LongUnaryOperator composeAddThenDouble = doubleSecond.compose(addOneFirst);
        System.out.println("(3L + 1) * 2 = " + composeAddThenDouble.applyAsLong(3L));
        LongUnaryOperator composeDoubleThenAdd = addOneFirst.compose(doubleSecond);
        System.out.println("(3L * 2) + 1 = " + composeDoubleThenAdd.applyAsLong(3L));

        section("compose-order");
        StringBuilder log = new StringBuilder();
        LongUnaryOperator firstStep = x -> {
            log.append("before(").append(x).append(") ");
            return x * 10;
        };
        LongUnaryOperator secondStep = x -> {
            log.append("this(").append(x).append(") ");
            return x + 1;
        };
        LongUnaryOperator composed = secondStep.compose(firstStep);
        System.out.println("结果: " + composed.applyAsLong(2L) + "，执行顺序: " + log.toString().trim());

        section("compose-null");
        LongUnaryOperator doubleCompose = x -> x * 2;
        try {
            doubleCompose.compose(null);
        } catch (NullPointerException e) {
            System.out.println("compose(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("identity-basic");
        LongUnaryOperator id = LongUnaryOperator.identity();
        System.out.println("identity().applyAsLong(3000000000L): " + id.applyAsLong(3000000000L));
        System.out.println("identity().applyAsLong(-42L): " + id.applyAsLong(-42L));
        System.out.println("identity().applyAsLong(0L): " + id.applyAsLong(0L));
    }
}
