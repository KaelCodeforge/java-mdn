import java.util.function.ObjLongConsumer;

/** ObjLongConsumer：消费一个对象和一个 long，用 accept 触发副作用 */
public class ObjLongConsumerBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        StringBuilder seen = new StringBuilder();
        ObjLongConsumer<StringBuilder> appender = (sb, value) -> sb.append("值=").append(value);
        appender.accept(seen, 9000000000L);
        System.out.println("消费到: " + seen);

        section("accept-basic");
        StringBuilder bytes = new StringBuilder();
        ObjLongConsumer<StringBuilder> describeSize = (sb, size) -> sb.append(size).append("B=")
                .append(size / 1024).append("KB ");
        describeSize.accept(bytes, 2048L);
        describeSize.accept(bytes, 1536L);
        System.out.println("换算: " + bytes.toString().trim());

        section("accept-boundary");
        StringBuilder labels = new StringBuilder();
        ObjLongConsumer<StringBuilder> describe = (sb, value) -> {
            if (value == Long.MAX_VALUE) {
                sb.append("最大值:").append(value).append(';');
            } else if (value == Long.MIN_VALUE) {
                sb.append("最小值:").append(value).append(';');
            } else {
                sb.append("普通值:").append(value).append(';');
            }
        };
        describe.accept(labels, Long.MAX_VALUE);
        describe.accept(labels, Long.MIN_VALUE);
        describe.accept(labels, 0L);
        System.out.println(labels);

        section("accept-null-object");
        ObjLongConsumer<StringBuilder> appends = (sb, value) -> sb.append(value);
        try {
            appends.accept(null, 1L);
        } catch (NullPointerException e) {
            System.out.println("传入 null 对象时抛出: " + e.getClass().getSimpleName());
        }

        section("accept-side-effect");
        final long[] sum = {0L};
        ObjLongConsumer<long[]> addToSum = (acc, value) -> acc[0] += value;
        long[] samples = {3000000000L, 4000000000L, -1000000000L};
        for (long sample : samples) {
            addToSum.accept(sum, sample);
        }
        System.out.println("累加结果: " + sum[0]);
    }
}
