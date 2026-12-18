import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

/** Consumer：accept 消费一个参数、andThen 顺序串联 */
public class ConsumerJob096 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-basics");
        List<String> names = Arrays.asList("alice", "bob", "carol");
        List<String> upper = new ArrayList<String>();
        Consumer<String> toUpper = name -> upper.add(name.toUpperCase());
        names.forEach(toUpper);
        System.out.println("forEach 结果: " + upper);
        System.out.println("toUpper 是 Consumer 实例: " + (toUpper instanceof Consumer));

        section("accept-basic");
        List<String> seen = new ArrayList<String>();
        Consumer<String> collect = value -> seen.add("[" + value + "]");
        collect.accept("a");
        collect.accept("b");
        System.out.println("accept 两次后: " + seen);
        Consumer<String> append = seen::add;
        append.accept("直接引用方法");
        System.out.println("方法引用: " + seen.get(2));

        section("accept-exception");
        List<Integer> numbers = new ArrayList<Integer>();
        Consumer<String> parse = text -> numbers.add(Integer.parseInt(text));
        parse.accept("42");
        System.out.println("解析成功: " + numbers);
        try {
            parse.accept("abc");
        } catch (NumberFormatException e) {
            System.out.println("实现内部抛出的异常原样传出: " + e.getClass().getSimpleName()
                    + "，消息: " + e.getMessage());
        }
        Consumer<String> length = text -> numbers.add(text.length());
        try {
            length.accept(null);
        } catch (NullPointerException e) {
            System.out.println("实现内部解引用 null 抛出: " + e.getClass().getSimpleName());
        }

        section("andThen-basic");
        StringBuilder order = new StringBuilder();
        Consumer<String> first = value -> order.append("first(").append(value).append(") ");
        Consumer<String> second = value -> order.append("second(").append(value).append(") ");
        Consumer<String> third = value -> order.append("third(").append(value).append(") ");
        Consumer<String> chain = first.andThen(second).andThen(third);
        chain.accept("v");
        System.out.println("andThen 执行顺序: " + order.toString().trim());
        first.accept("w");
        System.out.println("原 Consumer 仍是单独一个: " + order.toString().trim());

        section("andThen-null");
        Consumer<String> simple = value -> { };
        try {
            simple.andThen(null);
        } catch (NullPointerException e) {
            System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("andThen-exception");
        Consumer<String> boom = value -> {
            throw new IllegalStateException("第一步出错");
        };
        List<String> afterCalls = new ArrayList<String>();
        Consumer<String> countingAfter = value -> afterCalls.add(value);
        Consumer<String> boomThenAfter = boom.andThen(countingAfter);
        try {
            boomThenAfter.accept("x");
        } catch (IllegalStateException e) {
            System.out.println("第一步抛异常: " + e.getMessage() + "，after 调用次数: " + afterCalls.size());
        }
        Consumer<String> noop = value -> { };
        Consumer<String> afterBoom = noop.andThen(value -> {
            throw new IllegalArgumentException("第二步出错");
        });
        try {
            afterBoom.accept("y");
        } catch (IllegalArgumentException e) {
            System.out.println("传入的 Consumer 抛出的异常原样传出: " + e.getMessage());
        }
    }
}
