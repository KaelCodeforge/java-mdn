// LongStream 的创建与有界操作：builder / empty / concat / generate / iterate / limit / count / iterator
import java.util.Arrays;
import java.util.List;
import java.util.PrimitiveIterator;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

public class LongStreamExtrasCore {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("class-overview");
        long total = LongStream.of(10L, 20L, 30L, 40L)
                .filter(weight -> weight >= 20L)
                .map(weight -> weight * 2L)
                .sum();
        System.out.println("筛选后翻倍求和 = " + total);
        System.out.println("range(1, 5) 的元素 = " + Arrays.toString(LongStream.range(1L, 5L).toArray()));
        System.out.println("rangeClosed(1, 5) 的元素 = " + Arrays.toString(LongStream.rangeClosed(1L, 5L).toArray()));

        section("Builder-basic");
        LongStream.Builder builder = LongStream.builder();
        builder.add(1L).add(2L);
        builder.accept(3L);
        LongStream built = builder.build();
        System.out.println("build() 得到的流：" + built.boxed().collect(Collectors.toList()));
        try {
            builder.add(4L);
        } catch (IllegalStateException e) {
            System.out.println("build() 之后再 add 抛：" + e.getClass().getSimpleName());
        }
        try {
            builder.build();
        } catch (IllegalStateException e) {
            System.out.println("build() 之后再 build 抛：" + e.getClass().getSimpleName());
        }

        section("builder-basic");
        LongStream.Builder streamBuilder = LongStream.builder();
        LongStream fromBuilder = streamBuilder.add(10L).add(20L).add(30L).build();
        System.out.println("builder() 建的流：" + fromBuilder.boxed().collect(Collectors.toList()));
        System.out.println("什么都不加直接 build 的 count：" + LongStream.builder().build().count());

        section("concat-basic");
        LongStream first = LongStream.of(1L, 2L);
        LongStream second = LongStream.of(3L, 4L, 5L);
        System.out.println("concat(first, second)：" + LongStream.concat(first, second).boxed().collect(Collectors.toList()));
        System.out.println("与空流拼接：" + LongStream.concat(LongStream.empty(), LongStream.of(7L)).boxed().collect(Collectors.toList()));
        try {
            LongStream.concat(null, LongStream.of(1L));
        } catch (NullPointerException e) {
            System.out.println("任一参数为 null 抛：NullPointerException");
        }

        section("empty-basic");
        System.out.println("count = " + LongStream.empty().count());
        System.out.println("toArray 长度 = " + LongStream.empty().toArray().length);
        System.out.println("sum = " + LongStream.empty().sum());
        System.out.println("average().isPresent() = " + LongStream.empty().average().isPresent());
        System.out.println("min().isPresent() = " + LongStream.empty().min().isPresent());

        section("generate-basic");
        long[] state = {0L};
        List<Long> generated = LongStream.generate(() -> ++state[0]).limit(5L).boxed().collect(Collectors.toList());
        System.out.println("generate 计数前 5 个：" + generated);
        System.out.println("generate 常量 3 个求和：" + LongStream.generate(() -> 7L).limit(3L).sum());
        try {
            LongStream.generate(null);
        } catch (NullPointerException e) {
            System.out.println("supplier 为 null 抛：NullPointerException");
        }

        section("iterate-basic");
        List<Long> powers = LongStream.iterate(1L, n -> n * 2L).limit(6L).boxed().collect(Collectors.toList());
        System.out.println("iterate 1 -> n*2 前 6 项：" + powers);
        List<Long> countdown = LongStream.iterate(10L, n -> n - 3L).limit(4L).boxed().collect(Collectors.toList());
        System.out.println("iterate 10 -> n-3 前 4 项：" + countdown);
        try {
            LongStream.iterate(1L, null);
        } catch (NullPointerException e) {
            System.out.println("function 为 null 抛：NullPointerException");
        }

        section("limit-basic");
        System.out.println("rangeClosed(1, 10).limit(3)：" + LongStream.rangeClosed(1L, 10L).limit(3L).boxed().collect(Collectors.toList()));
        System.out.println("不足 5 个时原样保留：" + LongStream.of(1L, 2L).limit(5L).boxed().collect(Collectors.toList()));
        System.out.println("limit(0) 的 count：" + LongStream.rangeClosed(1L, 10L).limit(0L).count());
        System.out.println("无限流截断：" + LongStream.iterate(1L, n -> n + 1L).limit(4L).boxed().collect(Collectors.toList()));
        try {
            LongStream.of(1L, 2L, 3L).limit(-1L);
        } catch (IllegalArgumentException e) {
            System.out.println("负数 limit 抛：IllegalArgumentException，消息 " + e.getMessage());
        }

        section("count-basic");
        System.out.println("of(1, 2, 3).count() = " + LongStream.of(1L, 2L, 3L).count());
        System.out.println("rangeClosed(1, 100).count() = " + LongStream.rangeClosed(1L, 100L).count());
        System.out.println("empty().count() = " + LongStream.empty().count());
        System.out.println("filter 之后的 count = " + LongStream.rangeClosed(1L, 10L).filter(n -> n % 2L == 0L).count());

        section("iterator-basic");
        PrimitiveIterator.OfLong it = LongStream.of(10L, 20L, 30L).iterator();
        long iterSum = 0L;
        StringBuilder seen = new StringBuilder();
        while (it.hasNext()) {
            long v = it.nextLong();
            iterSum += v;
            seen.append(v).append(' ');
        }
        System.out.println("nextLong 依次取出：" + seen.toString().trim());
        System.out.println("iterator 遍历求和 = " + iterSum);
        PrimitiveIterator.OfLong it2 = LongStream.rangeClosed(1L, 3L).iterator();
        long[] sum = {0L};
        it2.forEachRemaining((long v) -> sum[0] += v);
        System.out.println("forEachRemaining 求和 = " + sum[0]);
    }
}
