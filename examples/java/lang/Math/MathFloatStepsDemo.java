public class MathFloatStepsDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("round-basic");
        System.out.println("Math.round(2.5)   -> " + Math.round(2.5));
        System.out.println("Math.round(-2.5)  -> " + Math.round(-2.5));
        System.out.println("Math.round(2.4)   -> " + Math.round(2.4));
        System.out.println("Math.round(-2.6)  -> " + Math.round(-2.6));
        System.out.println("Math.round(7.0)   -> " + Math.round(7.0));
        System.out.println("Math.round(2.5f)  -> " + Math.round(2.5f));
        System.out.println("Math.round(-2.5f) -> " + Math.round(-2.5f));
        System.out.println("Math.round(3.5f)  -> " + Math.round(3.5f));

        section("round-special");
        System.out.println("Math.round(Double.NaN)       -> " + Math.round(Double.NaN));
        System.out.println("Math.round(Double.POSITIVE_INFINITY) -> " + Math.round(Double.POSITIVE_INFINITY));
        System.out.println("Math.round(Double.NEGATIVE_INFINITY) -> " + Math.round(Double.NEGATIVE_INFINITY));
        System.out.println("Math.round(Float.NaN)        -> " + Math.round(Float.NaN));
        System.out.println("Math.round(Float.POSITIVE_INFINITY)  -> " + Math.round(Float.POSITIVE_INFINITY));
        System.out.println("Math.round(Float.NEGATIVE_INFINITY)  -> " + Math.round(Float.NEGATIVE_INFINITY));

        section("rint-basic");
        System.out.println("Math.rint(2.5)  -> " + Math.rint(2.5));
        System.out.println("Math.rint(3.5)  -> " + Math.rint(3.5));
        System.out.println("Math.rint(-2.5) -> " + Math.rint(-2.5));
        System.out.println("Math.rint(2.7)  -> " + Math.rint(2.7));
        System.out.println("Math.rint(-2.7) -> " + Math.rint(-2.7));
        System.out.println("Math.rint(2.0)  -> " + Math.rint(2.0));

        section("rint-special");
        System.out.println("Math.rint(Double.NaN) -> " + Math.rint(Double.NaN));
        System.out.println("Math.rint(Double.POSITIVE_INFINITY) -> " + Math.rint(Double.POSITIVE_INFINITY));
        System.out.println("Math.rint(-0.0) -> " + Math.rint(-0.0));
        System.out.println("Math.rint(0.0)  -> " + Math.rint(0.0));

        section("nextUp-basic");
        System.out.println("Math.nextUp(1.0)   -> " + Math.nextUp(1.0));
        System.out.println("Math.nextUp(-1.0)  -> " + Math.nextUp(-1.0));
        System.out.println("Math.nextUp(1.0f)  -> " + Math.nextUp(1.0f));
        System.out.println("Math.nextUp(0.0) == Double.MIN_VALUE -> " + (Math.nextUp(0.0) == Double.MIN_VALUE));
        System.out.println("Math.nextUp(-0.0) == Double.MIN_VALUE -> " + (Math.nextUp(-0.0) == Double.MIN_VALUE));
        System.out.println("Math.nextUp(0.0f) == Float.MIN_VALUE -> " + (Math.nextUp(0.0f) == Float.MIN_VALUE));

        section("nextUp-special");
        System.out.println("Math.nextUp(Double.POSITIVE_INFINITY) -> " + Math.nextUp(Double.POSITIVE_INFINITY));
        System.out.println("Math.nextUp(Double.NaN) -> " + Math.nextUp(Double.NaN));
        System.out.println("Math.nextUp(Float.NaN)  -> " + Math.nextUp(Float.NaN));

        section("nextDown-basic");
        System.out.println("Math.nextDown(1.0)  -> " + Math.nextDown(1.0));
        System.out.println("Math.nextDown(-1.0) -> " + Math.nextDown(-1.0));
        System.out.println("Math.nextDown(1.0f) -> " + Math.nextDown(1.0f));
        System.out.println("Math.nextDown(0.0) == -Double.MIN_VALUE -> " + (Math.nextDown(0.0) == -Double.MIN_VALUE));
        System.out.println("Math.nextDown(0.0f) == -Float.MIN_VALUE -> " + (Math.nextDown(0.0f) == -Float.MIN_VALUE));

        section("nextDown-special");
        System.out.println("Math.nextDown(Double.NEGATIVE_INFINITY) -> " + Math.nextDown(Double.NEGATIVE_INFINITY));
        System.out.println("Math.nextDown(Double.NaN) -> " + Math.nextDown(Double.NaN));
        System.out.println("Math.nextDown(Float.NEGATIVE_INFINITY) -> " + Math.nextDown(Float.NEGATIVE_INFINITY));

        section("nextAfter-basic");
        System.out.println("Math.nextAfter(1.0, 5.0)  -> " + Math.nextAfter(1.0, 5.0));
        System.out.println("Math.nextAfter(1.0, 0.0)  -> " + Math.nextAfter(1.0, 0.0));
        System.out.println("Math.nextAfter(1.0, 1.0)  -> " + Math.nextAfter(1.0, 1.0));
        System.out.println("Math.nextAfter(0.0, 1.0) == Double.MIN_VALUE -> " + (Math.nextAfter(0.0, 1.0) == Double.MIN_VALUE));
        double towardNeg = Math.nextAfter(0.0, -1.0);
        System.out.println("Math.nextAfter(0.0, -1.0) 打印为 " + towardNeg + "，1.0 / 结果 -> " + (1.0 / towardNeg));
        System.out.println("Math.nextAfter(1.0f, 2.0) -> " + Math.nextAfter(1.0f, 2.0));
        System.out.println("Math.nextAfter(1.0f, 1.0) -> " + Math.nextAfter(1.0f, 1.0));

        section("nextAfter-special");
        System.out.println("Math.nextAfter(Double.NaN, 1.0) -> " + Math.nextAfter(Double.NaN, 1.0));
        System.out.println("Math.nextAfter(1.0, Double.NaN) -> " + Math.nextAfter(1.0, Double.NaN));
        System.out.println("Math.nextAfter(Double.MAX_VALUE, Double.POSITIVE_INFINITY) -> " + Math.nextAfter(Double.MAX_VALUE, Double.POSITIVE_INFINITY));
        System.out.println("Math.nextAfter(Double.POSITIVE_INFINITY, 0.0) -> " + Math.nextAfter(Double.POSITIVE_INFINITY, 0.0));
        System.out.println("Math.nextAfter(Double.MIN_VALUE, 0.0) -> " + Math.nextAfter(Double.MIN_VALUE, 0.0));
        System.out.println("Math.nextAfter(Float.MAX_VALUE, Double.POSITIVE_INFINITY) -> " + Math.nextAfter(Float.MAX_VALUE, Double.POSITIVE_INFINITY));

        section("scalb-basic");
        System.out.println("Math.scalb(1.5, 3)   -> " + Math.scalb(1.5, 3));
        System.out.println("Math.scalb(8.0, -2)  -> " + Math.scalb(8.0, -2));
        System.out.println("Math.scalb(1.0, 10)  -> " + Math.scalb(1.0, 10));
        System.out.println("Math.scalb(1.0f, 4)  -> " + Math.scalb(1.0f, 4));
        System.out.println("Math.scalb(0.75f, -2) -> " + Math.scalb(0.75f, -2));

        section("scalb-special");
        System.out.println("Math.scalb(Double.NaN, 3) -> " + Math.scalb(Double.NaN, 3));
        System.out.println("Math.scalb(Double.POSITIVE_INFINITY, -3) -> " + Math.scalb(Double.POSITIVE_INFINITY, -3));
        System.out.println("Math.scalb(-0.0, 3) -> " + Math.scalb(-0.0, 3));
        System.out.println("Math.scalb(Float.NaN, 3) -> " + Math.scalb(Float.NaN, 3));
        System.out.println("Math.scalb(1.0, Integer.MAX_VALUE) -> " + Math.scalb(1.0, Integer.MAX_VALUE));
        System.out.println("Math.scalb(1.0, Integer.MIN_VALUE) -> " + Math.scalb(1.0, Integer.MIN_VALUE));
    }
}
