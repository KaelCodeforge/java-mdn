import java.util.IntSummaryStatistics;

/** IntSummaryStatistics 的成员示例：汇总统计、合并与各读取方法 */
public class IntSummaryStatisticsJob075 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        {
            IntSummaryStatistics overview = new IntSummaryStatistics();
            overview.accept(3);
            overview.accept(1);
            overview.accept(4);
            System.out.println("逐个 accept 后: count=" + overview.getCount()
                    + "，sum=" + overview.getSum()
                    + "，min=" + overview.getMin()
                    + "，max=" + overview.getMax()
                    + "，average=" + overview.getAverage());
            IntSummaryStatistics other = new IntSummaryStatistics();
            other.accept(2);
            other.accept(5);
            overview.combine(other);
            System.out.println("combine 另一组 [2, 5] 后: count=" + overview.getCount()
                    + "，sum=" + overview.getSum()
                    + "，min=" + overview.getMin()
                    + "，max=" + overview.getMax()
                    + "，average=" + overview.getAverage());
        }

        section("IntSummaryStatistics-initial");
        {
            IntSummaryStatistics fresh = new IntSummaryStatistics();
            System.out.println("空实例: count=" + fresh.getCount()
                    + "，sum=" + fresh.getSum()
                    + "，min=" + fresh.getMin()
                    + "，max=" + fresh.getMax()
                    + "，average=" + fresh.getAverage());
        }

        section("accept-basic");
        {
            IntSummaryStatistics stats = new IntSummaryStatistics();
            stats.accept(10);
            stats.accept(-4);
            stats.accept(7);
            System.out.println("接受 10, -4, 7 后: count=" + stats.getCount()
                    + "，sum=" + stats.getSum()
                    + "，min=" + stats.getMin()
                    + "，max=" + stats.getMax());
            stats.accept(-4);
            System.out.println("重复值也算一次: count=" + stats.getCount()
                    + "，sum=" + stats.getSum()
                    + "，min=" + stats.getMin());
        }

        section("combine-basic");
        {
            IntSummaryStatistics left = new IntSummaryStatistics();
            left.accept(1);
            left.accept(8);
            IntSummaryStatistics right = new IntSummaryStatistics();
            right.accept(3);
            right.accept(6);
            left.combine(right);
            System.out.println("合并后: count=" + left.getCount()
                    + "，sum=" + left.getSum()
                    + "，min=" + left.getMin()
                    + "，max=" + left.getMax()
                    + "，average=" + left.getAverage());
            try {
                left.combine(null);
            } catch (NullPointerException e) {
                System.out.println("combine(null) 抛出 " + e.getClass().getSimpleName());
            }
        }

        section("getAverage-basic");
        {
            IntSummaryStatistics empty = new IntSummaryStatistics();
            System.out.println("没有值时 getAverage() -> " + empty.getAverage());
            IntSummaryStatistics odd = new IntSummaryStatistics();
            odd.accept(1);
            odd.accept(2);
            System.out.println("1 和 2 的平均值 -> " + odd.getAverage());
            IntSummaryStatistics exact = new IntSummaryStatistics();
            exact.accept(2);
            exact.accept(4);
            System.out.println("2 和 4 的平均值 -> " + exact.getAverage());
        }

        section("getCount-basic");
        {
            IntSummaryStatistics stats = new IntSummaryStatistics();
            System.out.println("初始 getCount() -> " + stats.getCount());
            stats.accept(5);
            stats.accept(5);
            stats.accept(5);
            System.out.println("记录 3 次后 getCount() -> " + stats.getCount());
        }

        section("getMax-basic");
        {
            IntSummaryStatistics empty = new IntSummaryStatistics();
            System.out.println("没有值时 getMax() -> " + empty.getMax());
            IntSummaryStatistics negatives = new IntSummaryStatistics();
            negatives.accept(-10);
            negatives.accept(-3);
            negatives.accept(-7);
            System.out.println("全是负数时 getMax() -> " + negatives.getMax());
        }

        section("getMin-basic");
        {
            IntSummaryStatistics empty = new IntSummaryStatistics();
            System.out.println("没有值时 getMin() -> " + empty.getMin());
            IntSummaryStatistics values = new IntSummaryStatistics();
            values.accept(10);
            values.accept(-3);
            values.accept(7);
            System.out.println("10, -3, 7 中 getMin() -> " + values.getMin());
        }

        section("getSum-basic");
        {
            IntSummaryStatistics empty = new IntSummaryStatistics();
            System.out.println("没有值时 getSum() -> " + empty.getSum());
            IntSummaryStatistics stats = new IntSummaryStatistics();
            stats.accept(1000000000);
            stats.accept(1000000000);
            System.out.println("两个 10 亿相加 getSum() -> " + stats.getSum());
        }

        section("toString-basic");
        {
            IntSummaryStatistics stats = new IntSummaryStatistics();
            stats.accept(1);
            stats.accept(2);
            stats.accept(3);
            String text = stats.toString();
            System.out.println("toString 非空 -> " + !text.isEmpty());
            System.out.println("包含 count=3 -> " + text.contains("count=3"));
            System.out.println("包含 sum=6 -> " + text.contains("sum=6"));
            System.out.println("包含 min=1 -> " + text.contains("min=1"));
            System.out.println("包含 max=3 -> " + text.contains("max=3"));
        }
    }
}
