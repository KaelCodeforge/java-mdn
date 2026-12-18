import java.util.function.BiFunction;
import java.util.function.Function;

/** BiFunction：apply 用两个参数算结果、andThen 接续转换 */
public class BiFunctionJob096 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-basics");
        BiFunction<Integer, Integer, Integer> add = (left, right) -> left + right;
        Function<Integer, String> label = sum -> "合计 " + sum;
        BiFunction<Integer, Integer, String> addThenLabel = add.andThen(label);
        System.out.println("add.apply(2, 3): " + add.apply(2, 3));
        System.out.println("addThenLabel.apply(2, 3): " + addThenLabel.apply(2, 3));
        System.out.println("add 是 BiFunction 实例: " + (add instanceof BiFunction));

        section("apply-basic");
        BiFunction<String, String, String> join = (left, right) -> left + "-" + right;
        System.out.println("join.apply(\"A\", \"B\"): " + join.apply("A", "B"));
        BiFunction<Integer, Integer, Integer> max = (left, right) -> Math.max(left, right);
        System.out.println("max.apply(3, 9): " + max.apply(3, 9));
        BiFunction<String, Integer, String> repeat = (text, times) -> {
            StringBuilder builder = new StringBuilder();
            for (int i = 0; i < times; i++) {
                builder.append(text);
            }
            return builder.toString();
        };
        System.out.println("repeat.apply(\"ab\", 3): " + repeat.apply("ab", 3));
        System.out.println("repeat.apply(\"ab\", 0): [" + repeat.apply("ab", 0) + "]");

        section("apply-exception");
        BiFunction<String, Integer, Integer> parse = (text, radix) -> Integer.parseInt(text, radix);
        System.out.println("parse.apply(\"ff\", 16): " + parse.apply("ff", 16));
        try {
            parse.apply("xyz", 10);
        } catch (NumberFormatException e) {
            System.out.println("实现内部抛出的异常原样传出: " + e.getClass().getSimpleName()
                    + "，消息: " + e.getMessage());
        }

        section("andThen-basic");
        BiFunction<Integer, Integer, Integer> multiply = (left, right) -> left * right;
        Function<Integer, String> bracket = value -> "[" + value + "]";
        BiFunction<Integer, Integer, String> multiplyThenBracket = multiply.andThen(bracket);
        System.out.println("multiplyThenBracket.apply(3, 4): " + multiplyThenBracket.apply(3, 4));
        BiFunction<Integer, Integer, Integer> addOne = multiply.andThen(value -> value + 1);
        System.out.println("multiply.andThen(+1).apply(3, 4): " + addOne.apply(3, 4));

        section("andThen-order");
        StringBuilder log = new StringBuilder();
        BiFunction<Integer, Integer, Integer> first = (left, right) -> {
            log.append("this(").append(left).append(",").append(right).append(") ");
            return left + right;
        };
        Function<Integer, String> second = value -> {
            log.append("after(").append(value).append(")");
            return "<" + value + ">";
        };
        BiFunction<Integer, Integer, String> composed = first.andThen(second);
        System.out.println("结果: " + composed.apply(2, 3) + "，执行顺序: " + log.toString().trim());

        section("andThen-null");
        BiFunction<String, String, String> concat = (left, right) -> left + right;
        try {
            concat.andThen(null);
        } catch (NullPointerException e) {
            System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("andThen-exception");
        BiFunction<String, String, String> boom = (left, right) -> {
            throw new IllegalStateException("this 出错");
        };
        final int[] afterCalls = {0};
        Function<String, String> countingAfter = value -> {
            afterCalls[0]++;
            return value;
        };
        BiFunction<String, String, String> boomThenAfter = boom.andThen(countingAfter);
        try {
            boomThenAfter.apply("x", "y");
        } catch (IllegalStateException e) {
            System.out.println("this 抛异常: " + e.getMessage() + "，after 调用次数: " + afterCalls[0]);
        }
        BiFunction<String, String, String> ok = (left, right) -> left + right;
        BiFunction<String, String, String> afterBoom = ok.andThen(value -> {
            throw new IllegalArgumentException("after 出错");
        });
        try {
            afterBoom.apply("x", "y");
        } catch (IllegalArgumentException e) {
            System.out.println("after 抛出的异常原样传出: " + e.getMessage());
        }
    }
}
