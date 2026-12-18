import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

// Stream 的创建、中间操作、短路判断、终结操作与 Builder 示例
public class StreamJob033 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("class-overview");
        long redCount = Stream.of("red", "blue", "red")
                .filter(color -> "red".equals(color))
                .count();
        System.out.println("红色水果数量 = " + redCount);
        int totalLength = Stream.of("a", "bb", "ccc").mapToInt(String::length).sum();
        System.out.println("字符串长度总和 = " + totalLength);
        List<String> upper = Stream.of("one", "two").map(String::toUpperCase).collect(Collectors.toList());
        System.out.println("转大写 = " + upper);

        section("Builder-basic");
        Stream.Builder<String> streamBuilder = Stream.builder();
        streamBuilder.add("c");
        streamBuilder.accept("a");
        streamBuilder.add("b");
        System.out.println("build 后的元素: " + streamBuilder.build().collect(Collectors.toList()));

        section("Builder-add-chain");
        Stream.Builder<String> chainBuilder = Stream.builder();
        Stream.Builder<String> returned = chainBuilder.add("x").add("y");
        System.out.println("add 返回同一个 builder: " + (returned == chainBuilder));
        System.out.println("链式添加后 build: " + chainBuilder.build().collect(Collectors.toList()));

        section("Builder-after-build");
        Stream.Builder<Integer> builtBuilder = Stream.builder();
        builtBuilder.add(1);
        Stream<Integer> built = builtBuilder.build();
        System.out.println("build 结果: " + built.collect(Collectors.toList()));
        try {
            builtBuilder.add(2);
        } catch (IllegalStateException e) {
            System.out.println("build 后再 add: " + e.getClass().getSimpleName());
        }
        try {
            builtBuilder.accept(2);
        } catch (IllegalStateException e) {
            System.out.println("build 后再 accept: " + e.getClass().getSimpleName());
        }
        try {
            builtBuilder.build();
        } catch (IllegalStateException e) {
            System.out.println("第二次 build: " + e.getClass().getSimpleName());
        }

        section("builder-static");
        Stream<String> builtStream = Stream.<String>builder().add("one").add("two").build();
        System.out.println("Stream.builder() 构造的流: " + builtStream.collect(Collectors.toList()));
        Stream<String> emptyBuilt = Stream.<String>builder().build();
        System.out.println("空 builder 构建的流元素个数: " + emptyBuilt.count());

        section("allMatch-basic");
        System.out.println("都大于 0: " + Stream.of(1, 2, 3).allMatch(n -> n > 0));
        System.out.println("有一个不大于 0: " + Stream.of(1, -2, 3).allMatch(n -> n > 0));

        section("allMatch-empty");
        final int[] allMatchCalls = {0};
        boolean allOfEmpty = Stream.<Integer>empty().allMatch(n -> {
            allMatchCalls[0]++;
            return false;
        });
        System.out.println("empty.allMatch: " + allOfEmpty + "，predicate 调用次数: " + allMatchCalls[0]);

        section("allMatch-short-circuit");
        final int[] allMatchShortCalls = {0};
        boolean allLessThanThree = Stream.of(1, 2, 3, 4).allMatch(n -> {
            allMatchShortCalls[0]++;
            return n < 3;
        });
        System.out.println("allMatch(n < 3): " + allLessThanThree + "，predicate 调用次数: "
                + allMatchShortCalls[0]);

        section("allMatch-null");
        try {
            Stream.of(1, 2).allMatch(null);
        } catch (NullPointerException e) {
            System.out.println("allMatch(null): " + e.getClass().getName());
        }

        section("anyMatch-basic");
        System.out.println("有负数: " + Stream.of(1, -2, 3).anyMatch(n -> n < 0));
        System.out.println("都是正数: " + Stream.of(1, 2, 3).anyMatch(n -> n < 0));

        section("anyMatch-empty");
        final int[] anyMatchCalls = {0};
        boolean anyOfEmpty = Stream.<Integer>empty().anyMatch(n -> {
            anyMatchCalls[0]++;
            return true;
        });
        System.out.println("empty.anyMatch: " + anyOfEmpty + "，predicate 调用次数: " + anyMatchCalls[0]);

        section("anyMatch-short-circuit");
        final int[] anyMatchShortCalls = {0};
        boolean anyGreaterThanTwo = Stream.of(1, 2, 3, 4).anyMatch(n -> {
            anyMatchShortCalls[0]++;
            return n > 2;
        });
        System.out.println("anyMatch(n > 2): " + anyGreaterThanTwo + "，predicate 调用次数: "
                + anyMatchShortCalls[0]);

        section("anyMatch-null");
        try {
            Stream.of(1, 2).anyMatch(null);
        } catch (NullPointerException e) {
            System.out.println("anyMatch(null): " + e.getClass().getName());
        }

        section("collect-collector-list");
        List<String> list = Stream.of("b", "a", "c").collect(Collectors.toList());
        System.out.println("Collectors.toList(): " + list);

        section("collect-collector-join");
        String joined = Stream.of("a", "b", "c").collect(Collectors.joining("-"));
        System.out.println("Collectors.joining(\"-\"): " + joined);

        section("collect-collector-grouping");
        java.util.Map<Integer, List<String>> byLength = Stream.of("cat", "dog", "bird", "cow")
                .collect(Collectors.groupingBy(String::length));
        System.out.println("长度为 3 的词: " + byLength.get(3));
        System.out.println("长度为 4 的词: " + byLength.get(4));

        section("collect-three-list");
        List<String> collected = Stream.of("a", "b", "c").collect(
                ArrayList::new,
                (acc, element) -> acc.add(element),
                ArrayList::addAll);
        System.out.println("三参数 collect 到 ArrayList: " + collected);

        section("collect-three-stringbuilder");
        StringBuilder sb = Stream.of("a", "b", "c").collect(
                StringBuilder::new,
                StringBuilder::append,
                StringBuilder::append);
        System.out.println("三参数 collect 到 StringBuilder: " + sb);

        section("collect-three-empty");
        List<String> emptyCollected = Stream.<String>empty().collect(
                ArrayList::new,
                (acc, element) -> acc.add(element),
                ArrayList::addAll);
        System.out.println("空流 collect: " + emptyCollected);

        section("collect-three-parallel");
        List<Integer> parallelCollected = Stream.of(1, 2, 3, 4).parallel().collect(
                ArrayList::new,
                List::add,
                List::addAll);
        System.out.println("并行 collect: " + parallelCollected);

        section("concat-basic");
        Stream<String> first = Stream.of("a", "b");
        Stream<String> second = Stream.of("c", "d");
        System.out.println("拼接结果: " + Stream.concat(first, second).collect(Collectors.toList()));

        section("concat-lazy");
        List<String> evaluated = new ArrayList<>();
        Stream<String> left = Stream.of("a", "b").peek(evaluated::add);
        Stream<String> right = Stream.of("c", "d").peek(evaluated::add);
        Stream<String> concatenated = Stream.concat(left, right);
        System.out.println("concat 之后尚未求值: " + evaluated);
        System.out.println("终结操作结果: " + concatenated.collect(Collectors.toList())
                + "，求值记录: " + evaluated);

        section("concat-close");
        StringBuilder closed = new StringBuilder();
        Stream<String> withClose = Stream.concat(
                Stream.of("a").onClose(() -> closed.append("first;")),
                Stream.of("b").onClose(() -> closed.append("second;")));
        withClose.close();
        System.out.println("关闭 concat 流后的处理记录: " + closed);

        section("concat-empty");
        System.out.println("与空流拼接: "
                + Stream.concat(Stream.of("a", "b"), Stream.<String>empty()).collect(Collectors.toList()));
        System.out.println("两个空流拼接: "
                + Stream.concat(Stream.<String>empty(), Stream.<String>empty()).collect(Collectors.toList()));

        section("concat-null");
        try {
            Stream.concat(Stream.of("a"), null);
        } catch (NullPointerException e) {
            System.out.println("concat(stream, null): " + e.getClass().getName());
        }

        section("count-basic");
        System.out.println("Stream.of(1, 2, 3, 4).count() = " + Stream.of(1, 2, 3, 4).count());

        section("count-empty");
        System.out.println("empty.count() = " + Stream.empty().count());

        section("count-filter");
        long evenCount = Stream.of(1, 2, 3, 4, 5, 6)
                .filter(n -> n % 2 == 0)
                .count();
        System.out.println("偶数个数 = " + evenCount);
        System.out.println("去重后个数 = " + Stream.of("a", "b", "a").distinct().count());

        section("count-terminal");
        Stream<String> counted = Stream.of("a", "b").filter(s -> true);
        System.out.println("第一次 count: " + counted.count());
        try {
            counted.count();
        } catch (IllegalStateException e) {
            System.out.println("流再次被消费: " + e.getClass().getSimpleName());
        }

        section("distinct-basic");
        System.out.println("去重后: " + Stream.of("a", "b", "a", "c", "b").distinct().collect(Collectors.toList()));
        System.out.println("数字去重: " + Stream.of(3, 1, 3, 2, 1).distinct().collect(Collectors.toList()));

        section("distinct-order");
        System.out.println("有序流保留首次出现的顺序: "
                + Stream.of("b", "a", "b", "c", "a").distinct().collect(Collectors.toList()));

        section("distinct-objects");
        System.out.println("按 equals 判断（两个 new String 内容相同）: "
                + Stream.of(new String("x"), new String("x"), new String("y"))
                        .distinct()
                        .collect(Collectors.toList()));

        section("empty-basic");
        System.out.println("empty.count() = " + Stream.empty().count());
        System.out.println("empty.collect = " + Stream.empty().collect(Collectors.toList()));

        section("empty-operations");
        System.out.println("empty.findFirst() = " + Stream.empty().findFirst());
        System.out.println("empty.anyMatch = " + Stream.empty().anyMatch(e -> true));
        System.out.println("empty.map 后仍为空: " + Stream.<String>empty().map(String::length).collect(Collectors.toList()));

        section("filter-basic");
        System.out.println("偶数: " + Stream.of(1, 2, 3, 4, 5, 6)
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList()));
        System.out.println("非空字符串: " + Stream.of("a", "", "bb", "").filter(s -> !s.isEmpty()).collect(Collectors.toList()));

        section("filter-lazy");
        final int[] filterCalls = {0};
        Stream<Integer> pipeline = Stream.of(1, 2, 3, 4).filter(n -> {
            filterCalls[0]++;
            return n % 2 == 0;
        });
        System.out.println("构造 filter 后调用次数: " + filterCalls[0]);
        System.out.println("findFirst 结果: " + pipeline.findFirst() + "，调用次数: " + filterCalls[0]);

        section("filter-null");
        try {
            Stream.of(1, 2).filter(null).count();
        } catch (NullPointerException e) {
            System.out.println("filter(null): " + e.getClass().getName());
        }

        section("findAny-basic");
        System.out.println("单元素流 findAny: " + Stream.of("only").findAny());

        section("findAny-multi");
        Optional<String> any = Stream.of("a", "b", "c").findAny();
        System.out.println("多元素流结果非空: " + any.isPresent());
        System.out.println("结果来自原元素: " + Arrays.asList("a", "b", "c").contains(any.get()));

        section("findAny-empty");
        System.out.println("空流 findAny: " + Stream.<String>empty().findAny());

        section("findAny-null");
        try {
            Stream.of((String) null).findAny();
        } catch (NullPointerException e) {
            System.out.println("选中的元素为 null: " + e.getClass().getName());
        }

        section("findFirst-basic");
        System.out.println("findFirst: " + Stream.of("a", "b", "c").findFirst());
        System.out.println("过滤后 findFirst: " + Stream.of(1, 2, 3, 4).filter(n -> n > 2).findFirst());

        section("findFirst-empty");
        System.out.println("空流 findFirst: " + Stream.<String>empty().findFirst());

        section("findFirst-short-circuit");
        List<String> seenFirst = new ArrayList<>();
        System.out.println("findFirst 结果: " + Stream.of("a", "b", "c").peek(seenFirst::add).findFirst()
                + "，上游被访问的元素: " + seenFirst);

        section("findFirst-null");
        try {
            Stream.of((String) null).findFirst();
        } catch (NullPointerException e) {
            System.out.println("首个元素为 null: " + e.getClass().getName());
        }

        section("flatMap-basic");
        List<String> letters = Stream.of("ab", "cd")
                .flatMap(s -> Stream.of(s.split("")))
                .collect(Collectors.toList());
        System.out.println("拆成单个字符: " + letters);

        section("flatMap-empty");
        List<Integer> flattened = Stream.of(Arrays.asList(1, 2), Arrays.<Integer>asList(), Arrays.asList(3))
                .flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println("摊平嵌套列表: " + flattened);

        section("flatMap-null-mapping");
        List<String> nullSkipped = Stream.of("keep", "skip")
                .flatMap(s -> s.equals("skip") ? null : Stream.of(s, s + "!"))
                .collect(Collectors.toList());
        System.out.println("映射结果为 null 时按空流处理: " + nullSkipped);

        section("flatMap-nested");
        List<String> words = Arrays.asList("hello world", "stream api");
        List<String> split = words.stream()
                .flatMap(line -> Arrays.stream(line.split(" +")))
                .collect(Collectors.toList());
        System.out.println("按空格拆词并摊平: " + split);

        section("flatMapToDouble-basic");
        double[] doubles = Stream.of("1.5,2.5", "3.0")
                .flatMapToDouble(s -> Arrays.stream(s.split(",")).mapToDouble(Double::parseDouble))
                .toArray();
        System.out.println("flatMapToDouble: " + Arrays.toString(doubles));

        section("flatMapToDouble-null-mapping");
        double[] skipped = Stream.of("1.5", "skip")
                .flatMapToDouble(s -> s.equals("skip") ? null : DoubleStream.of(Double.parseDouble(s)))
                .toArray();
        System.out.println("null 映射按空流处理: " + Arrays.toString(skipped));

        section("flatMapToDouble-empty");
        double[] empty = Stream.<String>empty().flatMapToDouble(s -> DoubleStream.of(1.0)).toArray();
        System.out.println("空流 flatMapToDouble: " + Arrays.toString(empty));

        section("flatMapToInt-basic");
        int[] ints = Stream.of("1,2", "3")
                .flatMapToInt(s -> Arrays.stream(s.split(",")).mapToInt(Integer::parseInt))
                .toArray();
        System.out.println("flatMapToInt: " + Arrays.toString(ints));

        section("flatMapToInt-null-mapping");
        int[] intsSkipped = Stream.of("2", "skip")
                .flatMapToInt(s -> s.equals("skip") ? null : IntStream.of(Integer.parseInt(s)))
                .toArray();
        System.out.println("null 映射按空流处理: " + Arrays.toString(intsSkipped));

        section("flatMapToLong-basic");
        long[] longs = Stream.of("10,20", "30")
                .flatMapToLong(s -> Arrays.stream(s.split(",")).mapToLong(Long::parseLong))
                .toArray();
        System.out.println("flatMapToLong: " + Arrays.toString(longs));

        section("flatMapToLong-null-mapping");
        long[] longsSkipped = Stream.of("7", "skip")
                .flatMapToLong(s -> s.equals("skip") ? null : LongStream.of(Long.parseLong(s)))
                .toArray();
        System.out.println("null 映射按空流处理: " + Arrays.toString(longsSkipped));

        section("forEach-basic");
        StringBuilder forEachResult = new StringBuilder();
        Stream.of("a", "b", "c").forEach(s -> forEachResult.append(s).append(' '));
        System.out.println("forEach 拼接: " + forEachResult.toString().trim());

        section("forEach-null");
        try {
            Stream.of("a").forEach(null);
        } catch (NullPointerException e) {
            System.out.println("forEach(null): " + e.getClass().getName());
        }

        section("forEachOrdered-basic");
        StringBuilder orderedSb = new StringBuilder();
        Stream.of("a", "b", "c").forEachOrdered(s -> orderedSb.append(s).append(' '));
        System.out.println("顺序流 forEachOrdered: " + orderedSb.toString().trim());

        section("forEachOrdered-parallel");
        StringBuilder parallelSb = new StringBuilder();
        Stream.of("a", "b", "c", "d").parallel().forEachOrdered(parallelSb::append);
        System.out.println("并行流 forEachOrdered 仍按遇到顺序: " + parallelSb);

        section("generate-constant");
        System.out.println("generate 常量: "
                + Stream.generate(() -> "x").limit(4).collect(Collectors.toList()));

        section("generate-sequence");
        final int[] counter = {0};
        final int[] supplierCalls = {0};
        List<Integer> generated = Stream.generate(() -> {
            supplierCalls[0]++;
            return ++counter[0];
        }).limit(4).collect(Collectors.toList());
        System.out.println("generate 序列: " + generated + "，supplier 调用次数: " + supplierCalls[0]);

        section("generate-lazy");
        final int[] lazyCalls = {0};
        Stream<Integer> lazyStream = Stream.generate(() -> ++lazyCalls[0]);
        System.out.println("创建 generate 后调用次数: " + lazyCalls[0]);
        System.out.println("limit(3) 并消费: " + lazyStream.limit(3).collect(Collectors.toList())
                + "，supplier 调用次数: " + lazyCalls[0]);

        section("generate-null");
        try {
            Stream.generate(null);
        } catch (NullPointerException e) {
            System.out.println("generate(null): " + e.getClass().getName());
        }

        section("iterate-basic");
        System.out.println("iterate 翻倍: "
                + Stream.iterate(1, n -> n * 2).limit(6).collect(Collectors.toList()));

        section("iterate-string");
        System.out.println("iterate 字符串: "
                + Stream.iterate("a", s -> s + "b").limit(3).collect(Collectors.toList()));

        section("iterate-null");
        try {
            Stream.iterate("a", null);
        } catch (NullPointerException e) {
            System.out.println("iterate(seed, null): " + e.getClass().getName());
        }

        section("limit-basic");
        System.out.println("limit(3): " + Stream.of(1, 2, 3, 4, 5).limit(3).collect(Collectors.toList()));
        System.out.println("limit 超过元素个数: " + Stream.of(1, 2, 3).limit(10).collect(Collectors.toList()));

        section("limit-infinite");
        System.out.println("无限流截断: "
                + Stream.iterate(1, n -> n * 3).limit(5).collect(Collectors.toList()));

        section("limit-zero");
        System.out.println("limit(0): " + Stream.of(1, 2, 3).limit(0).collect(Collectors.toList()));

        section("limit-short-circuit");
        List<Integer> limitSeen = new ArrayList<>();
        List<Integer> limited = Stream.of(1, 2, 3, 4).peek(limitSeen::add).limit(2).collect(Collectors.toList());
        System.out.println("limit(2) 结果: " + limited + "，上游被访问的元素: " + limitSeen);

        section("limit-negative");
        try {
            Stream.of(1, 2, 3).limit(-1).count();
        } catch (IllegalArgumentException e) {
            System.out.println("limit(-1): " + e.getClass().getName() + "，消息: " + e.getMessage());
        }

        section("map-basic");
        System.out.println("长度映射: " + Stream.of("a", "bb", "ccc").map(String::length).collect(Collectors.toList()));
        System.out.println("转大写: " + Stream.of("one", "two").map(String::toUpperCase).collect(Collectors.toList()));

        section("map-type-change");
        List<Integer> lengths = Stream.of("apple", "kiwi").map(String::length).collect(Collectors.toList());
        System.out.println("String 流映射成 Integer 流: " + lengths);

        section("map-lazy");
        final int[] mapCalls = {0};
        Stream<Integer> mapped = Stream.of(1, 2, 3, 4).map(n -> {
            mapCalls[0]++;
            return n * 10;
        });
        System.out.println("构造 map 后调用次数: " + mapCalls[0]);
        System.out.println("取前两个: " + mapped.limit(2).collect(Collectors.toList())
                + "，map 调用次数: " + mapCalls[0]);

        section("map-null");
        try {
            Stream.of("a").map(null).count();
        } catch (NullPointerException e) {
            System.out.println("map(null): " + e.getClass().getName());
        }
    }
}
