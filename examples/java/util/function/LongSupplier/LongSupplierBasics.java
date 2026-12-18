import java.util.Arrays;
import java.util.function.LongSupplier;
import java.util.stream.LongStream;

/** LongSupplier：无参数、每次产出一个 long 的供应者 */
public class LongSupplierBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        LongSupplier fixed = () -> 9000000000L;
        System.out.println("fixed.getAsLong(): " + fixed.getAsLong());
        System.out.println("再调一次仍是: " + fixed.getAsLong());

        section("get-as-long-basic");
        LongSupplier maxValue = () -> Long.MAX_VALUE;
        LongSupplier minValue = () -> Long.MIN_VALUE;
        System.out.println("MAX_VALUE: " + maxValue.getAsLong());
        System.out.println("MIN_VALUE: " + minValue.getAsLong());

        section("get-as-long-stateful");
        LongSupplier countdown = new LongSupplier() {
            private long next = 3L;

            @Override
            public long getAsLong() {
                return next--;
            }
        };
        System.out.println("countdown 连续四次: " + countdown.getAsLong() + ", "
                + countdown.getAsLong() + ", " + countdown.getAsLong() + ", " + countdown.getAsLong());

        section("get-as-long-stream");
        LongSupplier sequence = new LongSupplier() {
            private long current = 1L;

            @Override
            public long getAsLong() {
                return current++;
            }
        };
        System.out.println("前 5 个: " + Arrays.toString(LongStream.generate(sequence).limit(5).toArray()));
    }
}
