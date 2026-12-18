import java.util.function.DoubleUnaryOperator;

/** DoubleUnaryOperator：double 到 double 的一元运算，以及 compose / andThen 的先后顺序与 identity */
public class DoubleUnaryOperatorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        DoubleUnaryOperator square = value -> value * value;
        DoubleUnaryOperator doubleIt = value -> value * 2.0;
        System.out.println("square.applyAsDouble(2.5): " + square.applyAsDouble(2.5));
        System.out.println("doubleIt.andThen(square).applyAsDouble(3.0): "
                + doubleIt.andThen(square).applyAsDouble(3.0));

        section("apply-as-double-basic");
        DoubleUnaryOperator squareBasic = value -> value * value;
        System.out.println("applyAsDouble(4.0): " + squareBasic.applyAsDouble(4.0));
        DoubleUnaryOperator half = value -> value / 2.0;
        System.out.println("applyAsDouble(5.0): " + half.applyAsDouble(5.0));
        DoubleUnaryOperator abs = value -> value < 0.0 ? -value : value;
        System.out.println("applyAsDouble(-7.5): " + abs.applyAsDouble(-7.5));
        System.out.println("applyAsDouble(Double.NaN): " + abs.applyAsDouble(Double.NaN));

        section("and-then-basic");
        DoubleUnaryOperator doubleFirst = value -> value * 2.0;
        DoubleUnaryOperator addOneAfter = value -> value + 1.0;
        DoubleUnaryOperator doubleThenAdd = doubleFirst.andThen(addOneAfter);
        System.out.println("(3.0 * 2.0) + 1.0 = " + doubleThenAdd.applyAsDouble(3.0));
        DoubleUnaryOperator addThenDouble = addOneAfter.andThen(doubleFirst);
        System.out.println("(3.0 + 1.0) * 2.0 = " + addThenDouble.applyAsDouble(3.0));

        section("and-then-order");
        StringBuilder log = new StringBuilder();
        DoubleUnaryOperator firstStep = value -> {
            log.append("this(").append(value).append(") ");
            return value * 10.0;
        };
        DoubleUnaryOperator secondStep = value -> {
            log.append("after(").append(value).append(") ");
            return value + 1.0;
        };
        DoubleUnaryOperator composed = firstStep.andThen(secondStep);
        System.out.println("结果: " + composed.applyAsDouble(2.0) + "，执行顺序: " + log.toString().trim());

        section("and-then-null");
        DoubleUnaryOperator doubleNonNull = value -> value * 2.0;
        try {
            doubleNonNull.andThen(null);
        } catch (NullPointerException e) {
            System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("and-then-exception");
        DoubleUnaryOperator boom = value -> {
            throw new IllegalStateException("boom at " + value);
        };
        final int[] afterCalls = {0};
        DoubleUnaryOperator countingAfter = value -> {
            afterCalls[0]++;
            return value + 1.0;
        };
        DoubleUnaryOperator boomThenSafe = boom.andThen(countingAfter);
        try {
            boomThenSafe.applyAsDouble(5.0);
        } catch (IllegalStateException e) {
            System.out.println("异常原样传给调用方: " + e.getMessage() + "，after 调用次数: " + afterCalls[0]);
        }

        section("compose-basic");
        DoubleUnaryOperator doubleSecond = value -> value * 2.0;
        DoubleUnaryOperator addOneFirst = value -> value + 1.0;
        DoubleUnaryOperator composeAddThenDouble = doubleSecond.compose(addOneFirst);
        System.out.println("(3.0 + 1.0) * 2.0 = " + composeAddThenDouble.applyAsDouble(3.0));
        DoubleUnaryOperator composeDoubleThenAdd = addOneFirst.compose(doubleSecond);
        System.out.println("(3.0 * 2.0) + 1.0 = " + composeDoubleThenAdd.applyAsDouble(3.0));

        section("compose-order");
        StringBuilder composeLog = new StringBuilder();
        DoubleUnaryOperator beforeStep = value -> {
            composeLog.append("before(").append(value).append(") ");
            return value * 10.0;
        };
        DoubleUnaryOperator thisStep = value -> {
            composeLog.append("this(").append(value).append(") ");
            return value + 1.0;
        };
        DoubleUnaryOperator composedCompose = thisStep.compose(beforeStep);
        System.out.println("结果: " + composedCompose.applyAsDouble(2.0) + "，执行顺序: "
                + composeLog.toString().trim());

        section("compose-null");
        DoubleUnaryOperator doubleCompose = value -> value * 2.0;
        try {
            doubleCompose.compose(null);
        } catch (NullPointerException e) {
            System.out.println("compose(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("identity-basic");
        DoubleUnaryOperator id = DoubleUnaryOperator.identity();
        System.out.println("identity().applyAsDouble(7.5): " + id.applyAsDouble(7.5));
        System.out.println("identity().applyAsDouble(-42.25): " + id.applyAsDouble(-42.25));
        System.out.println("identity().applyAsDouble(0.0): " + id.applyAsDouble(0.0));
        System.out.println("identity().applyAsDouble(Double.NaN): " + id.applyAsDouble(Double.NaN));
    }
}
