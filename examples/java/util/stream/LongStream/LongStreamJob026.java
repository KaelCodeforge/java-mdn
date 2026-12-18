import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.LongSummaryStatistics;
import java.util.Spliterator;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

// LongStream 的映射、匹配、范围工厂、规约与统计等成员示例
public class LongStreamJob026 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("map-basic");
        System.out.println("平方: " + Arrays.toString(LongStream.of(1, 2, 3, 4).map(x -> x * x).toArray()));
        System.out.println("取绝对值: " + Arrays.toString(LongStream.of(-3, 4, -5).map(Math::abs).toArray()));
        System.out.println("空流: " + Arrays.toString(LongStream.empty().map(x -> x + 1).toArray()));

        section("mapToDouble-basic");
        System.out.println("除以 2: " + Arrays.toString(LongStream.of(1, 2, 3).mapToDouble(x -> x / 2.0).toArray()));
        System.out.println("空流: " + Arrays.toString(LongStream.empty().mapToDouble(x -> x).toArray()));

        section("mapToInt-basic");
        System.out.println("强转成 int: " + Arrays.toString(LongStream.of(1, 2, 3).mapToInt(x -> (int) x).toArray()));
        System.out.println("截断高位: " + Arrays.toString(LongStream.of(0x1_0000_0001L).mapToInt(x -> (int) x).toArray()));

        section("mapToObj-basic");
        System.out.println("拼标签: " + LongStream.of(1, 2, 3).mapToObj(i -> "第" + i + "项").collect(Collectors.toList()));
        System.out.println("装箱成 Long: " + LongStream.of(1, 2).mapToObj(Long::valueOf).collect(Collectors.toList()));
        System.out.println("空流: " + LongStream.empty().mapToObj(i -> "x").collect(Collectors.toList()));

        section("max-basic");
        System.out.println("max: " + LongStream.of(3, 1, 4, 1, 5).max());
        System.out.println("getAsLong: " + LongStream.of(3, 1, 4, 1, 5).max().getAsLong());
        System.out.println("空流: " + LongStream.empty().max());
        System.out.println("只有负数: " + LongStream.of(-5, -2, -9).max().getAsLong());

        section("min-basic");
        System.out.println("min: " + LongStream.of(3, 1, 4, 1, 5).min());
        System.out.println("getAsLong: " + LongStream.of(3, 1, 4, 1, 5).min().getAsLong());
        System.out.println("空流: " + LongStream.empty().min());
        System.out.println("只有负数: " + LongStream.of(-5, -2, -9).min().getAsLong());

        section("noneMatch-basic");
        System.out.println("都不大于 10: " + LongStream.of(1, 2, 3).noneMatch(x -> x > 10));
        System.out.println("有元素大于 2: " + LongStream.of(1, 2, 3).noneMatch(x -> x > 2));
        System.out.println("空流: " + LongStream.empty().noneMatch(x -> true));
        int[] calls = {0};
        boolean result = LongStream.of(1, 2, 3, 4).noneMatch(x -> {
            calls[0]++;
            return x > 2;
        });
        System.out.println("短路返回: " + result);
        System.out.println("谓词调用次数: " + calls[0]);

        section("of-basic");
        System.out.println("单个元素: " + Arrays.toString(LongStream.of(42L).toArray()));
        System.out.println("多个元素: " + Arrays.toString(LongStream.of(1L, 2L, 3L).toArray()));
        System.out.println("传数组: " + Arrays.toString(LongStream.of(new long[]{7L, 8L}).toArray()));
        System.out.println("不传参数的长度: " + LongStream.of().toArray().length);

        section("of-null");
        try {
            LongStream.of((long[]) null);
        } catch (NullPointerException ex) {
            System.out.println("of((long[]) null) -> " + ex.getClass().getSimpleName());
        }

        section("parallel-basic");
        LongStream parallelStream = LongStream.range(1, 6).parallel();
        System.out.println("parallel 后 isParallel: " + parallelStream.isParallel());
        System.out.println("并行求和: " + parallelStream.sum());
        System.out.println("再 sequential 后 isParallel: " + LongStream.range(1, 6).parallel().sequential().isParallel());
        System.out.println("默认是顺序流: " + LongStream.range(1, 6).isParallel());

        section("peek-basic");
        List<Long> peeked = new ArrayList<Long>();
        long total = LongStream.of(1, 2, 3, 4)
                .filter(e -> e > 2)
                .peek(e -> peeked.add(e))
                .map(e -> e * e)
                .sum();
        System.out.println("sum: " + total);
        System.out.println("peek 看到: " + peeked);
        List<Long> lazy = new ArrayList<Long>();
        LongStream.of(1, 2, 3).peek(e -> lazy.add(e));
        System.out.println("没有终结操作时 peek 执行次数: " + lazy.size());

        section("range-basic");
        System.out.println("range(1, 5): " + Arrays.toString(LongStream.range(1, 5).toArray()));
        System.out.println("range(-2, 2): " + Arrays.toString(LongStream.range(-2, 2).toArray()));
        System.out.println("起点等于终点: " + Arrays.toString(LongStream.range(5, 5).toArray()));
        System.out.println("起点大于终点: " + Arrays.toString(LongStream.range(5, 1).toArray()));
        System.out.println("只差 1: " + Arrays.toString(LongStream.range(3, 4).toArray()));

        section("rangeClosed-basic");
        System.out.println("rangeClosed(1, 5): " + Arrays.toString(LongStream.rangeClosed(1, 5).toArray()));
        System.out.println("起点等于终点: " + Arrays.toString(LongStream.rangeClosed(5, 5).toArray()));
        System.out.println("起点大于终点: " + Arrays.toString(LongStream.rangeClosed(5, 1).toArray()));
        System.out.println("负数: " + Arrays.toString(LongStream.rangeClosed(-1, 1).toArray()));

        section("reduce-optional");
        System.out.println("求和: " + LongStream.of(1, 2, 3, 4).reduce(Long::sum));
        System.out.println("求最大值: " + LongStream.of(3, 9, 2).reduce((a, b) -> a > b ? a : b));
        System.out.println("空流: " + LongStream.empty().reduce(Long::sum));

        section("reduce-identity");
        System.out.println("identity 0 求和: " + LongStream.of(1, 2, 3, 4).reduce(0L, Long::sum));
        System.out.println("identity 1 求积: " + LongStream.of(1, 2, 3, 4).reduce(1L, (a, b) -> a * b));
        System.out.println("空流返回 identity: " + LongStream.empty().reduce(42L, Long::sum));
        System.out.println("非单位元当起点: " + LongStream.of(1, 2).reduce(100L, Long::sum));

        section("sequential-basic");
        LongStream parallelAgain = LongStream.range(1, 6).parallel();
        System.out.println("parallel 时 isParallel: " + parallelAgain.isParallel());
        System.out.println("sequential 后 isParallel: " + parallelAgain.sequential().isParallel());
        System.out.println("顺序求和: " + LongStream.range(1, 6).parallel().sequential().sum());
        System.out.println("原本就是顺序流: " + LongStream.of(1, 2, 3).sequential().isParallel());

        section("skip-basic");
        System.out.println("skip(2): " + Arrays.toString(LongStream.range(1, 6).skip(2).toArray()));
        System.out.println("skip(0): " + Arrays.toString(LongStream.range(1, 4).skip(0).toArray()));
        System.out.println("skip 超过元素个数: " + Arrays.toString(LongStream.range(1, 4).skip(5).toArray()));
        System.out.println("skip 刚好取完: " + Arrays.toString(LongStream.range(1, 4).skip(3).toArray()));

        section("skip-negative");
        try {
            LongStream.range(1, 4).skip(-1).toArray();
        } catch (IllegalArgumentException ex) {
            System.out.println("skip(-1) -> " + ex.getClass().getName());
            System.out.println("message: " + ex.getMessage());
        }

        section("sorted-basic");
        System.out.println("升序: " + Arrays.toString(LongStream.of(3, -1, 4, 1, -5).sorted().toArray()));
        System.out.println("已有序: " + Arrays.toString(LongStream.of(1, 2, 3).sorted().toArray()));
        System.out.println("空流长度: " + LongStream.empty().sorted().toArray().length);
        System.out.println("重复元素保留: " + Arrays.toString(LongStream.of(2, 1, 2, 1).sorted().toArray()));

        section("spliterator-basic");
        Spliterator.OfLong spliterator = LongStream.of(10, 20, 30).spliterator();
        System.out.println("estimateSize: " + spliterator.estimateSize());
        System.out.println("ORDERED: " + spliterator.hasCharacteristics(Spliterator.ORDERED));
        System.out.println("NONNULL: " + spliterator.hasCharacteristics(Spliterator.NONNULL));
        List<Long> visited = new ArrayList<Long>();
        spliterator.forEachRemaining((long v) -> visited.add(v));
        System.out.println("遍历结果: " + visited);
        Spliterator.OfLong next = LongStream.range(1, 5).spliterator();
        List<Long> taken = new ArrayList<Long>();
        boolean advanced = next.tryAdvance((long v) -> taken.add(v));
        System.out.println("tryAdvance 返回: " + advanced);
        System.out.println("取出的元素: " + taken);
        System.out.println("剩余 estimateSize: " + next.estimateSize());

        section("sum-basic");
        System.out.println("1+2+3: " + LongStream.of(1, 2, 3).sum());
        System.out.println("空流: " + LongStream.empty().sum());
        System.out.println("含负数: " + LongStream.of(-3, 5, -2).sum());
        System.out.println("溢出回绕: " + LongStream.of(Long.MAX_VALUE, 1L).sum());

        section("summaryStatistics-basic");
        LongSummaryStatistics stats = LongStream.of(3, 1, 4, 1, 5).summaryStatistics();
        System.out.println("count: " + stats.getCount());
        System.out.println("sum: " + stats.getSum());
        System.out.println("min: " + stats.getMin());
        System.out.println("max: " + stats.getMax());
        System.out.println("average: " + stats.getAverage());
        LongSummaryStatistics emptyStats = LongStream.empty().summaryStatistics();
        System.out.println("空流 count: " + emptyStats.getCount());
        System.out.println("空流 sum: " + emptyStats.getSum());
        System.out.println("空流 min: " + emptyStats.getMin());
        System.out.println("空流 max: " + emptyStats.getMax());
        System.out.println("空流 average: " + emptyStats.getAverage());

        section("toArray-basic");
        long[] array = LongStream.of(3, 1, 2).toArray();
        System.out.println("内容: " + Arrays.toString(array));
        System.out.println("数组长度: " + array.length);
        System.out.println("数组类型: " + array.getClass().getName());
        System.out.println("空流长度: " + LongStream.empty().toArray().length);
    }
}
