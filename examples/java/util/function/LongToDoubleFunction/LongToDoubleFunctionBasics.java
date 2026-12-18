import java.util.function.LongToDoubleFunction;

/** LongToDoubleFunction：把一个 long 映射成 double */
public class LongToDoubleFunctionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        LongToDoubleFunction half = v -> v / 2.0;
        System.out.println("half.applyAsDouble(5L): " + half.applyAsDouble(5L));
        LongToDoubleFunction truncHalf = v -> v / 2;
        System.out.println("truncHalf.applyAsDouble(5L): " + truncHalf.applyAsDouble(5L));

        section("apply-as-double-basic");
        LongToDoubleFunction kilosToTons = v -> v / 1000.0;
        System.out.println("1500kg -> " + kilosToTons.applyAsDouble(1500L) + "t");
        System.out.println("-250kg -> " + kilosToTons.applyAsDouble(-250L) + "t");
        LongToDoubleFunction sqrt = Math::sqrt;
        System.out.println("sqrt.applyAsDouble(16L): " + sqrt.applyAsDouble(16L));

        section("apply-as-double-precision");
        LongToDoubleFunction identity = v -> (double) v;
        System.out.println("9007199254740992L -> " + identity.applyAsDouble(9007199254740992L));
        System.out.println("9007199254740993L -> " + identity.applyAsDouble(9007199254740993L));
        System.out.println("两者转成 double 后相等: "
                + (identity.applyAsDouble(9007199254740992L) == identity.applyAsDouble(9007199254740993L)));
        System.out.println("再转回 long: " + (long) identity.applyAsDouble(9007199254740993L));
        System.out.println("Long.MAX_VALUE -> " + identity.applyAsDouble(Long.MAX_VALUE));
        System.out.println("Long.MIN_VALUE -> " + identity.applyAsDouble(Long.MIN_VALUE));
        System.out.println("Long.MAX_VALUE 转 double 再转回 long: "
                + (long) identity.applyAsDouble(Long.MAX_VALUE));

        section("apply-as-double-special");
        LongToDoubleFunction reciprocal = v -> 1.0 / v;
        System.out.println("reciprocal.applyAsDouble(0L): " + reciprocal.applyAsDouble(0L));
        System.out.println("reciprocal.applyAsDouble(-4L): " + reciprocal.applyAsDouble(-4L));
        LongToDoubleFunction nan = v -> v == 0L ? Double.NaN : v * 0.5;
        System.out.println("nan.applyAsDouble(0L): " + nan.applyAsDouble(0L));
        System.out.println("nan.applyAsDouble(10L): " + nan.applyAsDouble(10L));
    }
}
