import java.util.Arrays;
import java.util.List;
import java.util.Spliterator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.IntSummaryStatistics;

// IntStream 的中间操作、规约与统计类成员示例
public class IntStreamJob24 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("limit-basic");
        System.out.println("range(0, 10).limit(3): " + Arrays.toString(IntStream.range(0, 10).limit(3).toArray()));
        System.out.println("limit 超过元素个数: " + Arrays.toString(IntStream.of(1, 2, 3).limit(10).toArray()));
        System.out.println("limit(0): " + Arrays.toString(IntStream.of(1, 2, 3).limit(0).toArray()));

        section("limit-infinite");
        System.out.println("无限流靠 limit 截断: " + Arrays.toString(IntStream.iterate(1, x -> x * 2).limit(6).toArray()));
        System.out.println("generate 造 5 个相同元素: " + Arrays.toString(IntStream.generate(() -> 7).limit(5).toArray()));

        section("limit-negative");
        try {
            IntStream.range(0, 5).limit(-1).count();
        } catch (IllegalArgumentException ex) {
            System.out.println("limit(-1) -> " + ex.getClass().getName());
            System.out.println("message: " + ex.getMessage());
        }

        section("map-basic");
        System.out.println("平方: " + Arrays.toString(IntStream.of(1, 2, 3, 4).map(x -> x * x).toArray()));
        System.out.println("取绝对值: " + Arrays.toString(IntStream.of(-2, 3, -5).map(Math::abs).toArray()));
        System.out.println("空流: " + Arrays.toString(IntStream.empty().map(x -> x + 1).toArray()));

        section("mapToDouble-basic");
        System.out.println("int 除以 2.0: " + Arrays.toString(IntStream.of(1, 2, 3).mapToDouble(x -> x / 2.0).toArray()));
        System.out.println("含负数: " + Arrays.toString(IntStream.of(-2, 0, 5).mapToDouble(x -> x * 0.5).toArray()));

        section("mapToLong-basic");
        System.out.println("乘十亿: " + Arrays.toString(IntStream.of(1, 2, 3).mapToLong(x -> x * 1_000_000_000L).toArray()));
        System.out.println("Integer.MAX_VALUE + 1 用 long 不溢出: " + Arrays.toString(IntStream.of(Integer.MAX_VALUE).mapToLong(x -> (long) x + 1).toArray()));

        section("mapToObj-basic");
        List<String> labels = IntStream.rangeClosed(1, 3).mapToObj(i -> "第" + i + "个").collect(Collectors.toList());
        System.out.println("拼标签: " + labels);
        System.out.println("装箱成 Integer: " + IntStream.of(1, 2, 3).mapToObj(Integer::valueOf).collect(Collectors.toList()));
        System.out.println("空流: " + IntStream.empty().mapToObj(i -> "x").collect(Collectors.toList()));

        section("max-basic");
        System.out.println("max(3, 1, 4, 1, 5): " + IntStream.of(3, 1, 4, 1, 5).max());
        System.out.println("getAsInt(): " + IntStream.of(3, 1, 4, 1, 5).max().getAsInt());
        System.out.println("空流 max(): " + IntStream.empty().max());
        System.out.println("只有负数: " + IntStream.of(-5, -2, -9).max().getAsInt());

        section("min-basic");
        System.out.println("min(3, 1, 4, 1, 5): " + IntStream.of(3, 1, 4, 1, 5).min());
        System.out.println("getAsInt(): " + IntStream.of(3, 1, 4, 1, 5).min().getAsInt());
        System.out.println("空流 min(): " + IntStream.empty().min());
        System.out.println("只有负数: " + IntStream.of(-5, -2, -9).min().getAsInt());

        section("noneMatch-basic");
        System.out.println("1..5 没有大于 10 的: " + IntStream.rangeClosed(1, 5).noneMatch(x -> x > 10));
        System.out.println("1..5 有大于 3 的，noneMatch 为: " + IntStream.rangeClosed(1, 5).noneMatch(x -> x > 3));
        System.out.println("空流: " + IntStream.empty().noneMatch(x -> true));

        section("noneMatch-short-circuit");
        int[] calls = {0};
        boolean none = IntStream.rangeClosed(1, 10).noneMatch(x -> {
            calls[0]++;
            return x == 3;
        });
        System.out.println("10 个数里遇到 3 就停，结果: " + none);
        System.out.println("谓词实际调用次数: " + calls[0]);

        section("of-basic");
        System.out.println("of(42): " + Arrays.toString(IntStream.of(42).toArray()));
        System.out.println("of(1, 2, 3): " + Arrays.toString(IntStream.of(1, 2, 3).toArray()));
        int[] arr = {7, 8, 9};
        System.out.println("of(数组): " + Arrays.toString(IntStream.of(arr).toArray()));
        System.out.println("of() 空流元素个数: " + IntStream.of().count());

        section("of-null");
        try {
            IntStream.of((int[]) null);
        } catch (NullPointerException ex) {
            System.out.println("of((int[]) null) -> " + ex.getClass().getName());
        }

        section("parallel-basic");
        IntStream seq = IntStream.rangeClosed(1, 100);
        System.out.println("seq.isParallel(): " + seq.isParallel());
        IntStream par = seq.parallel();
        System.out.println("par.isParallel(): " + par.isParallel());
        System.out.println("并行求和结果与串行一致: " + par.sum() + " / " + IntStream.rangeClosed(1, 100).sum());
        System.out.println("并行平方和: " + IntStream.rangeClosed(1, 10).parallel().map(x -> x * x).reduce(0, Integer::sum));

        section("peek-basic");
        StringBuilder seen = new StringBuilder();
        int peekSum = IntStream.of(1, 2, 3, 4)
                .filter(e -> e > 2)
                .peek(e -> seen.append("filtered=").append(e).append(' '))
                .map(e -> e * e)
                .peek(e -> seen.append("mapped=").append(e).append(' '))
                .sum();
        System.out.println("peek 依次看到: " + seen.toString().trim());
        System.out.println("sum: " + peekSum);

        section("peek-lazy");
        int[] peekCalls = {0};
        IntStream lazy = IntStream.of(1, 2, 3).peek(x -> peekCalls[0]++);
        System.out.println("还没有终端操作，peek 调用次数: " + peekCalls[0]);
        int total = lazy.sum();
        System.out.println("sum() 之后 peek 调用次数: " + peekCalls[0]);
        System.out.println("sum: " + total);

        section("range-basic");
        System.out.println("range(1, 5): " + Arrays.toString(IntStream.range(1, 5).toArray()));
        System.out.println("range(0, 3): " + Arrays.toString(IntStream.range(0, 3).toArray()));
        System.out.println("range(5, 5) 为空: " + Arrays.toString(IntStream.range(5, 5).toArray()));
        System.out.println("range(5, 1) 为空: " + Arrays.toString(IntStream.range(5, 1).toArray()));
        System.out.println("range(-2, 2): " + Arrays.toString(IntStream.range(-2, 2).toArray()));

        section("rangeClosed-basic");
        System.out.println("rangeClosed(1, 5): " + Arrays.toString(IntStream.rangeClosed(1, 5).toArray()));
        System.out.println("rangeClosed(5, 5) 只有一个元素: " + Arrays.toString(IntStream.rangeClosed(5, 5).toArray()));
        System.out.println("rangeClosed(5, 1) 为空: " + Arrays.toString(IntStream.rangeClosed(5, 1).toArray()));
        System.out.println("rangeClosed(-1, 1): " + Arrays.toString(IntStream.rangeClosed(-1, 1).toArray()));

        section("reduce-with-identity");
        System.out.println("求和 reduce(0, Integer::sum): " + IntStream.rangeClosed(1, 5).reduce(0, Integer::sum));
        System.out.println("求积 reduce(1, (a, b) -> a * b): " + IntStream.of(2, 3, 4).reduce(1, (a, b) -> a * b));
        System.out.println("最大值 reduce(Integer.MIN_VALUE, Integer::max): " + IntStream.of(-5, -2, -9).reduce(Integer.MIN_VALUE, Integer::max));
        System.out.println("空流直接得到 identity: " + IntStream.empty().reduce(42, Integer::sum));

        section("reduce-no-identity");
        System.out.println("求和 reduce(Integer::sum): " + IntStream.rangeClosed(1, 5).reduce(Integer::sum));
        System.out.println("最大值 reduce(Integer::max): " + IntStream.of(3, 1, 4, 1, 5).reduce(Integer::max));
        System.out.println("空流: " + IntStream.empty().reduce(Integer::sum));
        System.out.println("单元素流不调用 operation: " + IntStream.of(7).reduce((a, b) -> a + b));

        section("sequential-basic");
        IntStream parallelStream = IntStream.rangeClosed(1, 5).parallel();
        System.out.println("parallel().isParallel(): " + parallelStream.isParallel());
        IntStream sequentialStream = parallelStream.sequential();
        System.out.println("sequential().isParallel(): " + sequentialStream.isParallel());
        System.out.println("切换后结果不变: " + Arrays.toString(sequentialStream.toArray()));

        section("skip-basic");
        System.out.println("rangeClosed(1, 5).skip(2): " + Arrays.toString(IntStream.rangeClosed(1, 5).skip(2).toArray()));
        System.out.println("skip(0) 原样: " + Arrays.toString(IntStream.of(1, 2, 3).skip(0).toArray()));
        System.out.println("skip 超过长度得到空流: " + Arrays.toString(IntStream.of(1, 2, 3).skip(10).toArray()));
        System.out.println("skip 正好等于长度: " + IntStream.of(1, 2, 3).skip(3).count());

        section("skip-negative");
        try {
            IntStream.range(0, 5).skip(-1).count();
        } catch (IllegalArgumentException ex) {
            System.out.println("skip(-1) -> " + ex.getClass().getName());
            System.out.println("message: " + ex.getMessage());
        }

        section("sorted-basic");
        System.out.println("原顺序: " + Arrays.toString(IntStream.of(5, 1, 4, 2, 3).toArray()));
        System.out.println("sorted(): " + Arrays.toString(IntStream.of(5, 1, 4, 2, 3).sorted().toArray()));
        System.out.println("含负数: " + Arrays.toString(IntStream.of(-1, 3, -5, 0).sorted().toArray()));
        System.out.println("空流: " + Arrays.toString(IntStream.empty().sorted().toArray()));

        section("spliterator-basic");
        Spliterator.OfInt sp = IntStream.range(0, 3).spliterator();
        System.out.println("estimateSize(): " + sp.estimateSize());
        System.out.println("是否有序 ORDERED: " + sp.hasCharacteristics(Spliterator.ORDERED));
        int[] first = {-1};
        boolean advanced = sp.tryAdvance((int value) -> first[0] = value);
        System.out.println("tryAdvance: " + advanced + ", 取到 " + first[0]);
        StringBuilder rest = new StringBuilder();
        sp.forEachRemaining((int value) -> rest.append(value).append(' '));
        System.out.println("forEachRemaining: " + rest.toString().trim());
        System.out.println("消耗完后 estimateSize(): " + sp.estimateSize());

        section("sum-basic");
        System.out.println("1..100 求和: " + IntStream.rangeClosed(1, 100).sum());
        System.out.println("空流 sum(): " + IntStream.empty().sum());
        System.out.println("含负数: " + IntStream.of(-3, 10, -7).sum());

        section("sum-overflow");
        int wrapped = IntStream.of(Integer.MAX_VALUE, 1).sum();
        System.out.println("MAX_VALUE + 1 回绕成: " + wrapped);
        System.out.println("等于 Integer.MIN_VALUE: " + (wrapped == Integer.MIN_VALUE));

        section("summaryStatistics-basic");
        IntSummaryStatistics stats = IntStream.of(3, 1, 4, 1, 5).summaryStatistics();
        System.out.println("count: " + stats.getCount());
        System.out.println("sum: " + stats.getSum());
        System.out.println("min: " + stats.getMin());
        System.out.println("max: " + stats.getMax());
        System.out.println("average: " + stats.getAverage());

        section("summaryStatistics-empty");
        IntSummaryStatistics emptyStats = IntStream.empty().summaryStatistics();
        System.out.println("空流 count: " + emptyStats.getCount());
        System.out.println("空流 sum: " + emptyStats.getSum());
        System.out.println("空流 average: " + emptyStats.getAverage());
        System.out.println("空流 min: " + emptyStats.getMin());
        System.out.println("空流 max: " + emptyStats.getMax());

        section("toArray-basic");
        int[] arr1 = IntStream.of(3, 1, 2).toArray();
        System.out.println("toArray(): " + Arrays.toString(arr1));
        System.out.println("长度: " + arr1.length);
        System.out.println("空流: " + Arrays.toString(IntStream.empty().toArray()));
        int[] arr2 = IntStream.of(3, 1, 2).toArray();
        System.out.println("两次调用得到不同数组对象: " + (arr1 != arr2));
    }
}
