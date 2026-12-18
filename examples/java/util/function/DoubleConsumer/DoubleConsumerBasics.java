import java.util.function.DoubleConsumer;

/** DoubleConsumer：消费一个 double，用 accept 触发副作用，用 andThen 串起两个消费者 */
public class DoubleConsumerBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        StringBuilder seen = new StringBuilder();
        DoubleConsumer printer = value -> seen.append(value).append(' ');
        printer.accept(3.5);
        printer.accept(-0.25);
        System.out.println("消费到: " + seen.toString().trim());

        section("accept-basic");
        StringBuilder result = new StringBuilder();
        DoubleConsumer printAbs = value -> result.append(Math.abs(value)).append(' ');
        printAbs.accept(-4.5);
        printAbs.accept(0.0);
        System.out.println("绝对值: " + result.toString().trim());

        section("accept-special-values");
        StringBuilder labels = new StringBuilder();
        DoubleConsumer describe = value -> {
            if (Double.isNaN(value)) {
                labels.append("NaN;");
            } else if (Double.isInfinite(value)) {
                labels.append(value > 0 ? "正无穷;" : "负无穷;");
            } else {
                labels.append("有限值:").append(value).append(';');
            }
        };
        describe.accept(Double.NaN);
        describe.accept(Double.POSITIVE_INFINITY);
        describe.accept(Double.NEGATIVE_INFINITY);
        describe.accept(1.5);
        System.out.println(labels);

        section("accept-side-effect");
        final double[] sum = {0.0};
        DoubleConsumer addToSum = value -> sum[0] += value;
        double[] samples = {1.5, 2.5, -1.0};
        for (double sample : samples) {
            addToSum.accept(sample);
        }
        System.out.println("累加结果: " + sum[0]);

        section("andThen-order");
        StringBuilder log = new StringBuilder();
        DoubleConsumer first = value -> log.append("first(").append(value).append(") ");
        DoubleConsumer second = value -> log.append("second(").append(value).append(") ");
        DoubleConsumer both = first.andThen(second);
        both.accept(2.5);
        System.out.println("执行顺序: " + log.toString().trim());

        section("andThen-null");
        DoubleConsumer self = value -> { };
        try {
            self.andThen(null);
        } catch (NullPointerException e) {
            System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("andThen-exception");
        final int[] afterCalls = {0};
        DoubleConsumer failing = value -> {
            throw new IllegalStateException("第一个消费者失败了");
        };
        DoubleConsumer after = value -> afterCalls[0]++;
        DoubleConsumer composed = failing.andThen(after);
        try {
            composed.accept(1.0);
        } catch (IllegalStateException e) {
            System.out.println("异常原样传出: " + e.getClass().getSimpleName() + " " + e.getMessage());
        }
        System.out.println("第一个抛异常后，第二个被调用次数: " + afterCalls[0]);
    }
}
