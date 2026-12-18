import java.util.Arrays;
import java.util.function.IntSupplier;
import java.util.stream.IntStream;

/** IntSupplier：无参数、每次产出一个 int 的供应者 */
public class IntSupplierBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        IntSupplier fixed = () -> 42;
        System.out.println("fixed.getAsInt(): " + fixed.getAsInt());
        System.out.println("再调一次仍是: " + fixed.getAsInt());

        section("get-as-int-basic");
        IntSupplier maxValue = () -> Integer.MAX_VALUE;
        IntSupplier minValue = () -> Integer.MIN_VALUE;
        System.out.println("MAX_VALUE: " + maxValue.getAsInt());
        System.out.println("MIN_VALUE: " + minValue.getAsInt());

        section("get-as-int-stateful");
        IntSupplier countdown = new IntSupplier() {
            private int next = 3;

            @Override
            public int getAsInt() {
                return next--;
            }
        };
        System.out.println("countdown 连续四次: " + countdown.getAsInt() + ", "
                + countdown.getAsInt() + ", " + countdown.getAsInt() + ", " + countdown.getAsInt());

        section("get-as-int-stream");
        IntSupplier sequence = new IntSupplier() {
            private int current = 1;

            @Override
            public int getAsInt() {
                return current++;
            }
        };
        System.out.println("前 5 个: " + Arrays.toString(IntStream.generate(sequence).limit(5).toArray()));
    }
}
