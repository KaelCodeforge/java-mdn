public class MathMinMaxSignumDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("max-basic");
        System.out.println("Math.max(3, 7)         -> " + Math.max(3, 7));
        System.out.println("Math.max(-1, -5)       -> " + Math.max(-1, -5));
        System.out.println("Math.max(3L, 7L)       -> " + Math.max(3L, 7L));
        System.out.println("Math.max(1.5f, 2.5f)   -> " + Math.max(1.5f, 2.5f));
        System.out.println("Math.max(1.5, 2.5)     -> " + Math.max(1.5, 2.5));
        System.out.println("Math.max(4, 4)         -> " + Math.max(4, 4));

        section("max-nan-zero");
        System.out.println("Math.max(Double.NaN, 1.0) -> " + Math.max(Double.NaN, 1.0));
        System.out.println("Math.max(1.0, Double.NaN) -> " + Math.max(1.0, Double.NaN));
        System.out.println("Math.max(Float.NaN, 1.0f) -> " + Math.max(Float.NaN, 1.0f));
        double maxPosZero = Math.max(-0.0, 0.0);
        System.out.println("Math.max(-0.0, 0.0) 打印为 " + maxPosZero + "，1.0 / 结果 -> " + (1.0 / maxPosZero));
        float maxPosZeroF = Math.max(-0.0f, 0.0f);
        System.out.println("Math.max(-0.0f, 0.0f) 1.0f / 结果 -> " + (1.0f / maxPosZeroF));

        section("min-basic");
        System.out.println("Math.min(3, 7)         -> " + Math.min(3, 7));
        System.out.println("Math.min(-1, -5)       -> " + Math.min(-1, -5));
        System.out.println("Math.min(3L, 7L)       -> " + Math.min(3L, 7L));
        System.out.println("Math.min(1.5f, 2.5f)   -> " + Math.min(1.5f, 2.5f));
        System.out.println("Math.min(1.5, 2.5)     -> " + Math.min(1.5, 2.5));

        section("min-nan-zero");
        System.out.println("Math.min(Double.NaN, 1.0) -> " + Math.min(Double.NaN, 1.0));
        System.out.println("Math.min(1.0, Float.NaN)  -> " + Math.min(1.0, Float.NaN));
        double minNegZero = Math.min(0.0, -0.0);
        System.out.println("Math.min(0.0, -0.0) 打印为 " + minNegZero + "，1.0 / 结果 -> " + (1.0 / minNegZero));
        float minNegZeroF = Math.min(0.0f, -0.0f);
        System.out.println("Math.min(0.0f, -0.0f) 1.0f / 结果 -> " + (1.0f / minNegZeroF));

        section("signum-basic");
        System.out.println("Math.signum(3.5)  -> " + Math.signum(3.5));
        System.out.println("Math.signum(-2.0) -> " + Math.signum(-2.0));
        System.out.println("Math.signum(0.0)  -> " + Math.signum(0.0));
        System.out.println("Math.signum(-0.0) -> " + Math.signum(-0.0));
        System.out.println("Math.signum(-0.0f) -> " + Math.signum(-0.0f));
        System.out.println("Math.signum(0.25f) -> " + Math.signum(0.25f));
        System.out.println("Math.signum(Double.NaN) -> " + Math.signum(Double.NaN));
        System.out.println("Math.signum(Float.NaN)  -> " + Math.signum(Float.NaN));
    }
}
