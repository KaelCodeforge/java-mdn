public class StrictMathJob021 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("toRadians-basic");
        System.out.println("StrictMath.toRadians(0)    -> " + StrictMath.toRadians(0.0));
        System.out.println("StrictMath.toRadians(90)   -> " + StrictMath.toRadians(90.0));
        System.out.println("StrictMath.toRadians(180)  -> " + StrictMath.toRadians(180.0));
        System.out.println("StrictMath.toRadians(1)    -> " + StrictMath.toRadians(1.0));
        System.out.println("StrictMath.toRadians(-45)  -> " + StrictMath.toRadians(-45.0));
        System.out.println("toRadians(180) == StrictMath.PI -> " + (StrictMath.toRadians(180.0) == StrictMath.PI));
        System.out.println("toRadians(360) 等于 2 * PI -> " + (StrictMath.toRadians(360.0) == 2.0 * StrictMath.PI));

        section("toRadians-special");
        System.out.println("toRadians(NaN)       -> " + StrictMath.toRadians(Double.NaN));
        System.out.println("toRadians(+Infinity) -> " + StrictMath.toRadians(Double.POSITIVE_INFINITY));
        System.out.println("toRadians(-Infinity) -> " + StrictMath.toRadians(Double.NEGATIVE_INFINITY));
        System.out.println("toRadians(0.0)       -> " + StrictMath.toRadians(0.0));
        System.out.println("toRadians(-0.0)      -> " + StrictMath.toRadians(-0.0));

        section("ulp-double-basic");
        System.out.println("StrictMath.ulp(1.0)  -> " + StrictMath.ulp(1.0));
        System.out.println("StrictMath.ulp(-1.0) -> " + StrictMath.ulp(-1.0));
        System.out.println("StrictMath.ulp(0.5)  -> " + StrictMath.ulp(0.5));
        System.out.println("StrictMath.ulp(2.0)  -> " + StrictMath.ulp(2.0));
        System.out.println("1.0 + ulp(1.0) -> " + (1.0 + StrictMath.ulp(1.0)));
        System.out.println("ulp(-x) == ulp(x) -> " + (StrictMath.ulp(-1.5) == StrictMath.ulp(1.5)));
        System.out.println("StrictMath.ulp(1.0) == Math.ulp(1.0) -> " + (StrictMath.ulp(1.0) == Math.ulp(1.0)));

        section("ulp-double-special");
        System.out.println("ulp(NaN)              -> " + StrictMath.ulp(Double.NaN));
        System.out.println("ulp(+Infinity)        -> " + StrictMath.ulp(Double.POSITIVE_INFINITY));
        System.out.println("ulp(-Infinity)        -> " + StrictMath.ulp(Double.NEGATIVE_INFINITY));
        System.out.println("ulp(0.0) == Double.MIN_VALUE -> " + (StrictMath.ulp(0.0) == Double.MIN_VALUE));
        System.out.println("ulp(-0.0) == Double.MIN_VALUE -> " + (StrictMath.ulp(-0.0) == Double.MIN_VALUE));
        System.out.println("ulp(Double.MAX_VALUE) -> " + StrictMath.ulp(Double.MAX_VALUE));

        section("ulp-float-basic");
        System.out.println("StrictMath.ulp(1.0f)  -> " + StrictMath.ulp(1.0f));
        System.out.println("StrictMath.ulp(-1.0f) -> " + StrictMath.ulp(-1.0f));
        System.out.println("StrictMath.ulp(0.5f)  -> " + StrictMath.ulp(0.5f));
        System.out.println("StrictMath.ulp(2.0f)  -> " + StrictMath.ulp(2.0f));
        System.out.println("1.0f + ulp(1.0f) -> " + (1.0f + StrictMath.ulp(1.0f)));
        System.out.println("ulp(-x) == ulp(x) -> " + (StrictMath.ulp(-1.5f) == StrictMath.ulp(1.5f)));
        System.out.println("StrictMath.ulp(1.0f) == Math.ulp(1.0f) -> " + (StrictMath.ulp(1.0f) == Math.ulp(1.0f)));

        section("ulp-float-special");
        System.out.println("ulp(Float.NaN)              -> " + StrictMath.ulp(Float.NaN));
        System.out.println("ulp(Float.POSITIVE_INFINITY) -> " + StrictMath.ulp(Float.POSITIVE_INFINITY));
        System.out.println("ulp(Float.NEGATIVE_INFINITY) -> " + StrictMath.ulp(Float.NEGATIVE_INFINITY));
        System.out.println("ulp(0.0f) == Float.MIN_VALUE -> " + (StrictMath.ulp(0.0f) == Float.MIN_VALUE));
        System.out.println("ulp(-0.0f) == Float.MIN_VALUE -> " + (StrictMath.ulp(-0.0f) == Float.MIN_VALUE));
        System.out.println("ulp(Float.MAX_VALUE) -> " + StrictMath.ulp(Float.MAX_VALUE));
    }
}
