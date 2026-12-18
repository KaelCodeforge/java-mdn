import java.util.ArrayList;
import java.util.List;
import java.util.function.ObjDoubleConsumer;

/** ObjDoubleConsumer：消费一个对象和一个 double，用 accept 触发副作用 */
public class ObjDoubleConsumerBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        StringBuilder seen = new StringBuilder();
        ObjDoubleConsumer<StringBuilder> appender = (sb, score) -> sb.append("得分:").append(score);
        appender.accept(seen, 95.5);
        System.out.println("消费到: " + seen);

        section("accept-basic");
        List<Integer> rounded = new ArrayList<>();
        ObjDoubleConsumer<List<Integer>> rounder = (list, value) -> list.add((int) Math.round(value));
        rounder.accept(rounded, 2.4);
        rounder.accept(rounded, 2.5);
        rounder.accept(rounded, -1.5);
        System.out.println("四舍五入结果: " + rounded);

        section("accept-special-double");
        StringBuilder labels = new StringBuilder();
        ObjDoubleConsumer<StringBuilder> describe = (sb, value) -> {
            if (Double.isNaN(value)) {
                sb.append("NaN;");
            } else if (Double.isInfinite(value)) {
                sb.append(value > 0 ? "正无穷;" : "负无穷;");
            } else {
                sb.append("有限值:").append(value).append(';');
            }
        };
        describe.accept(labels, Double.NaN);
        describe.accept(labels, Double.POSITIVE_INFINITY);
        describe.accept(labels, Double.NEGATIVE_INFINITY);
        describe.accept(labels, 1.5);
        System.out.println(labels);

        section("accept-null-object");
        ObjDoubleConsumer<StringBuilder> appends = (sb, value) -> sb.append(value);
        try {
            appends.accept(null, 1.0);
        } catch (NullPointerException e) {
            System.out.println("传入 null 对象时抛出: " + e.getClass().getSimpleName());
        }

        section("accept-side-effect");
        final double[] sum = {0.0};
        ObjDoubleConsumer<double[]> addToSum = (acc, value) -> acc[0] += value;
        double[] samples = {1.5, 2.5, -1.0};
        for (double sample : samples) {
            addToSum.accept(sum, sample);
        }
        System.out.println("累加结果: " + sum[0]);
    }
}
