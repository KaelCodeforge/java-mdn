import java.util.LongSummaryStatistics;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

/** LongSummaryStatistics 的成员示例：构造、收录、合并、读取统计量与 toString */
public class LongSummaryStatisticsOps {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("overview-stream");
        LongSummaryStatistics streamStats = LongStream.of(4L, 8L, 6L)
                .collect(LongSummaryStatistics::new, LongSummaryStatistics::accept, LongSummaryStatistics::combine);
        System.out.println("collect 统计: count=" + streamStats.getCount() + ", sum=" + streamStats.getSum()
                + ", min=" + streamStats.getMin() + ", max=" + streamStats.getMax()
                + ", average=" + streamStats.getAverage());
        LongSummaryStatistics collected = LongStream.of(4L, 8L, 6L)
                .boxed()
                .collect(Collectors.summarizingLong(v -> v));
        System.out.println("summarizingLong: count=" + collected.getCount() + ", sum=" + collected.getSum()
                + ", min=" + collected.getMin() + ", max=" + collected.getMax());
        System.out.println("实现 LongConsumer: " + (streamStats instanceof java.util.function.LongConsumer)
                + "，实现 IntConsumer: " + (streamStats instanceof java.util.function.IntConsumer));

        section("constructor-empty");
        LongSummaryStatistics empty = new LongSummaryStatistics();
        System.out.println("count=" + empty.getCount() + ", sum=" + empty.getSum()
                + ", min=" + empty.getMin() + ", max=" + empty.getMax()
                + ", average=" + empty.getAverage());

        section("accept-int");
        LongSummaryStatistics accepted = new LongSummaryStatistics();
        accepted.accept(10);
        accepted.accept(20L);
        accepted.accept(-5);
        System.out.println("count=" + accepted.getCount() + ", sum=" + accepted.getSum()
                + ", min=" + accepted.getMin() + ", max=" + accepted.getMax());
        System.out.println("average=" + accepted.getAverage());

        section("accept-bounds");
        LongSummaryStatistics extreme = new LongSummaryStatistics();
        extreme.accept(Integer.MIN_VALUE);
        extreme.accept(Integer.MAX_VALUE);
        extreme.accept(Long.MIN_VALUE);
        extreme.accept(Long.MAX_VALUE);
        System.out.println("count=" + extreme.getCount() + ", min=" + extreme.getMin()
                + ", max=" + extreme.getMax() + ", sum=" + extreme.getSum());

        section("combine-basic");
        LongSummaryStatistics left = new LongSummaryStatistics();
        left.accept(1);
        left.accept(2);
        LongSummaryStatistics right = new LongSummaryStatistics();
        right.accept(10);
        right.accept(20);
        right.accept(30L);
        left.combine(right);
        System.out.println("合并后: count=" + left.getCount() + ", sum=" + left.getSum()
                + ", min=" + left.getMin() + ", max=" + left.getMax()
                + ", average=" + left.getAverage());
        LongSummaryStatistics onlyEmpty = new LongSummaryStatistics();
        onlyEmpty.combine(new LongSummaryStatistics());
        System.out.println("合并空统计后仍为空: count=" + onlyEmpty.getCount()
                + ", sum=" + onlyEmpty.getSum() + ", min=" + onlyEmpty.getMin()
                + ", max=" + onlyEmpty.getMax());

        section("combine-null");
        LongSummaryStatistics target = new LongSummaryStatistics();
        target.accept(5);
        try {
            target.combine(null);
        } catch (NullPointerException e) {
            System.out.println("combine(null) 抛 " + e.getClass().getSimpleName());
        }
        System.out.println("异常后自身状态未被修改: count=" + target.getCount() + ", sum=" + target.getSum());

        section("get-average");
        LongSummaryStatistics avgEmpty = new LongSummaryStatistics();
        System.out.println("空统计: " + avgEmpty.getAverage());
        LongSummaryStatistics avgSmall = new LongSummaryStatistics();
        avgSmall.accept(1);
        avgSmall.accept(2);
        System.out.println("1 和 2 的平均: " + avgSmall.getAverage());
        LongSummaryStatistics avgEven = new LongSummaryStatistics();
        avgEven.accept(10L);
        avgEven.accept(20L);
        avgEven.accept(30L);
        System.out.println("10、20、30 的平均: " + avgEven.getAverage());

        section("get-count");
        LongSummaryStatistics countStats = new LongSummaryStatistics();
        System.out.println("空统计: " + countStats.getCount());
        countStats.accept(1);
        countStats.accept(2L);
        countStats.accept(2L);
        System.out.println("收录三次（含重复值）: " + countStats.getCount());

        section("get-max");
        LongSummaryStatistics maxEmpty = new LongSummaryStatistics();
        System.out.println("空统计的 max: " + maxEmpty.getMax());
        LongSummaryStatistics maxNeg = new LongSummaryStatistics();
        maxNeg.accept(-100);
        maxNeg.accept(-5);
        maxNeg.accept(-50L);
        System.out.println("全为负数时的 max: " + maxNeg.getMax());
        LongSummaryStatistics onlyMin = new LongSummaryStatistics();
        onlyMin.accept(Long.MIN_VALUE);
        System.out.println("只收录 Long.MIN_VALUE: count=" + onlyMin.getCount() + ", max=" + onlyMin.getMax());

        section("get-min");
        LongSummaryStatistics minEmpty = new LongSummaryStatistics();
        System.out.println("空统计的 min: " + minEmpty.getMin());
        LongSummaryStatistics minStats = new LongSummaryStatistics();
        minStats.accept(100);
        minStats.accept(200);
        minStats.accept(150L);
        System.out.println("min: " + minStats.getMin());
        LongSummaryStatistics onlyMax = new LongSummaryStatistics();
        onlyMax.accept(Long.MAX_VALUE);
        System.out.println("只收录 Long.MAX_VALUE: count=" + onlyMax.getCount() + ", min=" + onlyMax.getMin());

        section("get-sum");
        LongSummaryStatistics sumEmpty = new LongSummaryStatistics();
        System.out.println("空统计的 sum: " + sumEmpty.getSum());
        LongSummaryStatistics sumStats = new LongSummaryStatistics();
        sumStats.accept(10);
        sumStats.accept(-3);
        sumStats.accept(20L);
        System.out.println("sum: " + sumStats.getSum());

        section("get-sum-overflow");
        LongSummaryStatistics overflow = new LongSummaryStatistics();
        overflow.accept(Long.MAX_VALUE);
        overflow.accept(Long.MAX_VALUE);
        System.out.println("两个 Long.MAX_VALUE 的 sum: " + overflow.getSum());

        section("to-string");
        LongSummaryStatistics ts = new LongSummaryStatistics();
        ts.accept(2);
        ts.accept(8);
        String text = ts.toString();
        System.out.println("非空: " + !text.isEmpty());
        System.out.println("以类简单名开头: " + text.startsWith("LongSummaryStatistics{"));
        System.out.println("空统计的 toString 也非空: " + !new LongSummaryStatistics().toString().isEmpty());
    }
}
