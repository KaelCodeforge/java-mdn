public class StrictMathFloatStepsDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static String bits(double d) {
        return Double.toHexString(d);
    }

    static String fbits(float f) {
        return Float.toHexString(f);
    }

    public static void main(String[] args) {
        section("nextAfter-basic");
        System.out.println("StrictMath.nextAfter(1.0, 2.0)  -> " + bits(StrictMath.nextAfter(1.0, 2.0)));
        System.out.println("StrictMath.nextAfter(1.0, 0.0)  -> " + bits(StrictMath.nextAfter(1.0, 0.0)));
        System.out.println("StrictMath.nextAfter(1.0, 1.0)  -> " + bits(StrictMath.nextAfter(1.0, 1.0)));
        System.out.println("StrictMath.nextAfter(10.0, -5.0) -> " + bits(StrictMath.nextAfter(10.0, -5.0)));
        System.out.println("StrictMath.nextAfter(1.0f, 2.0) -> " + fbits(StrictMath.nextAfter(1.0f, 2.0)));

        section("nextAfter-special");
        System.out.println("StrictMath.nextAfter(Double.NaN, 1.0) -> " + StrictMath.nextAfter(Double.NaN, 1.0));
        System.out.println("StrictMath.nextAfter(1.0, Double.NaN) -> " + StrictMath.nextAfter(1.0, Double.NaN));
        System.out.println("StrictMath.nextAfter(0.0, -0.0) -> " + bits(StrictMath.nextAfter(0.0, -0.0)));
        System.out.println("StrictMath.nextAfter(-0.0, 0.0) -> " + bits(StrictMath.nextAfter(-0.0, 0.0)));
        System.out.println("StrictMath.nextAfter(Double.MIN_VALUE, 0.0) -> " + bits(StrictMath.nextAfter(Double.MIN_VALUE, 0.0)));
        System.out.println("StrictMath.nextAfter(Double.POSITIVE_INFINITY, 0.0) -> " + bits(StrictMath.nextAfter(Double.POSITIVE_INFINITY, 0.0)));
        System.out.println("StrictMath.nextAfter(Double.MAX_VALUE, Double.POSITIVE_INFINITY) -> " + StrictMath.nextAfter(Double.MAX_VALUE, Double.POSITIVE_INFINITY));
        System.out.println("StrictMath.nextAfter(Float.MIN_VALUE, 0.0) -> " + fbits(StrictMath.nextAfter(Float.MIN_VALUE, 0.0)));

        section("nextDown-basic");
        System.out.println("StrictMath.nextDown(1.0)  -> " + bits(StrictMath.nextDown(1.0)));
        System.out.println("StrictMath.nextDown(0.0)  -> " + bits(StrictMath.nextDown(0.0)));
        System.out.println("StrictMath.nextDown(0.5)  -> " + bits(StrictMath.nextDown(0.5)));
        System.out.println("StrictMath.nextDown(1.0f) -> " + fbits(StrictMath.nextDown(1.0f)));

        section("nextDown-special");
        System.out.println("StrictMath.nextDown(Double.NaN) -> " + StrictMath.nextDown(Double.NaN));
        System.out.println("StrictMath.nextDown(Double.NEGATIVE_INFINITY) -> " + StrictMath.nextDown(Double.NEGATIVE_INFINITY));
        System.out.println("StrictMath.nextDown(Double.MIN_VALUE) -> " + bits(StrictMath.nextDown(Double.MIN_VALUE)) + "，1.0 / 结果 = " + (1.0 / StrictMath.nextDown(Double.MIN_VALUE)));
        System.out.println("StrictMath.nextDown(-0.0) -> " + bits(StrictMath.nextDown(-0.0)));
        System.out.println("等价于 nextAfter(x, NEGATIVE_INFINITY) -> " + (StrictMath.nextDown(1.0) == StrictMath.nextAfter(1.0, Double.NEGATIVE_INFINITY)));
        System.out.println("StrictMath.nextDown(Float.NaN) -> " + StrictMath.nextDown(Float.NaN));

        section("nextUp-basic");
        System.out.println("StrictMath.nextUp(1.0)  -> " + bits(StrictMath.nextUp(1.0)));
        System.out.println("StrictMath.nextUp(0.0)  -> " + bits(StrictMath.nextUp(0.0)));
        System.out.println("StrictMath.nextUp(0.5)  -> " + bits(StrictMath.nextUp(0.5)));
        System.out.println("StrictMath.nextUp(1.0f) -> " + fbits(StrictMath.nextUp(1.0f)));

        section("nextUp-special");
        System.out.println("StrictMath.nextUp(Double.NaN) -> " + StrictMath.nextUp(Double.NaN));
        System.out.println("StrictMath.nextUp(Double.POSITIVE_INFINITY) -> " + StrictMath.nextUp(Double.POSITIVE_INFINITY));
        System.out.println("StrictMath.nextUp(-0.0) -> " + StrictMath.nextUp(-0.0));
        System.out.println("StrictMath.nextUp(Double.MAX_VALUE) -> " + StrictMath.nextUp(Double.MAX_VALUE));
        System.out.println("等价于 nextAfter(x, POSITIVE_INFINITY) -> " + (StrictMath.nextUp(1.0) == StrictMath.nextAfter(1.0, Double.POSITIVE_INFINITY)));
        System.out.println("StrictMath.nextUp(Float.NaN) -> " + StrictMath.nextUp(Float.NaN));

        section("rint-basic");
        System.out.println("StrictMath.rint(1.4)  -> " + StrictMath.rint(1.4));
        System.out.println("StrictMath.rint(1.6)  -> " + StrictMath.rint(1.6));
        System.out.println("StrictMath.rint(-1.5) -> " + StrictMath.rint(-1.5));
        System.out.println("StrictMath.rint(2.5)  -> " + StrictMath.rint(2.5));
        System.out.println("StrictMath.rint(3.5)  -> " + StrictMath.rint(3.5));
        System.out.println("StrictMath.rint(3.0)  -> " + StrictMath.rint(3.0));

        section("rint-special");
        System.out.println("StrictMath.rint(Double.NaN) -> " + StrictMath.rint(Double.NaN));
        System.out.println("StrictMath.rint(Double.POSITIVE_INFINITY) -> " + StrictMath.rint(Double.POSITIVE_INFINITY));
        System.out.println("StrictMath.rint(-0.4) -> " + StrictMath.rint(-0.4) + "，1.0 / 结果 = " + (1.0 / StrictMath.rint(-0.4)));
        System.out.println("StrictMath.rint(-0.0) -> " + StrictMath.rint(-0.0) + "，1.0 / 结果 = " + (1.0 / StrictMath.rint(-0.0)));

        section("round-basic");
        System.out.println("StrictMath.round(1.4)   -> " + StrictMath.round(1.4));
        System.out.println("StrictMath.round(1.5)   -> " + StrictMath.round(1.5));
        System.out.println("StrictMath.round(2.5)   -> " + StrictMath.round(2.5));
        System.out.println("StrictMath.round(-1.5)  -> " + StrictMath.round(-1.5));
        System.out.println("StrictMath.round(-1.6)  -> " + StrictMath.round(-1.6));
        System.out.println("StrictMath.round(2.5f)  -> " + StrictMath.round(2.5f));

        section("round-special");
        System.out.println("StrictMath.round(Double.NaN) -> " + StrictMath.round(Double.NaN));
        System.out.println("StrictMath.round(Float.NaN)  -> " + StrictMath.round(Float.NaN));
        System.out.println("StrictMath.round(Double.POSITIVE_INFINITY) -> " + StrictMath.round(Double.POSITIVE_INFINITY));
        System.out.println("StrictMath.round(Double.NEGATIVE_INFINITY) -> " + StrictMath.round(Double.NEGATIVE_INFINITY));
        System.out.println("StrictMath.round(Float.MAX_VALUE) -> " + StrictMath.round(Float.MAX_VALUE));
        System.out.println("StrictMath.round(Double.MAX_VALUE) -> " + StrictMath.round(Double.MAX_VALUE));

        section("scalb-basic");
        System.out.println("StrictMath.scalb(1.0, 10)   -> " + StrictMath.scalb(1.0, 10));
        System.out.println("StrictMath.scalb(1.0, -3)   -> " + StrictMath.scalb(1.0, -3));
        System.out.println("StrictMath.scalb(0.75, 2)   -> " + StrictMath.scalb(0.75, 2));
        System.out.println("StrictMath.scalb(1.5f, 3)   -> " + StrictMath.scalb(1.5f, 3));
        System.out.println("StrictMath.scalb(6.0f, -1)  -> " + StrictMath.scalb(6.0f, -1));

        section("scalb-special");
        System.out.println("StrictMath.scalb(Double.NaN, 3) -> " + StrictMath.scalb(Double.NaN, 3));
        System.out.println("StrictMath.scalb(Double.NEGATIVE_INFINITY, 3) -> " + StrictMath.scalb(Double.NEGATIVE_INFINITY, 3));
        System.out.println("StrictMath.scalb(-0.0, 3) -> " + StrictMath.scalb(-0.0, 3) + "，1.0 / 结果 = " + (1.0 / StrictMath.scalb(-0.0, 3)));
        System.out.println("StrictMath.scalb(1.0, 1024) -> " + StrictMath.scalb(1.0, 1024));
        System.out.println("StrictMath.scalb(Double.MIN_VALUE, -1) -> " + StrictMath.scalb(Double.MIN_VALUE, -1));
        System.out.println("StrictMath.scalb(Float.MAX_VALUE, 1) -> " + StrictMath.scalb(Float.MAX_VALUE, 1));
        System.out.println("StrictMath.scalb(Float.MIN_VALUE, -1) -> " + StrictMath.scalb(Float.MIN_VALUE, -1));
    }
}
