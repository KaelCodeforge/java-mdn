public class StrictMathMinMaxSignumDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("max-basic");
        System.out.println("StrictMath.max(3, 7)        -> " + StrictMath.max(3, 7));
        System.out.println("StrictMath.max(-3L, -7L)    -> " + StrictMath.max(-3L, -7L));
        System.out.println("StrictMath.max(2.5f, 2.5f)  -> " + StrictMath.max(2.5f, 2.5f));
        System.out.println("StrictMath.max(-1.5, -2.5)  -> " + StrictMath.max(-1.5, -2.5));

        section("max-nan-zero");
        System.out.println("StrictMath.max(1.0, Double.NaN) -> " + StrictMath.max(1.0, Double.NaN));
        System.out.println("StrictMath.max(Double.NaN, 1.0) -> " + StrictMath.max(Double.NaN, 1.0));
        System.out.println("StrictMath.max(Float.NaN, 1.0f) -> " + StrictMath.max(Float.NaN, 1.0f));
        double z = StrictMath.max(0.0, -0.0);
        System.out.println("StrictMath.max(0.0, -0.0) -> " + z + "，1.0 / 结果 = " + (1.0 / z));
        z = StrictMath.max(-0.0, 0.0);
        System.out.println("StrictMath.max(-0.0, 0.0) -> " + z + "，1.0 / 结果 = " + (1.0 / z));
        System.out.println("StrictMath.max(Double.NEGATIVE_INFINITY, -1.0) -> " + StrictMath.max(Double.NEGATIVE_INFINITY, -1.0));

        section("min-basic");
        System.out.println("StrictMath.min(3, 7)        -> " + StrictMath.min(3, 7));
        System.out.println("StrictMath.min(-3L, -7L)    -> " + StrictMath.min(-3L, -7L));
        System.out.println("StrictMath.min(2.5f, 2.5f)  -> " + StrictMath.min(2.5f, 2.5f));
        System.out.println("StrictMath.min(-1.5, -2.5)  -> " + StrictMath.min(-1.5, -2.5));

        section("min-nan-zero");
        System.out.println("StrictMath.min(1.0, Double.NaN) -> " + StrictMath.min(1.0, Double.NaN));
        System.out.println("StrictMath.min(Double.NaN, 1.0) -> " + StrictMath.min(Double.NaN, 1.0));
        System.out.println("StrictMath.min(Float.NaN, 1.0f) -> " + StrictMath.min(Float.NaN, 1.0f));
        double mz = StrictMath.min(0.0, -0.0);
        System.out.println("StrictMath.min(0.0, -0.0) -> " + mz + "，1.0 / 结果 = " + (1.0 / mz));
        mz = StrictMath.min(-0.0, 0.0);
        System.out.println("StrictMath.min(-0.0, 0.0) -> " + mz + "，1.0 / 结果 = " + (1.0 / mz));
        System.out.println("StrictMath.min(Double.POSITIVE_INFINITY, 1.0) -> " + StrictMath.min(Double.POSITIVE_INFINITY, 1.0));

        section("signum-basic");
        System.out.println("StrictMath.signum(12.5)  -> " + StrictMath.signum(12.5));
        System.out.println("StrictMath.signum(-12.5) -> " + StrictMath.signum(-12.5));
        System.out.println("StrictMath.signum(0.0)   -> " + StrictMath.signum(0.0));
        System.out.println("StrictMath.signum(-0.0)  -> " + StrictMath.signum(-0.0) + "，1.0 / 结果 = " + (1.0 / StrictMath.signum(-0.0)));
        System.out.println("StrictMath.signum(3.0f)  -> " + StrictMath.signum(3.0f));
        System.out.println("StrictMath.signum(-3.0f) -> " + StrictMath.signum(-3.0f));

        section("signum-special");
        System.out.println("StrictMath.signum(Double.NaN) -> " + StrictMath.signum(Double.NaN));
        System.out.println("StrictMath.signum(Float.NaN)  -> " + StrictMath.signum(Float.NaN));
        System.out.println("StrictMath.signum(Double.POSITIVE_INFINITY) -> " + StrictMath.signum(Double.POSITIVE_INFINITY));
        System.out.println("StrictMath.signum(Double.NEGATIVE_INFINITY) -> " + StrictMath.signum(Double.NEGATIVE_INFINITY));
        float zf = StrictMath.signum(-0.0f);
        System.out.println("StrictMath.signum(-0.0f) -> " + zf + "，1.0f / 结果 = " + (1.0f / zf));
    }
}
