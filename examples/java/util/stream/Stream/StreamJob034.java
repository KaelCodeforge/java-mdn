import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class StreamJob034 {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("mapToDouble-basic");
        DoubleStream doubles = Stream.of("a", "bb", "ccc").mapToDouble(String::length);
        System.out.println("toArray -> " + Arrays.toString(doubles.toArray()));
        System.out.println("sum     -> " + Stream.of("1.5", "2.5").mapToDouble(Double::parseDouble).sum());

        section("mapToInt-basic");
        IntStream lengths = Stream.of("apple", "kiwi", "banana").mapToInt(String::length);
        System.out.println("toArray -> " + Arrays.toString(lengths.toArray()));
        System.out.println("sum     -> " + Stream.of("apple", "kiwi", "banana").mapToInt(String::length).sum());
        System.out.println("max     -> " + Stream.of("apple", "kiwi", "banana").mapToInt(String::length).max().getAsInt());

        section("mapToLong-basic");
        LongStream longs = Stream.of(1, 2, 3).mapToLong(Integer::longValue);
        System.out.println("toArray -> " + Arrays.toString(longs.toArray()));
        System.out.println("sum     -> " + Stream.of(1_000_000_000L, 2_000_000_000L).mapToLong(Long::longValue).sum());
        System.out.println("空流 max -> " + Stream.<Integer>empty().mapToLong(Integer::longValue).max());

        section("max-basic");
        List<String> words = Arrays.asList("pear", "fig", "banana", "kiwi");
        Optional<String> longest = words.stream().max(Comparator.comparingInt(String::length));
        System.out.println("最长的词 -> " + longest.get());
        System.out.println("max 按字母序 -> " + words.stream().max(Comparator.naturalOrder()).get());
        System.out.println("空流 max -> " + Stream.<String>empty().max(Comparator.naturalOrder()));

        section("min-basic");
        List<Integer> nums = Arrays.asList(5, 2, 9, 1, 7);
        System.out.println("最小值 -> " + nums.stream().min(Comparator.naturalOrder()).get());
        System.out.println("空流 min -> " + Stream.<Integer>empty().min(Comparator.naturalOrder()));
        System.out.println("isEmpty -> " + !Stream.<Integer>empty().min(Comparator.naturalOrder()).isPresent());

        section("noneMatch-basic");
        System.out.println("都不为负 -> " + Stream.of(1, 2, 3).noneMatch(n -> n < 0));
        System.out.println("有负数     -> " + Stream.of(1, -2, 3).noneMatch(n -> n < 0));
        System.out.println("空流       -> " + Stream.<Integer>empty().noneMatch(n -> n < 0));
        final int[] calls = {0};
        boolean result = Stream.of(10, 20, 30).noneMatch(n -> {
            calls[0]++;
            return n > 15;
        });
        System.out.println("遇到 20 即短路 -> " + result + "，predicate 调用次数 -> " + calls[0]);

        section("of-single");
        Stream<String> single = Stream.of("only");
        System.out.println("count -> " + single.count());
        System.out.println("元素  -> " + Stream.of("only").collect(Collectors.toList()));

        section("of-varargs");
        String[] arr = {"a", "b", "c"};
        System.out.println("varargs 数组 -> " + Stream.of(arr).collect(Collectors.toList()));
        System.out.println("count        -> " + Stream.of(1, 2, 3, 4).count());
        System.out.println("空 varargs   -> " + Stream.<String>of().collect(Collectors.toList()));

        section("peek-basic");
        List<String> seen = new java.util.ArrayList<>();
        List<String> upper = Stream.of("one", "two", "three")
                .filter(s -> s.length() > 3)
                .peek(s -> seen.add("过滤后: " + s))
                .map(String::toUpperCase)
                .peek(s -> seen.add("转换后: " + s))
                .collect(Collectors.toList());
        System.out.println("结果 -> " + upper);
        System.out.println("peek 记录 -> " + seen);

        section("reduce-identity");
        int sum = Stream.of(1, 2, 3, 4).reduce(0, Integer::sum);
        System.out.println("sum            -> " + sum);
        System.out.println("空流带种子     -> " + Stream.<Integer>empty().reduce(10, Integer::sum));
        System.out.println("字符串拼接     -> " + Stream.of("a", "b", "c").reduce("", (a, b) -> a + b));

        section("reduce-no-identity");
        Optional<Integer> max = Stream.of(3, 7, 2).reduce((a, b) -> a > b ? a : b);
        System.out.println("max        -> " + max);
        System.out.println("单元素流   -> " + Stream.of(42).reduce(Integer::sum));
        System.out.println("空流       -> " + Stream.<Integer>empty().reduce(Integer::sum));
        try {
            System.out.println(Stream.of(1, 2).reduce((a, b) -> (Integer) null));
        } catch (NullPointerException ex) {
            System.out.println("归约结果为 null -> " + ex.getClass().getName());
        }

        section("reduce-three-arg");
        int total = Stream.of(1, 2, 3, 4).reduce(0, (acc, x) -> acc + x, (a, b) -> a + b);
        System.out.println("sum -> " + total);
        System.out.println("空流 -> " + Stream.<Integer>empty().reduce(5, (acc, x) -> acc + x, (a, b) -> a + b));
        int parallelSum = Stream.of(1, 2, 3, 4, 5, 6).parallel()
                .reduce(0, (acc, x) -> acc + x, (a, b) -> a + b);
        System.out.println("并行 sum -> " + parallelSum);

        section("skip-basic");
        System.out.println("skip(2)         -> " + Stream.of(1, 2, 3, 4, 5).skip(2).collect(Collectors.toList()));
        System.out.println("skip(0)         -> " + Stream.of(1, 2, 3).skip(0).collect(Collectors.toList()));
        System.out.println("skip 超过长度   -> " + Stream.of(1, 2).skip(10).collect(Collectors.toList()));
        try {
            Stream.of(1, 2, 3).skip(-1);
        } catch (IllegalArgumentException ex) {
            System.out.println("skip(-1) -> " + ex.getClass().getName());
        }

        section("sorted-natural");
        System.out.println("数字 -> " + Stream.of(3, 1, 2).sorted().collect(Collectors.toList()));
        System.out.println("字符串 -> " + Stream.of("pear", "apple", "fig").sorted().collect(Collectors.toList()));

        section("sorted-comparator");
        System.out.println("降序 -> " + Stream.of(3, 1, 2).sorted(Comparator.reverseOrder()).collect(Collectors.toList()));
        System.out.println("按长度 -> " + Stream.of("pear", "fig", "apple")
                .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
                .collect(Collectors.toList()));

        section("toArray-basic");
        Object[] objects = Stream.of("a", "b", "c").toArray();
        System.out.println("长度 -> " + objects.length);
        System.out.println("内容 -> " + Arrays.toString(objects));
        System.out.println("元素类型 -> " + objects[0].getClass().getName());

        section("toArray-generator");
        String[] strings = Stream.of("a", "b", "c").toArray(String[]::new);
        System.out.println("类型 -> " + strings.getClass().getName());
        System.out.println("内容 -> " + Arrays.toString(strings));
        Integer[] empty = Stream.<Integer>empty().toArray(Integer[]::new);
        System.out.println("空流长度 -> " + empty.length);
        try {
            Stream.of("a", 1, true).toArray(Integer[]::new);
        } catch (ArrayStoreException ex) {
            System.out.println("元素类型不兼容 -> " + ex.getClass().getName());
        }
    }
}
