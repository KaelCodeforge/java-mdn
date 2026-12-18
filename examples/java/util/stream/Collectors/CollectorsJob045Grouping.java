import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// Collectors 的 groupingBy / groupingByConcurrent / partitioningBy / toConcurrentMap 示例
public class CollectorsJob045Grouping {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Person {
        final String name;
        final String city;
        final int salary;

        Person(String name, String city, int salary) {
            this.name = name;
            this.city = city;
            this.salary = salary;
        }
    }

    public static void main(String[] args) {

        section("groupingBy-basic");
        Map<Integer, List<String>> byLength = Stream.of("a", "bb", "cc", "ddd")
                .collect(Collectors.groupingBy(String::length));
        System.out.println("长度 1 的组 = " + byLength.get(1));
        System.out.println("长度 2 的组 = " + byLength.get(2));
        System.out.println("不存在的键 = " + byLength.get(9));
        System.out.println("排序后的键 = " + new TreeSet<>(byLength.keySet()));

        section("groupingBy-downstream");
        List<Person> peopleCount = Arrays.asList(
                new Person("张三", "北京", 12000),
                new Person("李四", "上海", 15000),
                new Person("王五", "北京", 10000),
                new Person("赵六", "上海", 18000),
                new Person("钱七", "北京", 9000));
        Map<String, Long> countByCity = peopleCount.stream()
                .collect(Collectors.groupingBy(p -> p.city, Collectors.counting()));
        System.out.println("北京人数 = " + countByCity.get("北京") + "，上海人数 = " + countByCity.get("上海"));

        Map<String, Integer> salaryByCity = peopleCount.stream()
                .collect(Collectors.groupingBy(p -> p.city, Collectors.summingInt(p -> p.salary)));
        System.out.println("北京工资总和 = " + salaryByCity.get("北京"));

        Map<String, Set<String>> namesByCity = peopleCount.stream()
                .collect(Collectors.groupingBy(p -> p.city, Collectors.mapping(p -> p.name, Collectors.toSet())));
        System.out.println("上海人名集合 = " + new TreeSet<>(namesByCity.get("上海")));

        section("groupingBy-mapFactory");
        List<Person> peopleFactory = Arrays.asList(
                new Person("张三", "北京", 12000),
                new Person("李四", "上海", 15000),
                new Person("王五", "北京", 10000),
                new Person("赵六", "上海", 18000),
                new Person("钱七", "北京", 9000));
        Map<String, Long> sortedByCity = peopleFactory.stream()
                .collect(Collectors.groupingBy(p -> p.city, TreeMap::new, Collectors.counting()));
        System.out.println("TreeMap 按城市排序 = " + sortedByCity);

        Map<Integer, List<String>> sortedByLength = Stream.of("ddd", "a", "bb", "cc")
                .collect(Collectors.groupingBy(String::length, TreeMap::new, Collectors.toList()));
        System.out.println("按长度排序分组 = " + sortedByLength);

        section("groupingBy-null-key");
        try {
            Stream.of("a").collect(Collectors.groupingBy(s -> (String) null));
        } catch (NullPointerException e) {
            System.out.println("分类函数返回 null 抛 " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("groupingByConcurrent-basic");
        ConcurrentMap<Integer, List<String>> byLen = Stream.of("a", "bb", "cc", "ddd")
                .collect(Collectors.groupingByConcurrent(String::length));
        System.out.println("结果是 ConcurrentMap = " + (byLen instanceof ConcurrentMap));
        System.out.println("排序后的键 = " + new TreeSet<>(byLen.keySet()));
        System.out.println("长度 2 的组 = " + byLen.get(2));

        section("groupingByConcurrent-downstream");
        List<Person> peopleConcurrent = Arrays.asList(
                new Person("张三", "北京", 12000),
                new Person("李四", "上海", 15000),
                new Person("王五", "北京", 10000),
                new Person("赵六", "上海", 18000),
                new Person("钱七", "北京", 9000));
        ConcurrentMap<Integer, Long> counts = Stream.of("a", "bb", "cc", "ddd")
                .collect(Collectors.groupingByConcurrent(String::length, Collectors.counting()));
        System.out.println("长度 2 的个数 = " + counts.get(2));

        ConcurrentMap<String, Set<Integer>> salaries = peopleConcurrent.stream()
                .collect(Collectors.groupingByConcurrent(p -> p.city,
                        Collectors.mapping(p -> p.salary, Collectors.toSet())));
        System.out.println("北京工资集合 = " + new TreeSet<>(salaries.get("北京")));

        section("groupingByConcurrent-mapFactory");
        ConcurrentMap<Integer, Long> sorted = Stream.of("ddd", "a", "bb", "cc")
                .collect(Collectors.groupingByConcurrent(String::length,
                        ConcurrentSkipListMap::new, Collectors.counting()));
        System.out.println("ConcurrentSkipListMap 按长度排序 = " + sorted);

        section("groupingByConcurrent-null-key");
        try {
            Stream.of("a").collect(Collectors.groupingByConcurrent(s -> (String) null));
        } catch (NullPointerException e) {
            System.out.println("分类函数返回 null 抛 " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("partitioningBy-basic");
        Map<Boolean, List<Integer>> evenOdd = Stream.of(1, 2, 3, 4, 5)
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println("偶数 = " + evenOdd.get(true));
        System.out.println("奇数 = " + evenOdd.get(false));
        System.out.println("键的个数 = " + evenOdd.size());

        section("partitioningBy-empty");
        Map<Boolean, List<Integer>> emptyPart = Stream.<Integer>empty()
                .collect(Collectors.partitioningBy(n -> n > 0));
        System.out.println("空流 true 分区 = " + emptyPart.get(true) + "，false 分区 = " + emptyPart.get(false));
        System.out.println("true/false 两个键都在 = " + (emptyPart.containsKey(true) && emptyPart.containsKey(false)));

        section("partitioningBy-downstream");
        Map<Boolean, Long> countPart = Stream.of(1, 2, 3, 4, 5)
                .collect(Collectors.partitioningBy(n -> n % 2 == 0, Collectors.counting()));
        System.out.println("偶数个数 = " + countPart.get(true) + "，奇数个数 = " + countPart.get(false));

        Map<Boolean, Integer> sumPart = Stream.of(1, 2, 3, 4, 5)
                .collect(Collectors.partitioningBy(n -> n > 3, Collectors.summingInt(n -> n)));
        System.out.println("大于 3 的和 = " + sumPart.get(true) + "，其余的和 = " + sumPart.get(false));

        section("toConcurrentMap-basic");
        ConcurrentMap<String, Integer> lengths = Stream.of("a", "bb", "ccc")
                .collect(Collectors.toConcurrentMap(s -> s, String::length));
        System.out.println("结果是 ConcurrentMap = " + (lengths instanceof ConcurrentMap));
        System.out.println("bb 的长度 = " + lengths.get("bb") + "，条目数 = " + lengths.size());

        section("toConcurrentMap-duplicate");
        try {
            Stream.of("apple", "avocado")
                    .collect(Collectors.toConcurrentMap(s -> s.charAt(0), s -> s));
        } catch (IllegalStateException e) {
            System.out.println("键重复抛 " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("toConcurrentMap-merge");
        ConcurrentMap<Character, String> merged = Stream.of("apple", "avocado", "banana")
                .collect(Collectors.toConcurrentMap(s -> s.charAt(0), s -> s, (a, b) -> a + "+" + b));
        System.out.println("a 开头的合并值 = " + merged.get('a'));
        System.out.println("b 开头的值 = " + merged.get('b'));

        section("toConcurrentMap-mapSupplier");
        ConcurrentMap<Integer, String> sortedMap = Stream.of("bb", "a", "ccc")
                .collect(Collectors.toConcurrentMap(String::length, s -> s,
                        (a, b) -> a + "," + b, ConcurrentSkipListMap::new));
        System.out.println("ConcurrentSkipListMap 按长度排序 = " + sortedMap);

        section("toConcurrentMap-null-key");
        try {
            Stream.of("a").collect(Collectors.toConcurrentMap(s -> null, s -> s));
        } catch (NullPointerException e) {
            System.out.println("键为 null 抛 " + e.getClass().getSimpleName());
        }
    }
}
