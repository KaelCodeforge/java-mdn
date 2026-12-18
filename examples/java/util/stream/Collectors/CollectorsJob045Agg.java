import java.util.Arrays;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.LongSummaryStatistics;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// Collectors 的 summing / averaging / summarizing / reducing / minBy / maxBy 示例
public class CollectorsJob045Agg {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Person {
        final String city;
        final int salary;

        Person(String city, int salary) {
            this.city = city;
            this.salary = salary;
        }
    }

    public static void main(String[] args) {
        section("summingInt-basic");
        Integer totalLength = Stream.of("a", "bb", "ccc").collect(Collectors.summingInt(String::length));
        System.out.println("长度总和 = " + totalLength + "，类型 = " + totalLength.getClass().getSimpleName());
        System.out.println("空流 = " + Stream.<String>empty().collect(Collectors.summingInt(String::length)));

        section("summingInt-downstream");
        Map<Character, Integer> lengthByLetter = Stream.of("apple", "avocado", "banana")
                .collect(Collectors.groupingBy(s -> s.charAt(0), TreeMap::new,
                        Collectors.summingInt(String::length)));
        System.out.println("按首字母分组求和 = " + lengthByLetter);

        section("summingLong-basic");
        Long total = Stream.of(1_000_000_000L, 2_000_000_000L, 3_000_000_000L)
                .collect(Collectors.summingLong(x -> x));
        System.out.println("long 总和 = " + total + "，类型 = " + total.getClass().getSimpleName());
        System.out.println("空流 = " + Stream.<Long>empty().collect(Collectors.summingLong(x -> x)));

        section("summingDouble-basic");
        Double sum = Stream.of("1.5", "2.25", "3.0")
                .collect(Collectors.summingDouble(Double::parseDouble));
        System.out.println("double 总和 = " + sum + "，类型 = " + sum.getClass().getSimpleName());
        System.out.println("空流 = " + Stream.<String>empty().collect(Collectors.summingDouble(Double::parseDouble)));

        section("summingDouble-special");
        Double withNaN = Stream.of(1.0, Double.NaN, 2.0)
                .collect(Collectors.summingDouble(x -> x));
        System.out.println("含 NaN 的和 = " + withNaN);
        Double withPositiveInfinity = Stream.of(1.0, Double.POSITIVE_INFINITY, 2.0)
                .collect(Collectors.summingDouble(x -> x));
        System.out.println("含正无穷的和 = " + withPositiveInfinity);
        Double withNegativeInfinity = Stream.of(1.0, Double.NEGATIVE_INFINITY, 2.0)
                .collect(Collectors.summingDouble(x -> x));
        System.out.println("含负无穷的和 = " + withNegativeInfinity);

        section("averagingInt-basic");
        Double average = Stream.of(1, 2, 3, 4).collect(Collectors.averagingInt(x -> x));
        System.out.println("平均值 = " + average + "，类型 = " + average.getClass().getSimpleName());
        System.out.println("1 和 2 的平均 = " + Stream.of(1, 2).collect(Collectors.averagingInt(x -> x)));
        System.out.println("空流平均值 = " + Stream.<Integer>empty().collect(Collectors.averagingInt(x -> x)));

        section("averagingLong-basic");
        Double longAverage = Stream.of(10L, 20L, 30L).collect(Collectors.averagingLong(x -> x));
        System.out.println("long 平均值 = " + longAverage);
        System.out.println("空流平均值 = " + Stream.<Long>empty().collect(Collectors.averagingLong(x -> x)));

        section("averagingDouble-basic");
        Double doubleAverage = Stream.of("1.0", "2.0", "6.0")
                .collect(Collectors.averagingDouble(Double::parseDouble));
        System.out.println("double 平均值 = " + doubleAverage);
        System.out.println("空流平均值 = "
                + Stream.<String>empty().collect(Collectors.averagingDouble(Double::parseDouble)));
        Double nanAverage = Stream.of(1.0, Double.NaN)
                .collect(Collectors.averagingDouble(x -> x));
        System.out.println("含 NaN 的平均 = " + nanAverage);

        section("summarizingInt-basic");
        IntSummaryStatistics intStats = Stream.of(3, 1, 4, 1, 5)
                .collect(Collectors.summarizingInt(x -> x));
        System.out.println("count=" + intStats.getCount() + " sum=" + intStats.getSum()
                + " min=" + intStats.getMin() + " max=" + intStats.getMax()
                + " average=" + intStats.getAverage());

        section("summarizingInt-empty");
        IntSummaryStatistics emptyIntStats = Stream.<Integer>empty()
                .collect(Collectors.summarizingInt(x -> x));
        System.out.println("空流 count=" + emptyIntStats.getCount() + " sum=" + emptyIntStats.getSum()
                + " min=" + emptyIntStats.getMin() + " max=" + emptyIntStats.getMax()
                + " average=" + emptyIntStats.getAverage());

        section("summarizingLong-basic");
        LongSummaryStatistics longStats = Stream.of(3L, 1L, 4L, 1L, 5L)
                .collect(Collectors.summarizingLong(x -> x));
        System.out.println("count=" + longStats.getCount() + " sum=" + longStats.getSum()
                + " min=" + longStats.getMin() + " max=" + longStats.getMax()
                + " average=" + longStats.getAverage());

        section("summarizingLong-empty");
        LongSummaryStatistics emptyLongStats = Stream.<Long>empty()
                .collect(Collectors.summarizingLong(x -> x));
        System.out.println("空流 count=" + emptyLongStats.getCount() + " sum=" + emptyLongStats.getSum()
                + " min=" + emptyLongStats.getMin() + " max=" + emptyLongStats.getMax()
                + " average=" + emptyLongStats.getAverage());

        section("summarizingDouble-basic");
        DoubleSummaryStatistics doubleStats = Stream.of(1.0, 2.0, 6.0)
                .collect(Collectors.summarizingDouble(x -> x));
        System.out.println("count=" + doubleStats.getCount() + " sum=" + doubleStats.getSum()
                + " min=" + doubleStats.getMin() + " max=" + doubleStats.getMax()
                + " average=" + doubleStats.getAverage());

        section("summarizingDouble-empty");
        DoubleSummaryStatistics emptyDoubleStats = Stream.<Double>empty()
                .collect(Collectors.summarizingDouble(x -> x));
        System.out.println("空流 count=" + emptyDoubleStats.getCount() + " sum=" + emptyDoubleStats.getSum()
                + " min=" + emptyDoubleStats.getMin() + " max=" + emptyDoubleStats.getMax()
                + " average=" + emptyDoubleStats.getAverage());

        section("reducing-one-arg");
        Optional<Integer> max = Stream.of(3, 1, 4, 1, 5)
                .collect(Collectors.reducing(BinaryOperator.maxBy(Integer::compare)));
        System.out.println("reducing 求最大 = " + max);
        Optional<Integer> emptyReduced = Stream.<Integer>empty()
                .collect(Collectors.reducing((a, b) -> a + b));
        System.out.println("空流 reducing = " + emptyReduced);

        section("reducing-identity");
        Integer sumWithIdentity = Stream.of(1, 2, 3).collect(Collectors.reducing(0, Integer::sum));
        System.out.println("identity 0 求和 = " + sumWithIdentity);
        System.out.println("空流返回 identity = " + Stream.<Integer>empty().collect(Collectors.reducing(100, Integer::sum)));

        section("reducing-mapper");
        Integer mappedSum = Stream.of("a", "bb", "ccc")
                .collect(Collectors.reducing(0, String::length, Integer::sum));
        System.out.println("映射后求和 = " + mappedSum);
        System.out.println("空流映射归约返回 identity = "
                + Stream.<String>empty().collect(Collectors.reducing(0, String::length, Integer::sum)));

        section("reducing-downstream");
        List<Person> people = Arrays.asList(
                new Person("北京", 12000), new Person("上海", 15000), new Person("北京", 10000));
        Map<String, Integer> salaryByCity = people.stream()
                .collect(Collectors.groupingBy(p -> p.city, TreeMap::new,
                        Collectors.reducing(0, p -> p.salary, Integer::sum)));
        System.out.println("按城市归约工资总和 = " + salaryByCity);

        section("maxBy-minBy-basic");
        Optional<String> longest = Stream.of("kiwi", "banana", "fig")
                .collect(Collectors.maxBy(Comparator.comparingInt(String::length)));
        Optional<String> shortest = Stream.of("kiwi", "banana", "fig")
                .collect(Collectors.minBy(Comparator.comparingInt(String::length)));
        System.out.println("最长 = " + longest + "，最短 = " + shortest);
        System.out.println("空流 maxBy = " + Stream.<String>empty().collect(Collectors.maxBy(Comparator.naturalOrder())));
        System.out.println("空流 minBy = " + Stream.<String>empty().collect(Collectors.minBy(Comparator.naturalOrder())));

        section("maxBy-minBy-tie");
        Optional<String> firstMax = Stream.of("bb", "cc", "dd")
                .collect(Collectors.maxBy(Comparator.comparingInt(String::length)));
        System.out.println("等长时 maxBy 保留先出现的 = " + firstMax.get());

        section("maxBy-null-comparator");
        try {
            Collectors.maxBy(null);
        } catch (NullPointerException e) {
            System.out.println("comparator 为 null 抛 " + e.getClass().getSimpleName());
        }
        try {
            Collectors.minBy(null);
        } catch (NullPointerException e) {
            System.out.println("minBy comparator 为 null 抛 " + e.getClass().getSimpleName());
        }
    }
}
