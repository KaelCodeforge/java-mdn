import java.util.function.DoubleToLongFunction;

/** DoubleToLongFunction：double 到 long 的转换函数，以及窄化转换的截断、饱和与 NaN 处理 */
public class DoubleToLongFunctionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        DoubleToLongFunction truncate = value -> (long) value;
        DoubleToLongFunction round = Math::round;
        System.out.println("truncate.applyAsLong(3.9): " + truncate.applyAsLong(3.9));
        System.out.println("round.applyAsLong(3.5): " + round.applyAsLong(3.5));

        section("apply-as-long-basic");
        DoubleToLongFunction seconds = value -> (long) (value * 1000);
        System.out.println("seconds(1.5): " + seconds.applyAsLong(1.5));
        DoubleToLongFunction huge = value -> (long) value;
        System.out.println("huge.applyAsLong(3000000000.0): " + huge.applyAsLong(3000000000.0));

        section("apply-as-long-narrowing");
        DoubleToLongFunction cast = value -> (long) value;
        System.out.println("cast(3.99): " + cast.applyAsLong(3.99));
        System.out.println("cast(-3.99): " + cast.applyAsLong(-3.99));
        System.out.println("cast(NaN): " + cast.applyAsLong(Double.NaN));
        System.out.println("cast(1e30): " + cast.applyAsLong(1e30));
        System.out.println("cast(-1e30): " + cast.applyAsLong(-1e30));

        section("apply-as-long-exception");
        DoubleToLongFunction boom = value -> {
            throw new IllegalStateException("bad value: " + value);
        };
        try {
            boom.applyAsLong(1.0);
        } catch (IllegalStateException e) {
            System.out.println("异常原样传给调用方: " + e.getMessage());
        }
    }
}
