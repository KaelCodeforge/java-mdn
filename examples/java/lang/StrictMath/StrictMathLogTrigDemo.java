public class StrictMathLogTrigDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("log10-basic");
        System.out.println("StrictMath.log10(1000.0) -> " + StrictMath.log10(1000.0));
        System.out.println("StrictMath.log10(0.01)   -> " + StrictMath.log10(0.01));
        System.out.println("StrictMath.log10(1.0)    -> " + StrictMath.log10(1.0));
        System.out.println("StrictMath.log10(2.0)    -> " + StrictMath.log10(2.0));

        section("log10-special");
        System.out.println("StrictMath.log10(0.0)  -> " + StrictMath.log10(0.0));
        System.out.println("StrictMath.log10(-0.0) -> " + StrictMath.log10(-0.0));
        System.out.println("StrictMath.log10(-1.0) -> " + StrictMath.log10(-1.0));
        System.out.println("StrictMath.log10(Double.NaN) -> " + StrictMath.log10(Double.NaN));
        System.out.println("StrictMath.log10(Double.POSITIVE_INFINITY) -> " + StrictMath.log10(Double.POSITIVE_INFINITY));

        section("log1p-basic");
        System.out.println("StrictMath.log1p(0.0) -> " + StrictMath.log1p(0.0));
        System.out.println("StrictMath.log1p(Math.E - 1.0) -> " + StrictMath.log1p(Math.E - 1.0));
        double tiny = 1e-16;
        System.out.println("x = 1e-16：StrictMath.log(1.0 + x) -> " + StrictMath.log(1.0 + tiny));
        System.out.println("x = 1e-16：StrictMath.log1p(x)     -> " + StrictMath.log1p(tiny));

        section("log1p-special");
        System.out.println("StrictMath.log1p(-1.0) -> " + StrictMath.log1p(-1.0));
        System.out.println("StrictMath.log1p(-2.0) -> " + StrictMath.log1p(-2.0));
        System.out.println("StrictMath.log1p(-0.0) -> " + StrictMath.log1p(-0.0));
        System.out.println("StrictMath.log1p(Double.POSITIVE_INFINITY) -> " + StrictMath.log1p(Double.POSITIVE_INFINITY));

        section("pow-basic");
        System.out.println("StrictMath.pow(2.0, 10.0) -> " + StrictMath.pow(2.0, 10.0));
        System.out.println("StrictMath.pow(9.0, 0.5)  -> " + StrictMath.pow(9.0, 0.5));
        System.out.println("StrictMath.pow(2.0, -2.0) -> " + StrictMath.pow(2.0, -2.0));
        System.out.println("StrictMath.pow(10.0, 3.0) -> " + StrictMath.pow(10.0, 3.0));

        section("pow-special");
        System.out.println("StrictMath.pow(2.0, 0.0)  -> " + StrictMath.pow(2.0, 0.0));
        System.out.println("StrictMath.pow(0.0, 0.0)  -> " + StrictMath.pow(0.0, 0.0));
        System.out.println("StrictMath.pow(-2.0, 3.0) -> " + StrictMath.pow(-2.0, 3.0));
        System.out.println("StrictMath.pow(-2.0, 2.0) -> " + StrictMath.pow(-2.0, 2.0));
        System.out.println("StrictMath.pow(-2.0, 0.5) -> " + StrictMath.pow(-2.0, 0.5));
        System.out.println("StrictMath.pow(1.0, Double.POSITIVE_INFINITY) -> " + StrictMath.pow(1.0, Double.POSITIVE_INFINITY));
        System.out.println("StrictMath.pow(2.0, Double.POSITIVE_INFINITY) -> " + StrictMath.pow(2.0, Double.POSITIVE_INFINITY));
        System.out.println("StrictMath.pow(0.5, Double.POSITIVE_INFINITY) -> " + StrictMath.pow(0.5, Double.POSITIVE_INFINITY));

        section("sqrt-basic");
        System.out.println("StrictMath.sqrt(16.0) -> " + StrictMath.sqrt(16.0));
        System.out.println("StrictMath.sqrt(2.0)  -> " + StrictMath.sqrt(2.0));
        System.out.println("StrictMath.sqrt(0.0)  -> " + StrictMath.sqrt(0.0));
        System.out.println("StrictMath.sqrt(-0.0) -> " + StrictMath.sqrt(-0.0));

        section("sqrt-special");
        System.out.println("StrictMath.sqrt(-4.0) -> " + StrictMath.sqrt(-4.0));
        System.out.println("StrictMath.sqrt(Double.NaN) -> " + StrictMath.sqrt(Double.NaN));
        System.out.println("StrictMath.sqrt(Double.POSITIVE_INFINITY) -> " + StrictMath.sqrt(Double.POSITIVE_INFINITY));

        section("sin-basic");
        System.out.println("StrictMath.sin(0.0)           -> " + StrictMath.sin(0.0));
        System.out.println("StrictMath.sin(StrictMath.PI / 2) -> " + StrictMath.sin(StrictMath.PI / 2));
        System.out.println("StrictMath.sin(StrictMath.PI / 6) -> " + StrictMath.sin(StrictMath.PI / 6));

        section("sin-special");
        System.out.println("StrictMath.sin(-0.0) -> " + StrictMath.sin(-0.0));
        System.out.println("StrictMath.sin(Double.NaN) -> " + StrictMath.sin(Double.NaN));
        System.out.println("StrictMath.sin(Double.POSITIVE_INFINITY) -> " + StrictMath.sin(Double.POSITIVE_INFINITY));

        section("tan-basic");
        System.out.println("StrictMath.tan(0.0)           -> " + StrictMath.tan(0.0));
        System.out.println("StrictMath.tan(StrictMath.PI / 4) -> " + StrictMath.tan(StrictMath.PI / 4));
        System.out.println("StrictMath.tan(-0.0)          -> " + StrictMath.tan(-0.0));

        section("tan-special");
        System.out.println("StrictMath.tan(Double.NaN) -> " + StrictMath.tan(Double.NaN));
        System.out.println("StrictMath.tan(Double.POSITIVE_INFINITY) -> " + StrictMath.tan(Double.POSITIVE_INFINITY));
        System.out.println("StrictMath.tan(Double.NEGATIVE_INFINITY) -> " + StrictMath.tan(Double.NEGATIVE_INFINITY));

        section("sinh-basic");
        System.out.println("StrictMath.sinh(0.0)  -> " + StrictMath.sinh(0.0));
        System.out.println("StrictMath.sinh(1.0)  -> " + StrictMath.sinh(1.0));
        System.out.println("StrictMath.sinh(-1.0) -> " + StrictMath.sinh(-1.0));
        System.out.println("StrictMath.sinh(-0.0) -> " + StrictMath.sinh(-0.0));

        section("sinh-special");
        System.out.println("StrictMath.sinh(Double.NaN) -> " + StrictMath.sinh(Double.NaN));
        System.out.println("StrictMath.sinh(Double.POSITIVE_INFINITY) -> " + StrictMath.sinh(Double.POSITIVE_INFINITY));
        System.out.println("StrictMath.sinh(Double.NEGATIVE_INFINITY) -> " + StrictMath.sinh(Double.NEGATIVE_INFINITY));

        section("tanh-basic");
        System.out.println("StrictMath.tanh(0.0)  -> " + StrictMath.tanh(0.0));
        System.out.println("StrictMath.tanh(1.0)  -> " + StrictMath.tanh(1.0));
        System.out.println("StrictMath.tanh(-1.0) -> " + StrictMath.tanh(-1.0));
        System.out.println("StrictMath.tanh(-0.0) -> " + StrictMath.tanh(-0.0));

        section("tanh-special");
        System.out.println("StrictMath.tanh(Double.NaN) -> " + StrictMath.tanh(Double.NaN));
        System.out.println("StrictMath.tanh(Double.POSITIVE_INFINITY) -> " + StrictMath.tanh(Double.POSITIVE_INFINITY));
        System.out.println("StrictMath.tanh(Double.NEGATIVE_INFINITY) -> " + StrictMath.tanh(Double.NEGATIVE_INFINITY));

        section("toDegrees-basic");
        System.out.println("StrictMath.toDegrees(StrictMath.PI)      -> " + StrictMath.toDegrees(StrictMath.PI));
        System.out.println("StrictMath.toDegrees(StrictMath.PI / 2)  -> " + StrictMath.toDegrees(StrictMath.PI / 2));
        System.out.println("StrictMath.toDegrees(1.0)                -> " + StrictMath.toDegrees(1.0));
        System.out.println("StrictMath.toDegrees(0.0)                -> " + StrictMath.toDegrees(0.0));
        System.out.println("StrictMath.toDegrees(Double.NaN)         -> " + StrictMath.toDegrees(Double.NaN));

        section("toDegrees-roundtrip");
        System.out.println("cos(toRadians(90.0)) -> " + StrictMath.cos(StrictMath.toRadians(90.0)));
        System.out.println("toRadians(toDegrees(1.0)) -> " + StrictMath.toRadians(StrictMath.toDegrees(1.0)));
        System.out.println("StrictMath.toDegrees(StrictMath.toRadians(180.0)) -> " + StrictMath.toDegrees(StrictMath.toRadians(180.0)));
    }
}
