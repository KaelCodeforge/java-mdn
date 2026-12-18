import java.util.function.DoubleFunction;

/** DoubleFunction：接收 double 并返回一个对象的函数，包括返回 null 与特殊浮点值 */
public class DoubleFunctionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        DoubleFunction<String> label = value -> "value=" + value;
        System.out.println("label.apply(2.5): " + label.apply(2.5));
        DoubleFunction<Double> square = value -> value * value;
        System.out.println("square.apply(3.0): " + square.apply(3.0));

        section("apply-basic");
        DoubleFunction<String> currency = value -> String.format("%.2f", value);
        System.out.println("currency.apply(12.345): " + currency.apply(12.345));
        DoubleFunction<Integer> length = value -> ("x" + value).length();
        System.out.println("length.apply(3.5): " + length.apply(3.5));

        section("apply-null");
        DoubleFunction<String> nullable = value -> value < 0.0 ? null : "ok";
        System.out.println("nullable.apply(1.0): " + nullable.apply(1.0));
        System.out.println("nullable.apply(-1.0): " + nullable.apply(-1.0));

        section("apply-special");
        DoubleFunction<String> describe = value -> Double.isNaN(value) ? "NaN"
                : value == Double.POSITIVE_INFINITY ? "+Infinity"
                : value == Double.NEGATIVE_INFINITY ? "-Infinity"
                : "finite";
        System.out.println("describe(NaN): " + describe.apply(Double.NaN));
        System.out.println("describe(+Infinity): " + describe.apply(Double.POSITIVE_INFINITY));
        System.out.println("describe(-Infinity): " + describe.apply(Double.NEGATIVE_INFINITY));
        System.out.println("describe(0.0): " + describe.apply(0.0));
    }
}
