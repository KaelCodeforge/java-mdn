import java.util.function.IntUnaryOperator;

/** IntUnaryOperator：int 到 int 的一元运算，以及 compose / andThen 的先后顺序与 identity */
public class IntUnaryOperatorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        IntUnaryOperator square = x -> x * x;
        IntUnaryOperator doubleIt = x -> x * 2;
        System.out.println("square.applyAsInt(5): " + square.applyAsInt(5));
        System.out.println("doubleIt.andThen(square).applyAsInt(3): " + doubleIt.andThen(square).applyAsInt(3));

        section("apply-as-int-basic");
        IntUnaryOperator squareBasic = x -> x * x;
        System.out.println("applyAsInt(4): " + squareBasic.applyAsInt(4));
        IntUnaryOperator increment = x -> x + 1;
        System.out.println("applyAsInt(-1): " + increment.applyAsInt(-1));
        IntUnaryOperator abs = x -> x < 0 ? -x : x;
        System.out.println("applyAsInt(-7): " + abs.applyAsInt(-7));

        section("and-then-basic");
        IntUnaryOperator doubleFirst = x -> x * 2;
        IntUnaryOperator addOneAfter = x -> x + 1;
        IntUnaryOperator doubleThenAdd = doubleFirst.andThen(addOneAfter);
        System.out.println("(3 * 2) + 1 = " + doubleThenAdd.applyAsInt(3));
        IntUnaryOperator addThenDouble = addOneAfter.andThen(doubleFirst);
        System.out.println("(3 + 1) * 2 = " + addThenDouble.applyAsInt(3));

        section("and-then-null");
        IntUnaryOperator doubleNonNull = x -> x * 2;
        try {
            doubleNonNull.andThen(null);
        } catch (NullPointerException e) {
            System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("and-then-exception");
        IntUnaryOperator boom = x -> {
            throw new IllegalStateException("boom at " + x);
        };
        IntUnaryOperator safe = x -> x + 1;
        IntUnaryOperator boomThenSafe = boom.andThen(safe);
        try {
            boomThenSafe.applyAsInt(5);
        } catch (IllegalStateException e) {
            System.out.println("异常原样传给调用方: " + e.getMessage());
        }

        section("compose-basic");
        IntUnaryOperator doubleSecond = x -> x * 2;
        IntUnaryOperator addOneFirst = x -> x + 1;
        IntUnaryOperator composeAddThenDouble = doubleSecond.compose(addOneFirst);
        System.out.println("(3 + 1) * 2 = " + composeAddThenDouble.applyAsInt(3));
        IntUnaryOperator composeDoubleThenAdd = addOneFirst.compose(doubleSecond);
        System.out.println("(3 * 2) + 1 = " + composeDoubleThenAdd.applyAsInt(3));

        section("compose-order");
        StringBuilder log = new StringBuilder();
        IntUnaryOperator firstStep = x -> {
            log.append("before(").append(x).append(") ");
            return x * 10;
        };
        IntUnaryOperator secondStep = x -> {
            log.append("this(").append(x).append(") ");
            return x + 1;
        };
        IntUnaryOperator composed = secondStep.compose(firstStep);
        System.out.println("结果: " + composed.applyAsInt(2) + "，执行顺序: " + log.toString().trim());

        section("compose-null");
        IntUnaryOperator doubleCompose = x -> x * 2;
        try {
            doubleCompose.compose(null);
        } catch (NullPointerException e) {
            System.out.println("compose(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("identity-basic");
        IntUnaryOperator id = IntUnaryOperator.identity();
        System.out.println("identity().applyAsInt(7): " + id.applyAsInt(7));
        System.out.println("identity().applyAsInt(-42): " + id.applyAsInt(-42));
        System.out.println("identity().applyAsInt(0): " + id.applyAsInt(0));
    }
}
