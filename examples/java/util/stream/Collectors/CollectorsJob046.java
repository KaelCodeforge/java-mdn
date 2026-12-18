import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CollectorsJob046 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("toMap-basic");
        List<String> words = Arrays.asList("apple", "banana", "cherry");
        Map<String, Integer> lengths = words.stream()
                .collect(Collectors.toMap(w -> w, String::length));
        System.out.println("lengths.get(\"apple\") = " + lengths.get("apple"));
        System.out.println("lengths.get(\"banana\") = " + lengths.get("banana"));
        System.out.println("lengths.get(\"cherry\") = " + lengths.get("cherry"));
        System.out.println("lengths.size() = " + lengths.size());

        section("toMap-duplicate");
        List<String> dup = Arrays.asList("a", "b", "a");
        try {
            dup.stream().collect(Collectors.toMap(s -> s, String::length));
        } catch (IllegalStateException e) {
            System.out.println("重复键 -> " + e.getClass().getSimpleName());
            System.out.println("消息: " + e.getMessage());
        }

        section("toMap-merge");
        List<String> items = Arrays.asList("apple", "avocado", "banana");
        Map<String, String> grouped = items.stream()
                .collect(Collectors.toMap(
                        s -> String.valueOf(s.charAt(0)),
                        s -> s,
                        (first, second) -> first + ", " + second));
        System.out.println("a -> " + grouped.get("a"));
        System.out.println("b -> " + grouped.get("b"));
        System.out.println("grouped.size() = " + grouped.size());

        section("toMap-supplier");
        List<String> fruits = Arrays.asList("banana", "apple", "cherry");
        Map<String, Integer> sorted = fruits.stream()
                .collect(Collectors.toMap(
                        s -> s,
                        String::length,
                        (first, second) -> first,
                        TreeMap::new));
        System.out.println("TreeMap 输出: " + sorted);
        System.out.println("Map 实现类: " + sorted.getClass().getSimpleName());
        Map<String, Integer> merged = Stream.of("a", "aa", "aaa").collect(
                Collectors.toMap(
                        s -> String.valueOf(s.charAt(0)),
                        String::length,
                        (first, second) -> first + second,
                        TreeMap::new));
        System.out.println("合并重复键: " + merged);

        section("toSet-basic");
        List<String> list = Arrays.asList("b", "a", "b", "c", "a");
        Set<String> set = list.stream().collect(Collectors.toSet());
        System.out.println("元素个数 = " + set.size());
        System.out.println("按字典序输出 = " + new TreeSet<>(set));
        System.out.println("包含 a = " + set.contains("a"));
        System.out.println("包含 z = " + set.contains("z"));

        section("toSet-unordered");
        System.out.println("toSet 带 UNORDERED 特征: "
                + Collectors.toSet().characteristics().contains(Collector.Characteristics.UNORDERED));
        System.out.println("toSet 带 CONCURRENT 特征: "
                + Collectors.toSet().characteristics().contains(Collector.Characteristics.CONCURRENT));
        System.out.println("toSet 带 IDENTITY_FINISH 特征: "
                + Collectors.toSet().characteristics().contains(Collector.Characteristics.IDENTITY_FINISH));
    }
}
