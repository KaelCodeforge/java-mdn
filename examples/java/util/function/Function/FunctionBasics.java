import java.util.function.Function;

/** Function：一个输入一个输出的函数，以及 apply / compose / andThen / identity 的用法 */
public class FunctionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        Function<String, Integer> length = text -> text.length();
        Function<Integer, String> toText = number -> "#" + number;
        System.out.println("length.apply(\"hello\"): " + length.apply("hello"));
        System.out.println("length.andThen(toText).apply(\"hello\"): "
                + length.andThen(toText).apply("hello"));

        section("apply-basic");
        Function<String, Integer> lengthBasic = text -> text.length();
        System.out.println("lengthBasic.apply(\"hello\"): " + lengthBasic.apply("hello"));
        System.out.println("lengthBasic.apply(\"\"): " + lengthBasic.apply(""));
        Function<Integer, String> label = number -> "值是 " + number;
        System.out.println("label.apply(42): " + label.apply(42));
        Function<String, String> upper = String::toUpperCase;
        System.out.println("upper.apply(\"java\"): " + upper.apply("java"));

        section("apply-exception");
        Function<String, Integer> parse = text -> Integer.parseInt(text);
        System.out.println("parse.apply(\"123\"): " + parse.apply("123"));
        try {
            parse.apply("abc");
        } catch (NumberFormatException e) {
            System.out.println("parse.apply(\"abc\") 抛出: " + e.getClass().getSimpleName()
                    + "，消息: " + e.getMessage());
        }

        section("and-then-basic");
        Function<Integer, Integer> doubleFirst = number -> number * 2;
        Function<Integer, String> toTextAfter = number -> "[" + number + "]";
        Function<Integer, String> doubleThenText = doubleFirst.andThen(toTextAfter);
        System.out.println("doubleThenText.apply(4): " + doubleThenText.apply(4));
        Function<Integer, Integer> addOneAfter = number -> number + 1;
        Function<Integer, Integer> doubleThenAdd = doubleFirst.andThen(addOneAfter);
        System.out.println("(3 * 2) + 1 = " + doubleThenAdd.apply(3));
        Function<Integer, Integer> addThenDouble = addOneAfter.andThen(doubleFirst);
        System.out.println("(3 + 1) * 2 = " + addThenDouble.apply(3));

        section("and-then-order");
        StringBuilder log = new StringBuilder();
        Function<Integer, Integer> firstStep = number -> {
            log.append("this(").append(number).append(") ");
            return number * 10;
        };
        Function<Integer, Integer> secondStep = number -> {
            log.append("after(").append(number).append(") ");
            return number + 1;
        };
        Function<Integer, Integer> composedAfter = firstStep.andThen(secondStep);
        System.out.println("结果: " + composedAfter.apply(2) + "，执行顺序: " + log.toString().trim());

        section("and-then-null");
        Function<String, Integer> lengthNonNull = text -> text.length();
        try {
            lengthNonNull.andThen(null);
        } catch (NullPointerException e) {
            System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("and-then-exception");
        Function<String, String> boom = text -> {
            throw new IllegalStateException("boom at " + text);
        };
        final int[] afterCalls = {0};
        Function<String, String> countingAfter = text -> {
            afterCalls[0]++;
            return text + "!";
        };
        Function<String, String> boomThenSafe = boom.andThen(countingAfter);
        try {
            boomThenSafe.apply("x");
        } catch (IllegalStateException e) {
            System.out.println("异常原样传给调用方: " + e.getMessage() + "，after 调用次数: " + afterCalls[0]);
        }

        section("compose-basic");
        Function<Integer, Integer> squareSecond = number -> number * number;
        Function<Integer, Integer> addOneFirst = number -> number + 1;
        Function<Integer, Integer> addThenSquare = squareSecond.compose(addOneFirst);
        System.out.println("(3 + 1) * (3 + 1) = " + addThenSquare.apply(3));
        Function<Integer, Integer> squareThenAdd = addOneFirst.compose(squareSecond);
        System.out.println("(3 * 3) + 1 = " + squareThenAdd.apply(3));

        section("compose-order");
        StringBuilder composeLog = new StringBuilder();
        Function<Integer, Integer> beforeStep = number -> {
            composeLog.append("before(").append(number).append(") ");
            return number * 10;
        };
        Function<Integer, Integer> thisStep = number -> {
            composeLog.append("this(").append(number).append(") ");
            return number + 1;
        };
        Function<Integer, Integer> composedBefore = thisStep.compose(beforeStep);
        System.out.println("结果: " + composedBefore.apply(2) + "，执行顺序: "
                + composeLog.toString().trim());

        section("compose-null");
        Function<Integer, Integer> squareCompose = number -> number * number;
        try {
            squareCompose.compose(null);
        } catch (NullPointerException e) {
            System.out.println("compose(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("identity-basic");
        Function<String, String> id = Function.identity();
        System.out.println("identity().apply(\"abc\"): " + id.apply("abc"));
        String original = new String("同一个对象");
        System.out.println("identity() 原样返回同一引用: " + (id.apply(original) == original));
        Function<Integer, Integer> intId = Function.identity();
        System.out.println("intId.apply(42): " + intId.apply(42));
    }
}
