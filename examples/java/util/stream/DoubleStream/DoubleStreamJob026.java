import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PrimitiveIterator;
import java.util.StringJoiner;
import java.util.function.BiConsumer;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;

// DoubleStream 的匹配、统计、工厂、Builder 与中间/终结操作示例
public class DoubleStreamJob026 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("allMatch-basic");
        System.out.println("全都为正: " + DoubleStream.of(1.5, 2.5, 3.5).allMatch(x -> x > 0));
        System.out.println("含负数: " + DoubleStream.of(1.5, -2.5).allMatch(x -> x > 0));
        System.out.println("空流: " + DoubleStream.empty().allMatch(x -> false));
        int[] allCalls = {0};
        boolean allResult = DoubleStream.of(1.5, -2.5, 3.5).allMatch(x -> {
            allCalls[0]++;
            return x > 0;
        });
        System.out.println("短路返回: " + allResult);
        System.out.println("谓词调用次数: " + allCalls[0]);

        section("anyMatch-basic");
        System.out.println("有大于 2 的: " + DoubleStream.of(1.5, 2.5, 3.5).anyMatch(x -> x > 2));
        System.out.println("没有大于 10 的: " + DoubleStream.of(1.5, 2.5, 3.5).anyMatch(x -> x > 10));
        System.out.println("空流: " + DoubleStream.empty().anyMatch(x -> true));
        int[] anyCalls = {0};
        boolean anyResult = DoubleStream.of(1.5, 2.5, 3.5).anyMatch(x -> {
            anyCalls[0]++;
            return x > 1;
        });
        System.out.println("短路返回: " + anyResult);
        System.out.println("谓词调用次数: " + anyCalls[0]);

        section("average-basic");
        System.out.println("average(1.0,2.0,3.0,4.0): " + DoubleStream.of(1.0, 2.0, 3.0, 4.0).average());
        System.out.println("getAsDouble: " + DoubleStream.of(1.0, 2.0, 3.0, 4.0).average().getAsDouble());
        System.out.println("空流: " + DoubleStream.empty().average());
        System.out.println("含 NaN: " + DoubleStream.of(1.0, Double.NaN, 3.0).average());
        System.out.println("含无穷: " + DoubleStream.of(1.0, Double.POSITIVE_INFINITY).average());

        section("boxed-basic");
        List<Double> boxed = DoubleStream.of(1.5, 2.5, 3.5).boxed().collect(Collectors.toList());
        System.out.println("boxed: " + boxed);
        System.out.println("元素类型: " + boxed.get(0).getClass().getSimpleName());
        System.out.println("空流: " + DoubleStream.empty().boxed().collect(Collectors.toList()));

        section("builder-basic");
        DoubleStream.Builder builder = DoubleStream.builder();
        builder.add(1.5).add(2.5);
        builder.accept(3.5);
        DoubleStream built = builder.build();
        System.out.println("build 结果: " + Arrays.toString(built.toArray()));
        System.out.println("builder 是接口实例: " + (builder instanceof DoubleStream.Builder));

        section("builder-built-state");
        DoubleStream.Builder used = DoubleStream.builder();
        used.add(1.0);
        used.build();
        try {
            used.add(2.0);
        } catch (IllegalStateException ex) {
            System.out.println("build 后再 add -> " + ex.getClass().getSimpleName());
            System.out.println("message: " + ex.getMessage());
        }
        try {
            used.accept(3.0);
        } catch (IllegalStateException ex) {
            System.out.println("build 后再 accept -> " + ex.getClass().getSimpleName());
        }

        section("collect-basic");
        Supplier<List<Double>> supplier = ArrayList::new;
        ObjDoubleConsumer<List<Double>> accumulator = (list, d) -> list.add(d);
        BiConsumer<List<Double>, List<Double>> combiner = (left, right) -> left.addAll(right);
        List<Double> collected = DoubleStream.of(1.5, 2.5, 3.5).collect(supplier, accumulator, combiner);
        System.out.println("顺序收集: " + collected);
        List<Double> parallelCollected = DoubleStream.of(1.0, 2.0, 3.0, 4.0).parallel().collect(supplier, accumulator, combiner);
        System.out.println("并行收集: " + parallelCollected);
        List<Double> joined = new ArrayList<Double>();
        combiner.accept(joined, Arrays.asList(1.5, 2.5));
        System.out.println("手动合并: " + joined);

        section("concat-basic");
        System.out.println("拼接: " + Arrays.toString(DoubleStream.concat(DoubleStream.of(1.5, 2.5), DoubleStream.of(3.5)).toArray()));
        System.out.println("左边为空: " + Arrays.toString(DoubleStream.concat(DoubleStream.empty(), DoubleStream.of(4.5)).toArray()));
        System.out.println("两边都为空长度: " + DoubleStream.concat(DoubleStream.empty(), DoubleStream.empty()).toArray().length);
        DoubleStream mixed = DoubleStream.concat(DoubleStream.of(1.0).parallel(), DoubleStream.of(2.0));
        System.out.println("任一边并行则并行: " + mixed.isParallel());

        section("concat-null");
        try {
            DoubleStream.concat(null, DoubleStream.of(1.0));
        } catch (NullPointerException ex) {
            System.out.println("concat(null, stream) -> " + ex.getClass().getSimpleName());
        }
        try {
            DoubleStream.concat(DoubleStream.of(1.0), null);
        } catch (NullPointerException ex) {
            System.out.println("concat(stream, null) -> " + ex.getClass().getSimpleName());
        }

        section("count-basic");
        System.out.println("count: " + DoubleStream.of(1.5, 2.5, 3.5).count());
        System.out.println("空流: " + DoubleStream.empty().count());
        System.out.println("filter 后: " + DoubleStream.of(1.5, 2.5, 3.5).filter(x -> x > 2).count());

        section("distinct-basic");
        System.out.println("去重: " + Arrays.toString(DoubleStream.of(1.5, 2.5, 1.5, 3.5, 2.5).distinct().toArray()));
        System.out.println("NaN 只留一个: " + Arrays.toString(DoubleStream.of(Double.NaN, 1.0, Double.NaN).distinct().toArray()));
        System.out.println("0.0 与 -0.0 都保留: " + Arrays.toString(DoubleStream.of(-0.0, 0.0, 0.0, -0.0).distinct().toArray()));
        System.out.println("保持首次出现顺序: " + Arrays.toString(DoubleStream.of(3.5, 1.5, 3.5, 2.5).distinct().toArray()));

        section("empty-basic");
        DoubleStream empty = DoubleStream.empty();
        System.out.println("count: " + empty.count());
        System.out.println("toArray 长度: " + DoubleStream.empty().toArray().length);
        System.out.println("sum: " + DoubleStream.empty().sum());
        System.out.println("average: " + DoubleStream.empty().average());
        System.out.println("findFirst: " + DoubleStream.empty().findFirst());

        section("filter-basic");
        System.out.println("保留大于 2 的: " + Arrays.toString(DoubleStream.of(1.5, 2.5, -3.5, 4.0).filter(x -> x > 2).toArray()));
        System.out.println("过滤掉 NaN: " + Arrays.toString(DoubleStream.of(1.5, Double.NaN, 2.5).filter(x -> !Double.isNaN(x)).toArray()));
        System.out.println("全部过滤掉长度: " + DoubleStream.of(1.0, 2.0).filter(x -> x > 5).toArray().length);
        System.out.println("空流: " + Arrays.toString(DoubleStream.empty().filter(x -> true).toArray()));

        section("findAny-basic");
        System.out.println("顺序流的 findAny: " + DoubleStream.of(1.5, 2.5, 3.5).findAny());
        System.out.println("带过滤: " + DoubleStream.of(1.5, 2.5, 3.5).filter(x -> x > 2).findAny());
        System.out.println("空流: " + DoubleStream.empty().findAny());
        System.out.println("filter 后为空: " + DoubleStream.of(1.5, 2.5).filter(x -> x > 10).findAny());

        section("findFirst-basic");
        System.out.println("首个: " + DoubleStream.of(1.5, 2.5, 3.5).findFirst());
        System.out.println("首个满足条件的: " + DoubleStream.of(1.5, 2.5, 3.5).filter(x -> x > 2).findFirst());
        System.out.println("空流: " + DoubleStream.empty().findFirst());
        System.out.println("filter 后为空: " + DoubleStream.of(1.5).filter(x -> x > 9).findFirst());

        section("flatMap-basic");
        System.out.println("展开: " + Arrays.toString(DoubleStream.of(1.0, 2.0, 3.0).flatMap(x -> DoubleStream.of(x, -x)).toArray()));
        System.out.println("返回 null 当作空流: " + Arrays.toString(DoubleStream.of(1.0, 2.0, 3.0).flatMap(x -> x == 2.0 ? null : DoubleStream.of(x * 10)).toArray()));
        System.out.println("映射为空流: " + Arrays.toString(DoubleStream.of(1.0, 2.0).flatMap(x -> DoubleStream.empty()).toArray()));
        System.out.println("空流: " + Arrays.toString(DoubleStream.empty().flatMap(x -> DoubleStream.of(x, x)).toArray()));

        section("forEach-basic");
        List<Double> visited = new ArrayList<Double>();
        DoubleStream.of(1.5, 2.5, 3.5).forEach(visited::add);
        System.out.println("顺序流: " + visited);
        StringJoiner joiner = new StringJoiner(", ");
        DoubleStream.of(1.0, 2.0).forEach(x -> joiner.add(String.valueOf(x)));
        System.out.println("拼接: " + joiner);

        section("forEachOrdered-basic");
        StringBuffer order = new StringBuffer();
        DoubleStream.of(1.0, 2.0, 3.0, 4.0).parallel().forEachOrdered(x -> order.append(x).append(" "));
        System.out.println("并行 forEachOrdered: " + order.toString().trim());
        List<Double> ordered = new ArrayList<Double>();
        DoubleStream.of(1.5, 2.5).forEachOrdered(ordered::add);
        System.out.println("顺序流: " + ordered);

        section("generate-basic");
        System.out.println("常量: " + Arrays.toString(DoubleStream.generate(() -> 1.5).limit(3).toArray()));
        long[] state = {1};
        System.out.println("状态递推: " + Arrays.toString(DoubleStream.generate(() -> state[0]++).limit(4).toArray()));

        section("generate-null");
        try {
            DoubleStream.generate(null);
        } catch (NullPointerException ex) {
            System.out.println("generate(null) -> " + ex.getClass().getSimpleName());
        }

        section("iterate-basic");
        System.out.println("翻倍: " + Arrays.toString(DoubleStream.iterate(1.0, x -> x * 2).limit(5).toArray()));
        System.out.println("递减: " + Arrays.toString(DoubleStream.iterate(1.0, x -> x / 2).limit(4).toArray()));
        System.out.println("第一个元素是 seed: " + DoubleStream.iterate(7.5, x -> x + 1).findFirst().getAsDouble());

        section("iterate-null");
        try {
            DoubleStream.iterate(1.0, null);
        } catch (NullPointerException ex) {
            System.out.println("iterate(1.0, null) -> " + ex.getClass().getSimpleName());
        }

        section("iterator-basic");
        PrimitiveIterator.OfDouble it = DoubleStream.of(1.5, 2.5, 3.5).iterator();
        while (it.hasNext()) {
            System.out.println("下一个: " + it.nextDouble());
        }
        PrimitiveIterator.OfDouble it2 = DoubleStream.of(1.5, 2.5).iterator();
        System.out.println("next: " + it2.next());
        System.out.println("还有下一个: " + it2.hasNext());

        section("limit-basic");
        System.out.println("limit(3): " + Arrays.toString(DoubleStream.iterate(1.0, x -> x + 1).limit(3).toArray()));
        System.out.println("limit 超过元素个数: " + Arrays.toString(DoubleStream.of(1.5, 2.5).limit(5).toArray()));
        System.out.println("limit(0): " + Arrays.toString(DoubleStream.of(1.5, 2.5).limit(0).toArray()));

        section("limit-negative");
        try {
            DoubleStream.of(1.5).limit(-1).toArray();
        } catch (IllegalArgumentException ex) {
            System.out.println("limit(-1) -> " + ex.getClass().getName());
            System.out.println("message: " + ex.getMessage());
        }

        section("map-basic");
        System.out.println("翻倍: " + Arrays.toString(DoubleStream.of(1.5, 2.5, 3.5).map(x -> x * 2).toArray()));
        System.out.println("平方: " + Arrays.toString(DoubleStream.of(-2.0, 3.0).map(x -> x * x).toArray()));
        System.out.println("空流: " + Arrays.toString(DoubleStream.empty().map(x -> x + 1).toArray()));

        section("class-pipeline-basic");
        double sum = DoubleStream.of(1.5, 2.5, 3.5, 4.5)
                .filter(w -> w > 2.0)
                .map(w -> w * 2)
                .sum();
        System.out.println("过滤后翻倍求和: " + sum);
        System.out.println("元素个数: " + DoubleStream.of(1.5, 2.5, 3.5).count());
        System.out.println("stream().parallel() 后 isParallel: " + DoubleStream.of(1.5, 2.5).parallel().isParallel());
    }
}
