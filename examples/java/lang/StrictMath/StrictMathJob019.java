/** StrictMath 常用数值运算示例（Job 019）。 */
public class StrictMathJob019 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        System.out.println("StrictMath.E  -> " + StrictMath.E);
        System.out.println("StrictMath.PI -> " + StrictMath.PI);
        System.out.println("StrictMath.abs(-3.5) -> " + StrictMath.abs(-3.5));
        System.out.println("StrictMath.max(2, 5) -> " + StrictMath.max(2, 5));
        System.out.println("与 Math 一致: sin(0.5) -> " + StrictMath.sin(0.5));

        section("E-value");
        System.out.println("StrictMath.E -> " + StrictMath.E);
        System.out.println("StrictMath.log(StrictMath.E) -> " + StrictMath.log(StrictMath.E));

        section("PI-value");
        System.out.println("StrictMath.PI -> " + StrictMath.PI);
        System.out.println("StrictMath.toDegrees(StrictMath.PI) -> " + StrictMath.toDegrees(StrictMath.PI));

        section("IEEEremainder-basic");
        System.out.println("IEEEremainder(5.0, 3.0)  -> " + StrictMath.IEEEremainder(5.0, 3.0));
        System.out.println("IEEEremainder(7.0, 2.0)  -> " + StrictMath.IEEEremainder(7.0, 2.0));
        System.out.println("IEEEremainder(-5.0, 3.0) -> " + StrictMath.IEEEremainder(-5.0, 3.0));
        System.out.println("-5.0 - 3.0 * round(-5.0/3.0) -> " + (-5.0 - 3.0 * Math.rint(-5.0 / 3.0)));

        section("IEEEremainder-special");
        System.out.println("IEEEremainder(1.0, 0.0) -> " + StrictMath.IEEEremainder(1.0, 0.0));
        System.out.println("IEEEremainder(Double.NaN, 1.0) -> " + StrictMath.IEEEremainder(Double.NaN, 1.0));
        System.out.println("IEEEremainder(1.0, Double.POSITIVE_INFINITY) -> "
                + StrictMath.IEEEremainder(1.0, Double.POSITIVE_INFINITY));

        section("abs-basic");
        System.out.println("abs(-5)     -> " + StrictMath.abs(-5));
        System.out.println("abs(5L)     -> " + StrictMath.abs(5L));
        System.out.println("abs(-2.5f)  -> " + StrictMath.abs(-2.5f));
        System.out.println("abs(-3.25)  -> " + StrictMath.abs(-3.25));

        section("abs-special");
        System.out.println("abs(-0.0)   -> " + StrictMath.abs(-0.0));
        System.out.println("abs(Double.NaN) -> " + StrictMath.abs(Double.NaN));
        System.out.println("abs(Double.NEGATIVE_INFINITY) -> " + StrictMath.abs(Double.NEGATIVE_INFINITY));
        System.out.println("abs(Integer.MIN_VALUE) -> " + StrictMath.abs(Integer.MIN_VALUE));

        section("acos-basic");
        System.out.println("acos(1.0)  -> " + StrictMath.acos(1.0));
        System.out.println("acos(0.0)  -> " + StrictMath.acos(0.0));
        System.out.println("acos(-1.0) -> " + StrictMath.acos(-1.0));

        section("acos-domain");
        System.out.println("acos(2.0) -> " + StrictMath.acos(2.0));
        System.out.println("acos(Double.NaN) -> " + StrictMath.acos(Double.NaN));

        section("addExact-basic");
        System.out.println("addExact(2, 3)   -> " + StrictMath.addExact(2, 3));
        System.out.println("addExact(2L, 3L) -> " + StrictMath.addExact(2L, 3L));
        System.out.println("addExact(Integer.MAX_VALUE, 0) -> " + StrictMath.addExact(Integer.MAX_VALUE, 0));

        section("addExact-overflow");
        try {
            StrictMath.addExact(Integer.MAX_VALUE, 1);
        } catch (ArithmeticException ex) {
            System.out.println("addExact(Integer.MAX_VALUE, 1) -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        try {
            StrictMath.addExact(Long.MAX_VALUE, 1L);
        } catch (ArithmeticException ex) {
            System.out.println("addExact(Long.MAX_VALUE, 1L)    -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }

        section("asin-basic");
        System.out.println("asin(0.0)  -> " + StrictMath.asin(0.0));
        System.out.println("asin(1.0)  -> " + StrictMath.asin(1.0));
        System.out.println("asin(-1.0) -> " + StrictMath.asin(-1.0));

        section("asin-domain");
        System.out.println("asin(2.0)  -> " + StrictMath.asin(2.0));
        System.out.println("asin(-1.5) -> " + StrictMath.asin(-1.5));

        section("atan-basic");
        System.out.println("atan(0.0)  -> " + StrictMath.atan(0.0));
        System.out.println("atan(1.0)  -> " + StrictMath.atan(1.0));
        System.out.println("atan(-1.0) -> " + StrictMath.atan(-1.0));

        section("atan-basic-special");
        System.out.println("atan(Double.NaN) -> " + StrictMath.atan(Double.NaN));
        System.out.println("atan(-0.0) -> " + StrictMath.atan(-0.0));

        section("atan2-basic");
        System.out.println("atan2(1.0, 1.0)   -> " + StrictMath.atan2(1.0, 1.0));
        System.out.println("atan2(0.0, 1.0)   -> " + StrictMath.atan2(0.0, 1.0));
        System.out.println("atan2(1.0, 0.0)   -> " + StrictMath.atan2(1.0, 0.0));
        System.out.println("atan2(-1.0, -1.0) -> " + StrictMath.atan2(-1.0, -1.0));

        section("atan2-special");
        System.out.println("atan2(Double.NaN, 1.0) -> " + StrictMath.atan2(Double.NaN, 1.0));
        System.out.println("atan2(Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY) -> "
                + StrictMath.atan2(Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY));
        System.out.println("atan2(-0.0, -1.0) -> " + StrictMath.atan2(-0.0, -1.0));

        section("cbrt-basic");
        System.out.println("cbrt(27.0)  -> " + StrictMath.cbrt(27.0));
        System.out.println("cbrt(-27.0) -> " + StrictMath.cbrt(-27.0));
        System.out.println("cbrt(0.0)   -> " + StrictMath.cbrt(0.0));
        System.out.println("cbrt(-0.0)  -> " + StrictMath.cbrt(-0.0));
        System.out.println("cbrt(Double.NaN) -> " + StrictMath.cbrt(Double.NaN));

        section("ceil-basic");
        System.out.println("ceil(1.2)   -> " + StrictMath.ceil(1.2));
        System.out.println("ceil(-1.2)  -> " + StrictMath.ceil(-1.2));
        System.out.println("ceil(3.0)   -> " + StrictMath.ceil(3.0));
        System.out.println("ceil(-0.5)  -> " + StrictMath.ceil(-0.5));
        System.out.println("ceil(Double.NaN) -> " + StrictMath.ceil(Double.NaN));

        section("copySign-basic");
        System.out.println("copySign(2.5, -1.0)  -> " + StrictMath.copySign(2.5, -1.0));
        System.out.println("copySign(-2.5, 1.0)  -> " + StrictMath.copySign(-2.5, 1.0));
        System.out.println("copySign(2.5f, -1.0f) -> " + StrictMath.copySign(2.5f, -1.0f));
        System.out.println("copySign(2.5, Double.NaN) -> " + StrictMath.copySign(2.5, Double.NaN));
        System.out.println("copySign(2.5, -0.0) -> " + StrictMath.copySign(2.5, -0.0));

        section("cos-basic");
        System.out.println("cos(0.0)  -> " + StrictMath.cos(0.0));
        System.out.println("cos(StrictMath.PI) -> " + StrictMath.cos(StrictMath.PI));
        System.out.println("cos(Double.NaN) -> " + StrictMath.cos(Double.NaN));
        System.out.println("cos(Double.POSITIVE_INFINITY) -> " + StrictMath.cos(Double.POSITIVE_INFINITY));

        section("cosh-basic");
        System.out.println("cosh(0.0)  -> " + StrictMath.cosh(0.0));
        System.out.println("cosh(1.0)  -> " + StrictMath.cosh(1.0));
        System.out.println("cosh(-1.0) -> " + StrictMath.cosh(-1.0));
        System.out.println("cosh(Double.POSITIVE_INFINITY) -> " + StrictMath.cosh(Double.POSITIVE_INFINITY));
        System.out.println("cosh(Double.NaN) -> " + StrictMath.cosh(Double.NaN));

        section("exp-basic");
        System.out.println("exp(0.0)  -> " + StrictMath.exp(0.0));
        System.out.println("exp(1.0)  -> " + StrictMath.exp(1.0));
        System.out.println("exp(Double.NEGATIVE_INFINITY) -> " + StrictMath.exp(Double.NEGATIVE_INFINITY));
        System.out.println("exp(Double.NaN) -> " + StrictMath.exp(Double.NaN));

        section("expm1-basic");
        System.out.println("expm1(0.0)  -> " + StrictMath.expm1(0.0));
        System.out.println("expm1(1.0)  -> " + StrictMath.expm1(1.0));
        System.out.println("expm1(-1.0) -> " + StrictMath.expm1(-1.0));
        System.out.println("expm1(1e-10) -> " + StrictMath.expm1(1e-10));
        System.out.println("exp(1e-10) - 1.0 -> " + (StrictMath.exp(1e-10) - 1.0));

        section("floor-basic");
        System.out.println("floor(1.2)   -> " + StrictMath.floor(1.2));
        System.out.println("floor(-1.2)  -> " + StrictMath.floor(-1.2));
        System.out.println("floor(3.0)   -> " + StrictMath.floor(3.0));
        System.out.println("floor(-0.0)  -> " + StrictMath.floor(-0.0));
        System.out.println("floor(Double.NEGATIVE_INFINITY) -> " + StrictMath.floor(Double.NEGATIVE_INFINITY));

        section("floorDiv-basic");
        System.out.println("floorDiv(7, 2)   -> " + StrictMath.floorDiv(7, 2));
        System.out.println("floorDiv(-7, 2)  -> " + StrictMath.floorDiv(-7, 2));
        System.out.println("floorDiv(7, -2)  -> " + StrictMath.floorDiv(7, -2));
        System.out.println("-7 / 2 (普通除法) -> " + (-7 / 2));
        System.out.println("floorDiv(7L, 2L) -> " + StrictMath.floorDiv(7L, 2L));

        section("floorDiv-special");
        try {
            StrictMath.floorDiv(1, 0);
        } catch (ArithmeticException ex) {
            System.out.println("floorDiv(1, 0) -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        System.out.println("floorDiv(Integer.MIN_VALUE, -1) -> "
                + StrictMath.floorDiv(Integer.MIN_VALUE, -1));

        section("floorMod-basic");
        System.out.println("floorMod(7, 3)   -> " + StrictMath.floorMod(7, 3));
        System.out.println("floorMod(-7, 3)  -> " + StrictMath.floorMod(-7, 3));
        System.out.println("floorMod(7, -3)  -> " + StrictMath.floorMod(7, -3));
        System.out.println("-7 % 3 (余数运算符) -> " + (-7 % 3));
        System.out.println("floorMod(7L, 3L) -> " + StrictMath.floorMod(7L, 3L));

        section("floorMod-special");
        try {
            StrictMath.floorMod(1, 0);
        } catch (ArithmeticException ex) {
            System.out.println("floorMod(1, 0) -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        System.out.println("floorMod(-1, Integer.MIN_VALUE) -> "
                + StrictMath.floorMod(-1, Integer.MIN_VALUE));

        section("getExponent-basic");
        System.out.println("getExponent(8.0)  -> " + StrictMath.getExponent(8.0));
        System.out.println("getExponent(1.0)  -> " + StrictMath.getExponent(1.0));
        System.out.println("getExponent(0.5)  -> " + StrictMath.getExponent(0.5));
        System.out.println("getExponent(8.0f) -> " + StrictMath.getExponent(8.0f));
        System.out.println("getExponent(0.0)  -> " + StrictMath.getExponent(0.0));
        System.out.println("getExponent(Double.NaN) -> " + StrictMath.getExponent(Double.NaN));

        section("hypot-basic");
        System.out.println("hypot(3.0, 4.0) -> " + StrictMath.hypot(3.0, 4.0));
        System.out.println("hypot(5.0, 0.0) -> " + StrictMath.hypot(5.0, 0.0));
        System.out.println("hypot(1e200, 1e200) -> " + StrictMath.hypot(1e200, 1e200));
        System.out.println("sqrt(1e200*1e200 + 1e200*1e200) -> "
                + StrictMath.sqrt(1e200 * 1e200 + 1e200 * 1e200));

        section("hypot-special");
        System.out.println("hypot(Double.POSITIVE_INFINITY, Double.NaN) -> "
                + StrictMath.hypot(Double.POSITIVE_INFINITY, Double.NaN));
        System.out.println("hypot(Double.NaN, 1.0) -> " + StrictMath.hypot(Double.NaN, 1.0));

        section("log-basic");
        System.out.println("log(1.0)  -> " + StrictMath.log(1.0));
        System.out.println("log(StrictMath.E) -> " + StrictMath.log(StrictMath.E));
        System.out.println("log(0.0)  -> " + StrictMath.log(0.0));
        System.out.println("log(-1.0) -> " + StrictMath.log(-1.0));
        System.out.println("log(Double.POSITIVE_INFINITY) -> " + StrictMath.log(Double.POSITIVE_INFINITY));
    }
}
