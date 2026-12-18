import java.util.function.IntConsumer;

/** IntConsumer：消费一个 int，用 accept 触发副作用，用 andThen 串起两个消费者 */
public class IntConsumerBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        StringBuilder seen = new StringBuilder();
        IntConsumer printer = value -> seen.append(value).append(' ');
        printer.accept(42);
        printer.accept(-7);
        System.out.println("消费到: " + seen.toString().trim());

        section("accept-basic");
        StringBuilder result = new StringBuilder();
        IntConsumer printSquare = value -> result.append(value).append("的平方=").append((long) value * value).append(' ');
        printSquare.accept(5);
        printSquare.accept(-3);
        System.out.println(result.toString().trim());

        section("accept-boundary");
        StringBuilder labels = new StringBuilder();
        IntConsumer describe = value -> {
            if (value == Integer.MAX_VALUE) {
                labels.append("最大值:").append(value).append(';');
            } else if (value == Integer.MIN_VALUE) {
                labels.append("最小值:").append(value).append(';');
            } else {
                labels.append("普通值:").append(value).append(';');
            }
        };
        describe.accept(Integer.MAX_VALUE);
        describe.accept(Integer.MIN_VALUE);
        describe.accept(0);
        System.out.println(labels);

        section("accept-side-effect");
        final int[] sum = {0};
        IntConsumer addToSum = value -> sum[0] += value;
        int[] samples = {1, 2, 3, 4};
        for (int sample : samples) {
            addToSum.accept(sample);
        }
        System.out.println("累加结果: " + sum[0]);

        section("andThen-order");
        StringBuilder log = new StringBuilder();
        IntConsumer first = value -> log.append("first(").append(value).append(") ");
        IntConsumer second = value -> log.append("second(").append(value).append(") ");
        IntConsumer both = first.andThen(second);
        both.accept(9);
        System.out.println("执行顺序: " + log.toString().trim());

        section("andThen-null");
        IntConsumer self = value -> { };
        try {
            self.andThen(null);
        } catch (NullPointerException e) {
            System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("andThen-exception");
        final int[] afterCalls = {0};
        IntConsumer failing = value -> {
            throw new IllegalArgumentException("第一个消费者失败了");
        };
        IntConsumer after = value -> afterCalls[0]++;
        IntConsumer composed = failing.andThen(after);
        try {
            composed.accept(1);
        } catch (IllegalArgumentException e) {
            System.out.println("异常原样传出: " + e.getClass().getSimpleName() + " " + e.getMessage());
        }
        System.out.println("第一个抛异常后，第二个被调用次数: " + afterCalls[0]);
    }
}
