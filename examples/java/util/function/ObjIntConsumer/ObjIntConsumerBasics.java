import java.util.function.ObjIntConsumer;

/** ObjIntConsumer：消费一个对象和一个 int，用 accept 触发副作用 */
public class ObjIntConsumerBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        StringBuilder stars = new StringBuilder();
        ObjIntConsumer<StringBuilder> repeat = (sb, times) -> {
            for (int i = 0; i < times; i++) {
                sb.append('*');
            }
        };
        repeat.accept(stars, 5);
        System.out.println("重复结果: " + stars);

        section("accept-basic");
        final int[] total = {0};
        ObjIntConsumer<int[]> addToTotal = (acc, value) -> acc[0] += value;
        int[] samples = {10, -3, 7};
        for (int sample : samples) {
            addToTotal.accept(total, sample);
        }
        System.out.println("累加结果: " + total[0]);

        section("accept-boundary");
        StringBuilder labels = new StringBuilder();
        ObjIntConsumer<StringBuilder> describe = (sb, value) -> {
            if (value == Integer.MAX_VALUE) {
                sb.append("最大值:").append(value).append(';');
            } else if (value == Integer.MIN_VALUE) {
                sb.append("最小值:").append(value).append(';');
            } else {
                sb.append("普通值:").append(value).append(';');
            }
        };
        describe.accept(labels, Integer.MAX_VALUE);
        describe.accept(labels, Integer.MIN_VALUE);
        describe.accept(labels, 0);
        System.out.println(labels);

        section("accept-null-object");
        ObjIntConsumer<StringBuilder> appends = (sb, value) -> sb.append(value);
        try {
            appends.accept(null, 1);
        } catch (NullPointerException e) {
            System.out.println("传入 null 对象时抛出: " + e.getClass().getSimpleName());
        }

        section("accept-side-effect");
        StringBuilder log = new StringBuilder();
        ObjIntConsumer<String> record = (name, count) -> log.append(name).append('=').append(count).append(' ');
        record.accept("apple", 3);
        record.accept("pear", 2);
        System.out.println("记录: " + log.toString().trim());
    }
}
