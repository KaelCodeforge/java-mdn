import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

/** BiConsumer：accept 消费两个参数、andThen 顺序串联 */
public class BiConsumerJob096 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-basics");
        Map<String, Integer> scores = new LinkedHashMap<String, Integer>();
        scores.put("alice", 90);
        scores.put("bob", 85);
        List<String> printed = new ArrayList<String>();
        BiConsumer<String, Integer> printer = (name, score) -> printed.add(name + "=" + score);
        scores.forEach(printer);
        System.out.println("forEach 结果: " + printed);
        System.out.println("printer 是 BiConsumer 实例: " + (printer instanceof BiConsumer));

        section("accept-basic");
        List<String> log = new ArrayList<String>();
        BiConsumer<String, Integer> record = (key, count) -> log.add(key + ":" + count);
        record.accept("apple", 3);
        record.accept("pear", 5);
        System.out.println("accept 两次后: " + log);
        record.accept(null, 0);
        System.out.println("第一个参数传 null 也可以: " + log.get(2));

        section("accept-side-effect");
        Map<String, Integer> counts = new LinkedHashMap<String, Integer>();
        BiConsumer<Map<String, Integer>, String> countWord = (map, word) -> map.merge(word, 1, Integer::sum);
        for (String word : new String[] {"a", "b", "a", "c", "a"}) {
            countWord.accept(counts, word);
        }
        System.out.println("统计结果: " + counts);

        section("accept-exception");
        List<Integer> parsed = new ArrayList<Integer>();
        BiConsumer<String, String> parseInt = (label, text) -> parsed.add(Integer.parseInt(text));
        parseInt.accept("ok", "42");
        System.out.println("解析成功: " + parsed);
        try {
            parseInt.accept("bad", "abc");
        } catch (NumberFormatException e) {
            System.out.println("实现内部抛出的异常原样传出: " + e.getClass().getSimpleName()
                    + "，消息: " + e.getMessage());
        }
        List<Integer> sizes = new ArrayList<Integer>();
        BiConsumer<String, String> length = (label, text) -> sizes.add(text.length());
        try {
            length.accept("null", null);
        } catch (NullPointerException e) {
            System.out.println("实现内部解引用 null 抛出: " + e.getClass().getSimpleName());
        }

        section("andThen-basic");
        StringBuilder order = new StringBuilder();
        BiConsumer<String, Integer> first = (key, value) ->
                order.append("first(").append(key).append(",").append(value).append(") ");
        BiConsumer<String, Integer> second = (key, value) ->
                order.append("second(").append(key).append(",").append(value).append(") ");
        BiConsumer<String, Integer> composed = first.andThen(second);
        composed.accept("a", 1);
        System.out.println("andThen 执行顺序: " + order.toString().trim());
        first.accept("b", 2);
        System.out.println("原 BiConsumer 仍是单独一个: " + order.toString().trim());

        section("andThen-null");
        BiConsumer<String, Integer> simple = (key, value) -> { };
        try {
            simple.andThen(null);
        } catch (NullPointerException e) {
            System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("andThen-exception");
        BiConsumer<String, Integer> boom = (key, value) -> {
            throw new IllegalStateException("第一步出错");
        };
        List<String> afterCalls = new ArrayList<String>();
        BiConsumer<String, Integer> countingAfter = (key, value) -> afterCalls.add(key);
        BiConsumer<String, Integer> boomThenAfter = boom.andThen(countingAfter);
        try {
            boomThenAfter.accept("x", 1);
        } catch (IllegalStateException e) {
            System.out.println("第一步抛异常: " + e.getMessage() + "，after 调用次数: " + afterCalls.size());
        }
        BiConsumer<String, Integer> noop = (key, value) -> { };
        BiConsumer<String, Integer> afterBoom = noop.andThen((key, value) -> {
            throw new IllegalArgumentException("第二步出错");
        });
        try {
            afterBoom.accept("y", 2);
        } catch (IllegalArgumentException e) {
            System.out.println("after 抛出的异常原样传出: " + e.getMessage());
        }
    }
}
