import java.util.function.LongConsumer;

/** LongConsumer：消费一个 long，用 accept 触发副作用，用 andThen 串起两个消费者 */
public class LongConsumerBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        StringBuilder seen = new StringBuilder();
        LongConsumer printer = value -> seen.append(value).append(' ');
        printer.accept(42L);
        printer.accept(-7L);
        System.out.println("消费到: " + seen.toString().trim());

        section("accept-basic");
        StringBuilder labels = new StringBuilder();
        LongConsumer printFlexible = value -> {
            if (value <= 255L) {
                labels.append(value).append(" 能放进一个无符号字节;");
            } else {
                labels.append(value).append(" 超过一个无符号字节;");
            }
        };
        printFlexible.accept(200L);
        printFlexible.accept(300L);
        System.out.println(labels);

        section("accept-boundary");
        StringBuilder boundaryLabels = new StringBuilder();
        LongConsumer describe = value -> {
            if (value == Long.MAX_VALUE) {
                boundaryLabels.append("最大值:").append(value).append(';');
            } else if (value == Long.MIN_VALUE) {
                boundaryLabels.append("最小值:").append(value).append(';');
            } else {
                boundaryLabels.append("普通值:").append(value).append(';');
            }
        };
        describe.accept(Long.MAX_VALUE);
        describe.accept(Long.MIN_VALUE);
        describe.accept(0L);
        System.out.println(boundaryLabels);

        section("accept-side-effect");
        final long[] sum = {0L};
        LongConsumer addToSum = value -> sum[0] += value;
        long[] samples = {1_000_000_000L, 2_000_000_000L, 3_000_000_000L};
        for (long sample : samples) {
            addToSum.accept(sample);
        }
        System.out.println("累加结果: " + sum[0]);

        section("andThen-order");
        StringBuilder log = new StringBuilder();
        LongConsumer first = value -> log.append("first(").append(value).append(") ");
        LongConsumer second = value -> log.append("second(").append(value).append(") ");
        LongConsumer both = first.andThen(second);
        both.accept(9_000_000_000L);
        System.out.println("执行顺序: " + log.toString().trim());

        section("andThen-null");
        LongConsumer self = value -> { };
        try {
            self.andThen(null);
        } catch (NullPointerException e) {
            System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("andThen-exception");
        final int[] afterCalls = {0};
        LongConsumer failing = value -> {
            throw new IllegalArgumentException("第一个消费者失败了");
        };
        LongConsumer after = value -> afterCalls[0]++;
        LongConsumer composed = failing.andThen(after);
        try {
            composed.accept(1L);
        } catch (IllegalArgumentException e) {
            System.out.println("异常原样传出: " + e.getClass().getSimpleName() + " " + e.getMessage());
        }
        System.out.println("第一个抛异常后，第二个被调用次数: " + afterCalls[0]);
    }
}
