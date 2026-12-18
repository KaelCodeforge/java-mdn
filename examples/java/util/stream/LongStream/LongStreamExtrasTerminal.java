// LongStream 的匹配、查找与转换：allMatch / anyMatch / asDoubleStream / average / boxed / collect / distinct / filter / findAny / findFirst / flatMap / forEach / forEachOrdered
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalLong;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class LongStreamExtrasTerminal {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("allMatch-basic");
        System.out.println("全偶 [2,4,6]：" + LongStream.of(2L, 4L, 6L).allMatch(n -> n % 2L == 0L));
        System.out.println("含奇数 [2,3,4]：" + LongStream.of(2L, 3L, 4L).allMatch(n -> n % 2L == 0L));
        System.out.println("空流 allMatch 恒为 true：" + LongStream.empty().allMatch(n -> false));
        System.out.println("全为正数：" + LongStream.rangeClosed(1L, 5L).allMatch(n -> n > 0L));

        section("anyMatch-basic");
        System.out.println("[1,2,3] 有大于 2 的：" + LongStream.of(1L, 2L, 3L).anyMatch(n -> n > 2L));
        System.out.println("[1,2,3] 有大于 5 的：" + LongStream.of(1L, 2L, 3L).anyMatch(n -> n > 5L));
        System.out.println("空流 anyMatch 恒为 false：" + LongStream.empty().anyMatch(n -> true));
        System.out.println("rangeClosed(1, 10) 有偶数：" + LongStream.rangeClosed(1L, 10L).anyMatch(n -> n % 2L == 0L));

        section("asDoubleStream-basic");
        DoubleStream doubles = LongStream.of(1L, 2L, 3L).asDoubleStream();
        System.out.println("转成 double 后求和：" + doubles.sum());
        System.out.println("转成 double 后平均：" + LongStream.of(1L, 2L, 3L).asDoubleStream().average().getAsDouble());
        double rounded = LongStream.of(Long.MAX_VALUE - 1L).asDoubleStream().findFirst().getAsDouble();
        System.out.println("Long.MAX_VALUE - 1 转 double 后 = " + rounded);
        System.out.println("再强转回 long 得到：" + ((long) rounded) + "，丢了精度：" + (((long) rounded) != Long.MAX_VALUE - 1L));

        section("average-basic");
        OptionalDouble avg = LongStream.of(1L, 2L, 3L, 4L).average();
        System.out.println("有值时 isPresent：" + avg.isPresent());
        System.out.println("平均值：" + avg.getAsDouble());
        OptionalDouble emptyAvg = LongStream.empty().average();
        System.out.println("空流 isPresent：" + emptyAvg.isPresent());
        System.out.println("空流 orElse(-1)：" + LongStream.empty().average().orElse(-1.0));
        System.out.println("也能得小数：" + LongStream.of(1L, 2L).average().getAsDouble());

        section("boxed-basic");
        List<Long> boxedList = LongStream.of(1L, 2L, 3L).boxed().collect(Collectors.toList());
        System.out.println("boxed 后收集成 List<Long>：" + boxedList);
        Stream<Long> boxedStream = LongStream.of(10L, 20L).boxed();
        System.out.println("元素类型：" + boxedStream.findFirst().get().getClass().getSimpleName());
        System.out.println("boxed 后求和：" + LongStream.of(5L, 6L, 7L).boxed().mapToLong(Long::longValue).sum());

        section("collect-basic");
        ArrayList<Long> list = LongStream.of(3L, 1L, 2L).collect(
                ArrayList::new,
                (acc, v) -> acc.add(v),
                (left, right) -> left.addAll(right));
        System.out.println("收集进 ArrayList：" + list);
        StringBuilder joined = LongStream.of(1L, 2L, 3L).collect(
                StringBuilder::new,
                (sb, v) -> sb.append(v).append(' '),
                StringBuilder::append);
        System.out.println("拼成字符串：[" + joined.toString().trim() + "]");
        System.out.println("收集后的 size：" + LongStream.rangeClosed(1L, 5L).collect(
                ArrayList::new,
                (acc, v) -> acc.add(v),
                (left, right) -> left.addAll(right)).size());

        section("distinct-basic");
        System.out.println("去重：" + LongStream.of(3L, 1L, 3L, 2L, 1L).distinct().boxed().collect(Collectors.toList()));
        System.out.println("去重后个数：" + LongStream.of(3L, 1L, 3L, 2L, 1L).distinct().count());
        System.out.println("保留首次出现的顺序：" + Arrays.toString(LongStream.of(5L, 5L, 4L, 5L, 4L, 6L).distinct().toArray()));
        System.out.println("全相同只留一个：" + LongStream.generate(() -> 8L).limit(10L).distinct().count());

        section("filter-basic");
        System.out.println("保留偶数：" + LongStream.rangeClosed(1L, 10L).filter(n -> n % 2L == 0L).boxed().collect(Collectors.toList()));
        System.out.println("连续 filter 取交集：" + LongStream.rangeClosed(1L, 20L).filter(n -> n % 2L == 0L).filter(n -> n % 3L == 0L).boxed().collect(Collectors.toList()));
        System.out.println("全部过滤掉：" + LongStream.rangeClosed(1L, 5L).filter(n -> n > 100L).count());

        section("findAny-basic");
        System.out.println("有元素时 isPresent：" + LongStream.of(5L, 6L, 7L).findAny().isPresent());
        OptionalLong any = LongStream.rangeClosed(1L, 100L).filter(n -> n * n == 49L).findAny();
        System.out.println("唯一命中时结果确定：" + any.getAsLong());
        System.out.println("空流 findAny：isPresent = " + LongStream.empty().findAny().isPresent());
        System.out.println("parallel 下同样命中 7：" + LongStream.rangeClosed(1L, 100L).parallel().filter(n -> n * n == 49L).findAny().getAsLong());

        section("findFirst-basic");
        System.out.println("首个元素：" + LongStream.of(10L, 20L, 30L).findFirst().getAsLong());
        OptionalLong first = LongStream.rangeClosed(1L, 100L).filter(n -> n % 17L == 0L).findFirst();
        System.out.println("首个 17 的倍数：" + first.getAsLong());
        System.out.println("空流 findFirst：isPresent = " + LongStream.empty().findFirst().isPresent());
        System.out.println("parallel 仍返回首个：" + LongStream.of(4L, 2L, 3L).parallel().findFirst().getAsLong());

        section("flatMap-basic");
        System.out.println("展开每个数及其 10 倍：" + LongStream.rangeClosed(1L, 3L).flatMap(n -> LongStream.of(n, n * 10L)).boxed().collect(Collectors.toList()));
        System.out.println("map 是一对一：" + LongStream.of(1L, 2L).map(n -> n * 10L).boxed().collect(Collectors.toList()));
        List<Long> withNull = LongStream.of(1L, 2L, 3L).flatMap(n -> n == 2L ? null : LongStream.of(n, -n)).boxed().collect(Collectors.toList());
        System.out.println("映射出 null 当作空流：" + withNull);

        section("forEach-basic");
        List<Long> visited = new ArrayList<>();
        LongStream.of(1L, 2L, 3L).forEach(v -> visited.add(v));
        System.out.println("forEach 访问到的元素：" + visited);
        long[] total = {0L};
        LongStream.rangeClosed(1L, 4L).forEach(v -> total[0] += v);
        System.out.println("forEach 累加 1..4 = " + total[0]);

        section("forEachOrdered-basic");
        List<Long> ordered = new ArrayList<>();
        LongStream.of(4L, 2L, 3L, 1L).forEachOrdered(v -> ordered.add(v));
        System.out.println("forEachOrdered 按源顺序：" + ordered);
        List<Long> parallelOrdered = new ArrayList<>();
        LongStream.of(4L, 2L, 3L, 1L).parallel().forEachOrdered(v -> parallelOrdered.add(v));
        System.out.println("parallel 下 forEachOrdered 仍按遇到顺序：" + parallelOrdered);
    }
}
