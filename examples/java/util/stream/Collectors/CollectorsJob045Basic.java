import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// Collectors 的 toList / toCollection / joining / counting / mapping / collectingAndThen 示例
public class CollectorsJob045Basic {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("toList-basic");
        List<String> list = Stream.of("a", "b", "c").collect(Collectors.toList());
        System.out.println("toList 结果 = " + list);
        List<String> empty = Stream.<String>empty().collect(Collectors.toList());
        System.out.println("空流 toList = " + empty + "，isEmpty = " + empty.isEmpty());

        section("toList-order-and-duplicates");
        List<String> dup = Stream.of("b", "a", "b").collect(Collectors.toList());
        System.out.println("保留遇到顺序与重复 = " + dup);
        List<Integer> lengths = Stream.of("apple", "kiwi").map(String::length).collect(Collectors.toList());
        System.out.println("配合 map 使用 = " + lengths);

        section("toCollection-treeset");
        Set<String> sorted = Stream.of("banana", "apple", "cherry", "apple")
                .collect(Collectors.toCollection(TreeSet::new));
        System.out.println("TreeSet 排序去重 = " + sorted);
        System.out.println("结果类型是 TreeSet = " + (sorted instanceof TreeSet));

        section("toCollection-arraydeque");
        Deque<String> deque = Stream.of("b", "a", "b")
                .collect(Collectors.toCollection(ArrayDeque::new));
        System.out.println("ArrayDeque 保留顺序与重复 = " + deque);
        System.out.println("结果类型是 ArrayDeque = " + (deque instanceof ArrayDeque));

        section("joining-basic");
        System.out.println("joining() 空流 = [" + Stream.<String>empty().collect(Collectors.joining()) + "]");
        System.out.println("joining() 拼接 = " + Stream.of("a", "b", "c").collect(Collectors.joining()));
        System.out.println("joining(\", \") = " + Stream.of("a", "b", "c").collect(Collectors.joining(", ")));
        System.out.println("joining 单个元素 = " + Stream.of("only").collect(Collectors.joining(", ")));
        System.out.println("joining 空流 = [" + Stream.<String>empty().collect(Collectors.joining(", ")) + "]");

        section("joining-prefix-suffix");
        String withBrackets = Stream.of("1", "2", "3")
                .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("joining(\", \", \"[\", \"]\") = " + withBrackets);
        System.out.println("空流带前后缀 = "
                + Stream.<String>empty().collect(Collectors.joining(", ", "[", "]")));

        section("joining-charsequence");
        String sbJoined = Stream.<CharSequence>of(new StringBuilder("x"), new StringBuilder("y"), new StringBuffer("z"))
                .collect(Collectors.joining("-"));
        System.out.println("拼接 StringBuilder/StringBuffer = " + sbJoined);

        section("counting-basic");
        Long count = Stream.of("a", "b", "a").collect(Collectors.counting());
        System.out.println("counting 结果 = " + count + "，类型 = " + count.getClass().getSimpleName());
        System.out.println("空流 counting = " + Stream.<String>empty().collect(Collectors.counting()));

        section("counting-downstream");
        Map<Integer, Long> byLength = Stream.of("a", "bb", "cc", "ddd")
                .collect(Collectors.groupingBy(String::length, TreeMap::new, Collectors.counting()));
        System.out.println("按长度分组计数 = " + byLength);

        section("mapping-basic");
        List<String> upper = Stream.of("a", "bb")
                .collect(Collectors.mapping(String::toUpperCase, Collectors.toList()));
        System.out.println("mapping 转大写再 toList = " + upper);
        System.out.println("mapping 空流 = "
                + Stream.<String>empty().collect(Collectors.mapping(String::toUpperCase, Collectors.toList())));

        section("mapping-downstream");
        Map<Character, List<Integer>> lengthsByFirstLetter = Stream.of("apple", "avocado", "banana")
                .collect(Collectors.groupingBy(s -> s.charAt(0), TreeMap::new,
                        Collectors.mapping(String::length, Collectors.toList())));
        System.out.println("按首字母分组再映射长度 = " + lengthsByFirstLetter);

        section("collectingAndThen-unmodifiable");
        List<String> unmodifiable = Stream.of("a", "b")
                .collect(Collectors.collectingAndThen(Collectors.toList(), Collections::unmodifiableList));
        System.out.println("收尾包成不可变列表 = " + unmodifiable);
        try {
            unmodifiable.add("c");
        } catch (UnsupportedOperationException e) {
            System.out.println("修改不可变列表抛 " + e.getClass().getSimpleName());
        }

        section("collectingAndThen-finisher");
        Integer size = Stream.of("a", "b", "c")
                .collect(Collectors.collectingAndThen(Collectors.counting(), Long::intValue));
        System.out.println("counting 后再转 Integer = " + size + "，类型 = " + size.getClass().getSimpleName());
        Integer emptySize = Stream.<String>empty()
                .collect(Collectors.collectingAndThen(Collectors.toList(), List::size));
        System.out.println("空流仍执行收尾函数 = " + emptySize);

        section("collectingAndThen-null-finisher");
        try {
            Stream.of("a").collect(Collectors.collectingAndThen(Collectors.toList(), null));
        } catch (NullPointerException e) {
            System.out.println("finisher 为 null 抛 " + e.getClass().getSimpleName());
        }
    }
}
