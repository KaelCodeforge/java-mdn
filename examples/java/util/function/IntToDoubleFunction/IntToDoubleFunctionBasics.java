import java.util.function.IntToDoubleFunction;

/** IntToDoubleFunction：接收 int、返回 double */
public class IntToDoubleFunctionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        IntToDoubleFunction half = v -> v / 2.0;
        System.out.println("half.applyAsDouble(5): " + half.applyAsDouble(5));
        IntToDoubleFunction truncHalf = v -> v / 2;
        System.out.println("truncHalf.applyAsDouble(5): " + truncHalf.applyAsDouble(5));

        section("apply-as-double-basic");
        IntToDoubleFunction celsiusToF = c -> c * 9.0 / 5 + 32;
        System.out.println("0C -> " + celsiusToF.applyAsDouble(0));
        System.out.println("100C -> " + celsiusToF.applyAsDouble(100));
        System.out.println("-40C -> " + celsiusToF.applyAsDouble(-40));
        IntToDoubleFunction sqrt = Math::sqrt;
        System.out.println("sqrt.applyAsDouble(9): " + sqrt.applyAsDouble(9));
        System.out.println("sqrt.applyAsDouble(16): " + sqrt.applyAsDouble(16));

        section("apply-as-double-int-range");
        IntToDoubleFunction identity = v -> v;
        System.out.println("Integer.MAX_VALUE -> " + identity.applyAsDouble(Integer.MAX_VALUE));
        System.out.println("Integer.MIN_VALUE -> " + identity.applyAsDouble(Integer.MIN_VALUE));

        section("apply-as-double-division");
        IntToDoubleFunction reciprocal = v -> 1.0 / v;
        System.out.println("reciprocal.applyAsDouble(0): " + reciprocal.applyAsDouble(0));
        System.out.println("reciprocal.applyAsDouble(-4): " + reciprocal.applyAsDouble(-4));
    }
}
