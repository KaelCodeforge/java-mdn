import java.util.DoubleSummaryStatistics;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;

public class DoubleSummaryStatisticsJob074 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("DoubleSummaryStatistics-overview");
        DoubleSummaryStatistics streamStats =
                DoubleStream.of(1.5, 2.5, 3.5).summaryStatistics();
        System.out.println("stream summaryStatistics -> count=" + streamStats.getCount()
                + ", sum=" + streamStats.getSum()
                + ", avg=" + streamStats.getAverage()
                + ", min=" + streamStats.getMin()
                + ", max=" + streamStats.getMax());
        DoubleSummaryStatistics collected = DoubleStream.of(1.5, 2.5, 3.5)
                .boxed()
                .collect(Collectors.summarizingDouble(Double::doubleValue));
        System.out.println("Collectors.summarizingDouble -> " + collected.getCount()
                + " 个值，总和 " + collected.getSum());

        section("DoubleSummaryStatistics-empty");
        DoubleSummaryStatistics empty = new DoubleSummaryStatistics();
        System.out.println("空对象 count=" + empty.getCount() + ", sum=" + empty.getSum()
                + ", average=" + empty.getAverage());
        System.out.println("空对象 min=" + empty.getMin() + ", max=" + empty.getMax());

        section("accept-basic");
        DoubleSummaryStatistics stats = new DoubleSummaryStatistics();
        stats.accept(1.0);
        stats.accept(2.0);
        stats.accept(3.0);
        System.out.println("accept 三个值 -> count=" + stats.getCount() + ", sum=" + stats.getSum()
                + ", average=" + stats.getAverage());
        System.out.println("accept 三个值 -> min=" + stats.getMin() + ", max=" + stats.getMax());

        section("accept-nan");
        DoubleSummaryStatistics nanStats = new DoubleSummaryStatistics();
        nanStats.accept(1.0);
        nanStats.accept(Double.NaN);
        System.out.println("加入 NaN 后 count=" + nanStats.getCount()
                + ", min=" + nanStats.getMin() + ", max=" + nanStats.getMax());

        section("accept-as-consumer");
        DoubleSummaryStatistics consumerStats = new DoubleSummaryStatistics();
        DoubleStream.of(4.0, 8.0).forEach(consumerStats);
        System.out.println("作为 DoubleConsumer 传给 forEach -> count=" + consumerStats.getCount()
                + ", sum=" + consumerStats.getSum());

        section("combine-basic");
        DoubleSummaryStatistics left = new DoubleSummaryStatistics();
        left.accept(1.0);
        left.accept(2.0);
        DoubleSummaryStatistics right = new DoubleSummaryStatistics();
        right.accept(10.0);
        right.accept(20.0);
        left.combine(right);
        System.out.println("合并后 count=" + left.getCount() + ", sum=" + left.getSum()
                + ", min=" + left.getMin() + ", max=" + left.getMax()
                + ", average=" + left.getAverage());
        System.out.println("被合并的 right 不受影响 count=" + right.getCount()
                + ", sum=" + right.getSum());

        section("combine-null");
        DoubleSummaryStatistics target = new DoubleSummaryStatistics();
        try {
            target.combine(null);
        } catch (NullPointerException e) {
            System.out.println("combine(null) -> " + e.getClass().getSimpleName());
        }

        section("getAverage-basic");
        DoubleSummaryStatistics avgStats = new DoubleSummaryStatistics();
        avgStats.accept(1.0);
        avgStats.accept(2.0);
        avgStats.accept(3.0);
        avgStats.accept(4.0);
        System.out.println("平均值 -> " + avgStats.getAverage());
        System.out.println("空对象平均值 -> " + new DoubleSummaryStatistics().getAverage());

        section("getAverage-nan");
        DoubleSummaryStatistics avgNan = new DoubleSummaryStatistics();
        avgNan.accept(1.0);
        avgNan.accept(Double.NaN);
        System.out.println("含 NaN 的平均值 -> " + avgNan.getAverage());

        section("getCount-basic");
        DoubleSummaryStatistics countStats = new DoubleSummaryStatistics();
        System.out.println("初始计数 -> " + countStats.getCount());
        countStats.accept(1.0);
        countStats.accept(Double.NaN);
        countStats.accept(Double.POSITIVE_INFINITY);
        System.out.println("接受 3 个值后计数 -> " + countStats.getCount());

        section("getMax-basic");
        DoubleSummaryStatistics maxStats = new DoubleSummaryStatistics();
        maxStats.accept(-2.5);
        maxStats.accept(7.5);
        maxStats.accept(3.0);
        System.out.println("最大值 -> " + maxStats.getMax());
        System.out.println("空对象最大值 -> " + new DoubleSummaryStatistics().getMax());

        section("getMax-zero-and-nan");
        DoubleSummaryStatistics zeroStats = new DoubleSummaryStatistics();
        zeroStats.accept(-0.0);
        zeroStats.accept(0.0);
        System.out.println("同时接受 -0.0 和 0.0 -> getMin=" + zeroStats.getMin()
                + ", getMax=" + zeroStats.getMax());
        DoubleSummaryStatistics nanMax = new DoubleSummaryStatistics();
        nanMax.accept(5.0);
        nanMax.accept(Double.NaN);
        System.out.println("含 NaN 的最大值 -> " + nanMax.getMax());

        section("getMin-basic");
        DoubleSummaryStatistics minStats = new DoubleSummaryStatistics();
        minStats.accept(-2.5);
        minStats.accept(7.5);
        minStats.accept(3.0);
        System.out.println("最小值 -> " + minStats.getMin());
        System.out.println("空对象最小值 -> " + new DoubleSummaryStatistics().getMin());

        section("getMin-zero-and-nan");
        DoubleSummaryStatistics negZeroStats = new DoubleSummaryStatistics();
        negZeroStats.accept(0.0);
        negZeroStats.accept(-0.0);
        System.out.println("同时接受 0.0 和 -0.0 -> getMin=" + negZeroStats.getMin()
                + ", getMax=" + negZeroStats.getMax());
        DoubleSummaryStatistics nanMin = new DoubleSummaryStatistics();
        nanMin.accept(5.0);
        nanMin.accept(Double.NaN);
        System.out.println("含 NaN 的最小值 -> " + nanMin.getMin());

        section("getSum-basic");
        DoubleSummaryStatistics sumStats = new DoubleSummaryStatistics();
        sumStats.accept(1.5);
        sumStats.accept(2.5);
        System.out.println("总和 -> " + sumStats.getSum());
        System.out.println("空对象总和 -> " + new DoubleSummaryStatistics().getSum());

        section("getSum-nan");
        DoubleSummaryStatistics sumNan = new DoubleSummaryStatistics();
        sumNan.accept(1.5);
        sumNan.accept(Double.NaN);
        System.out.println("含 NaN 的总和 -> " + sumNan.getSum());

        section("toString-basic");
        DoubleSummaryStatistics printStats = new DoubleSummaryStatistics();
        printStats.accept(1.0);
        printStats.accept(2.0);
        printStats.accept(3.0);
        System.out.println("toString() -> " + printStats.toString());
        System.out.println("非空字符串 -> " + !new DoubleSummaryStatistics().toString().isEmpty());
    }
}
