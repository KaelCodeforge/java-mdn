import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.OptionalDouble;
import java.util.Spliterator;
import java.util.function.DoubleConsumer;
import java.util.stream.DoubleStream;

// DoubleStream 后半成员示例：转换、极值、匹配、构建、遍历、规约与统计
public class DoubleStreamJob027 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("mapToInt-basic");
        System.out.println("截断取整: " + Arrays.toString(DoubleStream.of(1.9, -1.9, 2.1).mapToInt(d -> (int) d).toArray()));
        System.out.println("四舍五入: " + Arrays.toString(DoubleStream.of(1.4, 1.5, 2.6).mapToInt(d -> (int) Math.round(d)).toArray()));
        System.out.println("空流: " + Arrays.toString(DoubleStream.empty().mapToInt(d -> (int) d).toArray()));

        section("mapToLong-basic");
        System.out.println("乘十亿: " + Arrays.toString(DoubleStream.of(1.5, 2.5).mapToLong(d -> (long) (d * 1_000_000_000L)).toArray()));
        System.out.println("负数截断: " + Arrays.toString(DoubleStream.of(-1.9, 3.9).mapToLong(d -> (long) d).toArray()));
        System.out.println("空流: " + Arrays.toString(DoubleStream.empty().mapToLong(d -> (long) d).toArray()));

        section("mapToObj-basic");
        System.out.println("拼字符串: " + Arrays.toString(DoubleStream.of(1.5, 2.5).mapToObj(d -> "v=" + d).toArray()));
        System.out.println("装箱: " + Arrays.toString(DoubleStream.of(1.5, 2.5).mapToObj(Double::valueOf).toArray()));
        System.out.println("空流: " + Arrays.toString(DoubleStream.empty().mapToObj(d -> "x").toArray()));

        section("max-basic");
        System.out.println("max(1.5, -2.0, 3.25): " + DoubleStream.of(1.5, -2.0, 3.25).max());
        System.out.println("空流 max: " + DoubleStream.empty().max());
        OptionalDouble maxNan = DoubleStream.of(1.0, Double.NaN, 2.0).max();
        System.out.println("含 NaN 时结果为 NaN: " + Double.isNaN(maxNan.getAsDouble()));
        System.out.println("max(0.0, -0.0): " + DoubleStream.of(0.0, -0.0).max().getAsDouble());

        section("min-basic");
        System.out.println("min(1.5, -2.0, 3.25): " + DoubleStream.of(1.5, -2.0, 3.25).min());
        System.out.println("空流 min: " + DoubleStream.empty().min());
        OptionalDouble minNan = DoubleStream.of(1.0, Double.NaN, 2.0).min();
        System.out.println("含 NaN 时结果为 NaN: " + Double.isNaN(minNan.getAsDouble()));
        System.out.println("min(0.0, -0.0): " + DoubleStream.of(0.0, -0.0).min().getAsDouble());

        section("noneMatch-basic");
        System.out.println("都不大于 3: " + DoubleStream.of(1.0, 2.0, 3.0).noneMatch(d -> d > 3));
        System.out.println("有大于 2 的: " + DoubleStream.of(1.0, 2.0, 3.0).noneMatch(d -> d > 2));
        System.out.println("空流: " + DoubleStream.empty().noneMatch(d -> true));

        section("noneMatch-short-circuit");
        final int[] calls = {0};
        boolean result = DoubleStream.of(1.5, 5.0, 2.0, 6.0).noneMatch(d -> {
            calls[0]++;
            return d > 3;
        });
        System.out.println("短路结果: " + result + "，predicate 调用次数: " + calls[0]);

        section("of-basic");
        System.out.println("单个元素: " + Arrays.toString(DoubleStream.of(2.5).toArray()));
        System.out.println("数组元素: " + Arrays.toString(DoubleStream.of(new double[] {1.5, 2.5, 3.5}).toArray()));
        System.out.println("空数组: " + Arrays.toString(DoubleStream.of(new double[0]).toArray()));
        System.out.println("of 返回顺序流: " + !DoubleStream.of(1.0, 2.0).isParallel());

        section("parallel-basic");
        System.out.println("初始 isParallel: " + DoubleStream.of(1.0, 2.0).isParallel());
        DoubleStream parallel = DoubleStream.of(1.0, 2.0).parallel();
        System.out.println("parallel 后 isParallel: " + parallel.isParallel());
        System.out.println("parallel 求和: " + DoubleStream.of(1.0, 2.0, 3.0, 4.0).parallel().sum());

        section("peek-basic");
        StringBuilder seen = new StringBuilder();
        double total = DoubleStream.of(1.0, 2.0, 3.0).peek(d -> seen.append(d).append(' ')).sum();
        System.out.println("peek 记录: " + seen.toString().trim());
        System.out.println("sum: " + total);

        section("peek-lazy");
        StringBuilder lazy = new StringBuilder();
        DoubleStream.of(1.0, 2.0).peek(d -> lazy.append(d).append('-'));
        System.out.println("没有终止操作时 peek 不执行: [" + lazy + "]");
        DoubleStream.of(1.0, 2.0).peek(d -> lazy.append(d).append('-')).toArray();
        System.out.println("执行终止操作后: " + lazy);

        section("reduce-basic");
        System.out.println("带 identity 求和: " + DoubleStream.of(1.0, 2.0, 3.0).reduce(0.0, Double::sum));
        System.out.println("空流带 identity: " + DoubleStream.empty().reduce(10.0, Double::sum));
        System.out.println("无 identity 非空: " + DoubleStream.of(1.0, 2.0, 3.0).reduce(Double::sum));
        System.out.println("无 identity 空流: " + DoubleStream.empty().reduce(Double::sum));
        System.out.println("用 reduce 求最大值: " + DoubleStream.of(2.0, 7.0, 4.0).reduce(Double::max));

        section("sequential-basic");
        System.out.println("parallel().sequential() isParallel: " + DoubleStream.of(1.0, 2.0).parallel().sequential().isParallel());
        System.out.println("sequential 计算结果: " + Arrays.toString(DoubleStream.of(1.0, 2.0, 3.0).sequential().map(d -> d * 2).toArray()));
        System.out.println("新顺序流的 isParallel: " + DoubleStream.of(1.0).sequential().isParallel());

        section("skip-basic");
        System.out.println("跳过 2 个: " + Arrays.toString(DoubleStream.of(1.0, 2.0, 3.0, 4.0).skip(2).toArray()));
        System.out.println("跳过 0 个: " + Arrays.toString(DoubleStream.of(1.0, 2.0).skip(0).toArray()));
        System.out.println("跳过超过长度: " + Arrays.toString(DoubleStream.of(1.0, 2.0).skip(5).toArray()));

        section("skip-negative");
        try {
            DoubleStream.of(1.0, 2.0).skip(-1).sum();
        } catch (IllegalArgumentException e) {
            System.out.println("skip(-1): " + e.getClass().getSimpleName());
        }

        section("sorted-basic");
        System.out.println("升序: " + Arrays.toString(DoubleStream.of(3.5, 1.5, 2.5).sorted().toArray()));
        System.out.println("含 NaN 与 ±0.0: " + Arrays.toString(DoubleStream.of(Double.NaN, 1.0, -0.0, 0.0).sorted().toArray()));
        System.out.println("空流: " + Arrays.toString(DoubleStream.empty().sorted().toArray()));

        section("spliterator-basic");
        Spliterator.OfDouble spliterator = DoubleStream.of(1.5, 2.5, 3.5).spliterator();
        System.out.println("estimateSize: " + spliterator.estimateSize());
        System.out.println("按顺序遍历: " + spliterator.hasCharacteristics(Spliterator.ORDERED));
        StringBuilder elements = new StringBuilder();
        while (spliterator.tryAdvance((DoubleConsumer) d -> elements.append(d).append(' '))) {
            // 逐个取元素
        }
        System.out.println("遍历结果: " + elements.toString().trim());
        System.out.println("耗尽后 estimateSize: " + spliterator.estimateSize());

        section("sum-basic");
        System.out.println("1.5 + 2.5 + 3.0: " + DoubleStream.of(1.5, 2.5, 3.0).sum());
        System.out.println("空流 sum: " + DoubleStream.empty().sum());
        double nanSum = DoubleStream.of(1.0, Double.NaN, 2.0).sum();
        System.out.println("含 NaN 时 isNaN: " + Double.isNaN(nanSum));
        System.out.println("含无穷: " + DoubleStream.of(1.0, Double.POSITIVE_INFINITY).sum());

        section("summaryStatistics-basic");
        DoubleSummaryStatistics stats = DoubleStream.of(1.5, 2.5, 3.0, 4.0).summaryStatistics();
        System.out.println("count: " + stats.getCount());
        System.out.println("sum: " + stats.getSum());
        System.out.println("min: " + stats.getMin());
        System.out.println("max: " + stats.getMax());
        System.out.println("average: " + stats.getAverage());

        section("summaryStatistics-empty");
        DoubleSummaryStatistics empty = DoubleStream.empty().summaryStatistics();
        System.out.println("空流 count: " + empty.getCount() + ", sum: " + empty.getSum() + ", average: " + empty.getAverage());
        System.out.println("空流 min/max: " + empty.getMin() + " / " + empty.getMax());

        section("toArray-basic");
        double[] array = DoubleStream.of(1.5, 2.5).toArray();
        System.out.println("toArray: " + Arrays.toString(array));
        array[0] = 9.0;
        System.out.println("修改返回数组: " + Arrays.toString(array));
        System.out.println("空流长度: " + DoubleStream.empty().toArray().length);
    }
}
