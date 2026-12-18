import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.PrimitiveIterator;
import java.util.function.IntConsumer;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/** IntStream 前半成员：构建、过滤、查找、遍历、收集与转换 */
public class IntStreamJob023 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("Builder-build");
        IntStream.Builder streamBuilder = IntStream.builder();
        streamBuilder.add(3);
        streamBuilder.accept(1);
        streamBuilder.add(2);
        System.out.println("build 后的元素: " + Arrays.toString(streamBuilder.build().toArray()));

        section("Builder-add-chain");
        IntStream.Builder chainBuilder = IntStream.builder();
        IntStream.Builder returned = chainBuilder.add(10).add(20);
        System.out.println("add 返回同一个 builder: " + (returned == chainBuilder));
        System.out.println("链式添加后 build: " + Arrays.toString(chainBuilder.build().toArray()));

        section("Builder-after-build");
        IntStream.Builder builtBuilder = IntStream.builder();
        builtBuilder.add(1);
        IntStream built = builtBuilder.build();
        System.out.println("build 结果: " + Arrays.toString(built.toArray()));
        try {
            builtBuilder.add(2);
        } catch (IllegalStateException e) {
            System.out.println("build 后再 add: " + e.getClass().getSimpleName());
        }
        try {
            builtBuilder.build();
        } catch (IllegalStateException e) {
            System.out.println("第二次 build: " + e.getClass().getSimpleName());
        }

        section("allMatch-basic");
        System.out.println("都大于 0: " + IntStream.of(1, 2, 3).allMatch(value -> value > 0));
        System.out.println("有一个不大于 0: " + IntStream.of(1, -2, 3).allMatch(value -> value > 0));

        section("allMatch-empty");
        final int[] allMatchCalls = {0};
        boolean allOfEmpty = IntStream.empty().allMatch(value -> {
            allMatchCalls[0]++;
            return false;
        });
        System.out.println("empty.allMatch: " + allOfEmpty + "，predicate 调用次数: " + allMatchCalls[0]);

        section("allMatch-short-circuit");
        final int[] allMatchShortCalls = {0};
        boolean allLessThanThree = IntStream.of(1, 2, 3, 4).allMatch(value -> {
            allMatchShortCalls[0]++;
            return value < 3;
        });
        System.out.println("allMatch(value < 3): " + allLessThanThree + "，predicate 调用次数: " + allMatchShortCalls[0]);

        section("allMatch-null");
        try {
            IntStream.of(1, 2).allMatch(null);
        } catch (Exception e) {
            System.out.println("allMatch(null): " + e.getClass().getName());
        }

        section("anyMatch-basic");
        System.out.println("有偶数: " + IntStream.of(1, 2, 3).anyMatch(value -> value % 2 == 0));
        System.out.println("有负数: " + IntStream.of(1, 2, 3).anyMatch(value -> value < 0));

        section("anyMatch-empty");
        final int[] anyMatchCalls = {0};
        boolean anyOfEmpty = IntStream.empty().anyMatch(value -> {
            anyMatchCalls[0]++;
            return true;
        });
        System.out.println("empty.anyMatch: " + anyOfEmpty + "，predicate 调用次数: " + anyMatchCalls[0]);

        section("anyMatch-short-circuit");
        final int[] anyMatchShortCalls = {0};
        boolean anyGreaterThanThree = IntStream.of(1, 4, 5, 6).anyMatch(value -> {
            anyMatchShortCalls[0]++;
            return value > 3;
        });
        System.out.println("anyMatch(value > 3): " + anyGreaterThanThree + "，predicate 调用次数: " + anyMatchShortCalls[0]);

        section("anyMatch-null");
        try {
            IntStream.of(1, 2).anyMatch(null);
        } catch (Exception e) {
            System.out.println("anyMatch(null): " + e.getClass().getName());
        }

        section("asDoubleStream-basic");
        double[] doubles = IntStream.of(-1, 0, 3).asDoubleStream().toArray();
        System.out.println("asDoubleStream: " + Arrays.toString(doubles));

        section("asDoubleStream-sum");
        double doubleSum = IntStream.rangeClosed(1, 4).asDoubleStream().sum();
        System.out.println("asDoubleStream().sum(): " + doubleSum);

        section("asDoubleStream-empty");
        System.out.println("empty: " + Arrays.toString(IntStream.empty().asDoubleStream().toArray()));

        section("asLongStream-basic");
        long[] longs = IntStream.of(-1, 0, 3).asLongStream().toArray();
        System.out.println("asLongStream: " + Arrays.toString(longs));

        section("asLongStream-sum");
        long longSum = IntStream.rangeClosed(1, 4).asLongStream().sum();
        System.out.println("asLongStream().sum(): " + longSum);

        section("asLongStream-large");
        int intSum = IntStream.of(Integer.MAX_VALUE, Integer.MAX_VALUE).sum();
        long exactSum = IntStream.of(Integer.MAX_VALUE, Integer.MAX_VALUE).asLongStream().sum();
        System.out.println("int sum 溢出: " + intSum + "，long sum: " + exactSum);

        section("average-basic");
        OptionalDouble average = IntStream.of(1, 2, 3, 4).average();
        System.out.println("average: " + average.getAsDouble());

        section("average-empty");
        OptionalDouble emptyAverage = IntStream.empty().average();
        System.out.println("empty isPresent: " + emptyAverage.isPresent() + "，orElse(-1.0): " + emptyAverage.orElse(-1.0));

        section("average-single");
        System.out.println("average(7): " + IntStream.of(7).average().getAsDouble());

        section("average-large");
        System.out.println("两个 Integer.MAX_VALUE 的平均: "
                + IntStream.of(Integer.MAX_VALUE, Integer.MAX_VALUE).average().getAsDouble());

        section("boxed-basic");
        List<Integer> boxedList = IntStream.of(1, 2, 3).boxed().collect(Collectors.toList());
        System.out.println("boxed: " + boxedList);

        section("boxed-type");
        Object boxedFirst = IntStream.of(1).boxed().findFirst().get();
        System.out.println("元素类型: " + boxedFirst.getClass().getName());

        section("boxed-empty");
        System.out.println("empty: " + IntStream.empty().boxed().collect(Collectors.toList()));

        section("boxed-operation");
        int boxedReduce = IntStream.of(1, 2, 3, 4).boxed().reduce(0, Integer::sum);
        System.out.println("boxed 后 reduce 求和: " + boxedReduce);

        section("builder-basic");
        IntStream.Builder factoryBuilder = IntStream.builder();
        factoryBuilder.add(5).add(6);
        System.out.println("IntStream.builder(): " + Arrays.toString(factoryBuilder.build().toArray()));

        section("builder-empty");
        System.out.println("空 builder build: " + Arrays.toString(IntStream.builder().build().toArray()));

        section("collect-list");
        ArrayList<Integer> collected = IntStream.of(3, 1, 2).collect(
                ArrayList::new,
                (acc, value) -> acc.add(value),
                ArrayList::addAll);
        System.out.println("collect 到 ArrayList: " + collected);

        section("collect-stringbuilder");
        StringBuilder joined = IntStream.of(1, 2, 3).collect(
                StringBuilder::new,
                (sb, value) -> sb.append(value).append('-'),
                StringBuilder::append);
        System.out.println("collect 到 StringBuilder: " + joined);

        section("collect-empty");
        List<Integer> emptyCollected = IntStream.empty().collect(
                ArrayList::new,
                (list, value) -> list.add(value),
                ArrayList::addAll);
        System.out.println("empty collect: " + emptyCollected);

        section("collect-parallel");
        List<Integer> parallelCollected = IntStream.of(1, 2, 3, 4).parallel().collect(
                ArrayList::new,
                (list, value) -> list.add(value),
                ArrayList::addAll);
        System.out.println("parallel collect: " + parallelCollected);

        section("concat-basic");
        int[] concatArray = IntStream.concat(IntStream.of(1, 2), IntStream.of(3, 4)).toArray();
        System.out.println("concat: " + Arrays.toString(concatArray));

        section("concat-empty");
        int[] concatEmpty = IntStream.concat(IntStream.empty(), IntStream.of(8)).toArray();
        System.out.println("empty 在前: " + Arrays.toString(concatEmpty));

        section("concat-order");
        int[] concatOrder = IntStream.concat(IntStream.of(5, 4, 3), IntStream.of(1, 2)).toArray();
        System.out.println("concat 保留各自顺序: " + Arrays.toString(concatOrder));

        section("concat-null");
        try {
            IntStream.concat(IntStream.of(1), null);
        } catch (NullPointerException e) {
            System.out.println("concat(a, null): " + e.getClass().getSimpleName());
        }

        section("concat-close");
        final int[] closeCalls = {0};
        int concatSum;
        try (IntStream concatenated = IntStream.concat(
                IntStream.of(1, 2).onClose(() -> closeCalls[0]++),
                IntStream.of(3).onClose(() -> closeCalls[0] += 10))) {
            concatSum = concatenated.sum();
        }
        System.out.println("concat sum: " + concatSum + "，两端 close handler 累计: " + closeCalls[0]);

        section("count-basic");
        System.out.println("count: " + IntStream.of(10, 20, 30).count());

        section("count-empty");
        System.out.println("empty count: " + IntStream.empty().count());

        section("count-filter");
        long multiplesOfSeven = IntStream.rangeClosed(1, 100).filter(value -> value % 7 == 0).count();
        System.out.println("1..100 中 7 的倍数个数: " + multiplesOfSeven);

        section("count-range");
        System.out.println("range(0, 1000000).count(): " + IntStream.range(0, 1_000_000).count());

        section("distinct-basic");
        int[] distinctArray = IntStream.of(1, 2, 2, 3, 1, 3).distinct().toArray();
        System.out.println("distinct: " + Arrays.toString(distinctArray));

        section("distinct-order");
        int[] distinctOrder = IntStream.of(3, 1, 3, 2, 1, 2).distinct().toArray();
        System.out.println("保留首次出现顺序: " + Arrays.toString(distinctOrder));

        section("distinct-empty");
        System.out.println("empty distinct: " + Arrays.toString(IntStream.empty().distinct().toArray()));

        section("empty-basic");
        System.out.println("count: " + IntStream.empty().count() + "，toArray: "
                + Arrays.toString(IntStream.empty().toArray()));

        section("empty-summary");
        System.out.println("sum: " + IntStream.empty().sum() + "，average isPresent: "
                + IntStream.empty().average().isPresent());

        section("empty-optional");
        OptionalInt firstOfEmpty = IntStream.empty().findFirst();
        System.out.println("findFirst isPresent: " + firstOfEmpty.isPresent());

        section("empty-concat");
        System.out.println("concat(empty, empty): " + Arrays.toString(IntStream.concat(IntStream.empty(), IntStream.empty()).toArray()));

        section("filter-basic");
        int[] evens = IntStream.rangeClosed(1, 10).filter(value -> value % 2 == 0).toArray();
        System.out.println("filter 偶数: " + Arrays.toString(evens));

        section("filter-none");
        System.out.println("全部过滤掉: " + Arrays.toString(IntStream.of(1, 3, 5).filter(value -> value % 2 == 0).toArray()));

        section("filter-chain");
        int[] chained = IntStream.rangeClosed(1, 10)
                .filter(value -> value % 2 == 0)
                .filter(value -> value > 5)
                .toArray();
        System.out.println("两个 filter 串联: " + Arrays.toString(chained));

        section("filter-lazy");
        final int[] filterCalls = {0};
        IntStream lazy = IntStream.of(1, 2, 3).filter(value -> {
            filterCalls[0]++;
            return value > 1;
        });
        System.out.println("终端操作前 predicate 调用次数: " + filterCalls[0]);
        System.out.println("toArray: " + Arrays.toString(lazy.toArray()) + "，终端操作后调用次数: " + filterCalls[0]);

        section("filter-null");
        try {
            IntStream.of(1, 2).filter(null).toArray();
        } catch (Exception e) {
            System.out.println("filter(null): " + e.getClass().getName());
        }

        section("findAny-basic");
        OptionalInt any = IntStream.of(1, 2, 3).findAny();
        System.out.println("findAny isPresent: " + any.isPresent() + "，getAsInt: " + any.getAsInt());

        section("findAny-empty");
        System.out.println("empty findAny isPresent: " + IntStream.empty().findAny().isPresent());

        section("findAny-unique");
        OptionalInt unique = IntStream.rangeClosed(1, 100).parallel().filter(value -> value == 42).findAny();
        System.out.println("parallel 中唯一的匹配: " + unique.getAsInt());

        section("findAny-filter");
        OptionalInt greaterThanThree = IntStream.of(1, 2, 3, 4, 5).filter(value -> value > 3).findAny();
        System.out.println("findAny 找到的元素在 (3, 5] 内: " + (greaterThanThree.getAsInt() > 3 && greaterThanThree.getAsInt() <= 5));

        section("findFirst-basic");
        System.out.println("findFirst: " + IntStream.of(3, 1, 2).findFirst().getAsInt());

        section("findFirst-empty");
        OptionalInt firstEmpty = IntStream.empty().findFirst();
        System.out.println("empty isPresent: " + firstEmpty.isPresent() + "，orElse(-1): " + firstEmpty.orElse(-1));

        section("findFirst-filter");
        System.out.println("第一个偶数: " + IntStream.rangeClosed(1, 10).filter(value -> value % 2 == 0).findFirst().getAsInt());

        section("findFirst-sorted");
        System.out.println("sorted 后第一个: " + IntStream.of(3, 1, 2).sorted().findFirst().getAsInt());

        section("flatMap-basic");
        int[] flattened = IntStream.of(1, 2, 3).flatMap(value -> IntStream.of(value, value * 10)).toArray();
        System.out.println("flatMap: " + Arrays.toString(flattened));

        section("flatMap-empty");
        int[] flatEmpty = IntStream.of(1, 2, 3).flatMap(value -> IntStream.empty()).toArray();
        System.out.println("每个元素映射为空流: " + Arrays.toString(flatEmpty));

        section("flatMap-null");
        int[] flatNull = IntStream.of(1, 2, 3)
                .flatMap(value -> value == 2 ? null : IntStream.of(value * 100))
                .toArray();
        System.out.println("映射返回 null 视为空流: " + Arrays.toString(flatNull));

        section("flatMap-close");
        final int[] flatCloseCalls = {0};
        int[] flatClosed = IntStream.of(1, 2, 3)
                .flatMap(value -> IntStream.of(value, value * 10).onClose(() -> flatCloseCalls[0]++))
                .toArray();
        System.out.println("结果: " + Arrays.toString(flatClosed) + "，映射流的 close handler 调用次数: " + flatCloseCalls[0]);

        section("forEach-basic");
        IntStream.of(3, 1, 2).forEach(value -> System.out.println("forEach: " + value));

        section("forEach-accumulate");
        final int[] forEachSum = {0};
        IntStream.of(1, 2, 3, 4).forEach(value -> forEachSum[0] += value);
        System.out.println("forEach 累加结果: " + forEachSum[0]);

        section("forEach-empty");
        final int[] forEachEmptyCalls = {0};
        IntStream.empty().forEach(value -> forEachEmptyCalls[0]++);
        System.out.println("empty forEach 调用次数: " + forEachEmptyCalls[0]);

        section("forEachOrdered-basic");
        IntStream.of(3, 1, 2).forEachOrdered(value -> System.out.println("forEachOrdered: " + value));

        section("forEachOrdered-parallel");
        IntStream.range(1, 6).parallel().forEachOrdered(value -> System.out.println("parallel forEachOrdered: " + value));

        section("forEachOrdered-empty");
        final int[] orderedEmptyCalls = {0};
        IntStream.empty().forEachOrdered(value -> orderedEmptyCalls[0]++);
        System.out.println("empty forEachOrdered 调用次数: " + orderedEmptyCalls[0]);

        section("generate-constant");
        int[] sevens = IntStream.generate(() -> 7).limit(5).toArray();
        System.out.println("generate 常量: " + Arrays.toString(sevens));

        section("generate-sequence");
        final int[] counter = {0};
        final int[] supplierCalls = {0};
        int[] generated = IntStream.generate(() -> {
            supplierCalls[0]++;
            return counter[0] += 10;
        }).limit(4).toArray();
        System.out.println("generate 序列: " + Arrays.toString(generated) + "，supplier 调用次数: " + supplierCalls[0]);

        section("generate-null");
        try {
            IntStream.generate(null);
        } catch (NullPointerException e) {
            System.out.println("generate(null): " + e.getClass().getSimpleName());
        }

        section("iterate-times-two");
        int[] powers = IntStream.iterate(1, value -> value * 2).limit(6).toArray();
        System.out.println("iterate 倍增: " + Arrays.toString(powers));

        section("iterate-minus");
        int[] countdown = IntStream.iterate(10, value -> value - 3).limit(4).toArray();
        System.out.println("iterate 递减: " + Arrays.toString(countdown));

        section("iterate-seed-first");
        System.out.println("iterate 第一个元素就是 seed: " + IntStream.iterate(42, value -> value + 1).findFirst().getAsInt());

        section("iterate-null");
        try {
            IntStream.iterate(0, null);
        } catch (NullPointerException e) {
            System.out.println("iterate(0, null): " + e.getClass().getSimpleName());
        }

        section("iterator-next");
        PrimitiveIterator.OfInt iterator = IntStream.of(4, 5, 6).iterator();
        System.out.println("nextInt: " + iterator.nextInt());
        System.out.println("nextInt: " + iterator.nextInt());

        section("iterator-boxed-next");
        PrimitiveIterator.OfInt boxedIterator = IntStream.of(10, 20).iterator();
        Integer boxedNext = boxedIterator.next();
        System.out.println("next() -> " + boxedNext + "，类型: " + boxedNext.getClass().getSimpleName());

        section("iterator-forEachRemaining");
        PrimitiveIterator.OfInt remainingIterator = IntStream.of(1, 2, 3).iterator();
        remainingIterator.forEachRemaining((IntConsumer) value -> System.out.println("forEachRemaining: " + value));

        section("iterator-exhausted");
        PrimitiveIterator.OfInt exhausted = IntStream.of(7).iterator();
        System.out.println("nextInt: " + exhausted.nextInt());
        System.out.println("hasNext: " + exhausted.hasNext());
        try {
            exhausted.nextInt();
        } catch (NoSuchElementException e) {
            System.out.println("耗尽后 nextInt: " + e.getClass().getSimpleName());
        }

        section("iterator-empty");
        PrimitiveIterator.OfInt emptyIterator = IntStream.empty().iterator();
        System.out.println("empty hasNext: " + emptyIterator.hasNext() + "，isPresent: "
                + IntStream.empty().findAny().isPresent());

        section("class-pipeline");
        int oddSquareSum = IntStream.rangeClosed(1, 5)
                .filter(n -> n % 2 == 1)
                .map(n -> n * n)
                .sum();
        System.out.println("1..5 奇数平方和: " + oddSquareSum);

        section("class-boxing");
        int primitiveSum = IntStream.of(1, 2, 3, 4).sum();
        List<Integer> boxed = IntStream.of(1, 2, 3, 4).boxed().collect(Collectors.toList());
        System.out.println("原始 int 求和: " + primitiveSum + "，boxed 列表: " + boxed);

        section("class-intermediate-terminal");
        int[] pipeline = IntStream.of(5, 3, 8, 1, 9)
                .filter(n -> n > 2)
                .sorted()
                .limit(3)
                .toArray();
        System.out.println("filter -> sorted -> limit: " + Arrays.toString(pipeline));

        section("class-parallel");
        long evenCount = IntStream.range(0, 1000).parallel().filter(n -> n % 2 == 0).count();
        System.out.println("parallel count: " + evenCount);
    }
}
