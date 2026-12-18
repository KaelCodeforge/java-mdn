import java.util.function.DoubleToIntFunction;

/** DoubleToIntFunction：double 到 int 的转换函数，以及窄化转换的截断、饱和与 NaN 处理 */
public class DoubleToIntFunctionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        DoubleToIntFunction truncate = value -> (int) value;
        DoubleToIntFunction round = value -> (int) Math.round(value);
        System.out.println("truncate.applyAsInt(3.9): " + truncate.applyAsInt(3.9));
        System.out.println("round.applyAsInt(3.9): " + round.applyAsInt(3.9));

        section("apply-as-int-basic");
        DoubleToIntFunction floor = value -> (int) Math.floor(value);
        System.out.println("floor(2.7): " + floor.applyAsInt(2.7));
        System.out.println("floor(-2.1): " + floor.applyAsInt(-2.1));
        DoubleToIntFunction length = value -> String.valueOf(value).length();
        System.out.println("length(12.5): " + length.applyAsInt(12.5));

        section("apply-as-int-narrowing");
        DoubleToIntFunction cast = value -> (int) value;
        System.out.println("cast(3.99): " + cast.applyAsInt(3.99));
        System.out.println("cast(-3.99): " + cast.applyAsInt(-3.99));
        System.out.println("cast(NaN): " + cast.applyAsInt(Double.NaN));
        System.out.println("cast(1e20): " + cast.applyAsInt(1e20));
        System.out.println("cast(-1e20): " + cast.applyAsInt(-1e20));

        section("apply-as-int-exception");
        DoubleToIntFunction boom = value -> {
            throw new IllegalArgumentException("bad value: " + value);
        };
        try {
            boom.applyAsInt(1.0);
        } catch (IllegalArgumentException e) {
            System.out.println("异常原样传给调用方: " + e.getMessage());
        }
    }
}
