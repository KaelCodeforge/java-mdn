public class MathLogTrigDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("log-basic");
        System.out.println("Math.log(1.0) -> " + Math.log(1.0));
        System.out.println("Math.log(Math.E) -> " + Math.log(Math.E));
        System.out.println("Math.log(10.0) -> " + Math.log(10.0));

        section("log-special");
        System.out.println("Math.log(0.0) -> " + Math.log(0.0));
        System.out.println("Math.log(-0.0) -> " + Math.log(-0.0));
        System.out.println("Math.log(-1.0) -> " + Math.log(-1.0));
        System.out.println("Math.log(Double.NaN) -> " + Math.log(Double.NaN));
        System.out.println("Math.log(Double.POSITIVE_INFINITY) -> " + Math.log(Double.POSITIVE_INFINITY));

        section("log10-basic");
        System.out.println("Math.log10(1000.0) -> " + Math.log10(1000.0));
        System.out.println("Math.log10(0.01)   -> " + Math.log10(0.01));
        System.out.println("Math.log10(1.0)    -> " + Math.log10(1.0));

        section("log10-special");
        System.out.println("Math.log10(0.0) -> " + Math.log10(0.0));
        System.out.println("Math.log10(-1.0) -> " + Math.log10(-1.0));
        System.out.println("Math.log10(Double.NaN) -> " + Math.log10(Double.NaN));
        System.out.println("Math.log10(Double.POSITIVE_INFINITY) -> " + Math.log10(Double.POSITIVE_INFINITY));

        section("log1p-basic");
        System.out.println("Math.log1p(0.0) -> " + Math.log1p(0.0));
        System.out.println("Math.log1p(Math.E - 1.0) -> " + Math.log1p(Math.E - 1.0));
        double tiny = 1e-16;
        System.out.println("x = 1e-16：Math.log(1.0 + x) -> " + Math.log(1.0 + tiny));
        System.out.println("x = 1e-16：Math.log1p(x)     -> " + Math.log1p(tiny));

        section("log1p-special");
        System.out.println("Math.log1p(-1.0) -> " + Math.log1p(-1.0));
        System.out.println("Math.log1p(-2.0) -> " + Math.log1p(-2.0));
        System.out.println("Math.log1p(-0.0) -> " + Math.log1p(-0.0));
        System.out.println("Math.log1p(Double.POSITIVE_INFINITY) -> " + Math.log1p(Double.POSITIVE_INFINITY));

        section("pow-basic");
        System.out.println("Math.pow(2.0, 10.0)  -> " + Math.pow(2.0, 10.0));
        System.out.println("Math.pow(9.0, 0.5)   -> " + Math.pow(9.0, 0.5));
        System.out.println("Math.pow(2.0, -2.0)  -> " + Math.pow(2.0, -2.0));
        System.out.println("Math.pow(10.0, 3.0)  -> " + Math.pow(10.0, 3.0));

        section("pow-special");
        System.out.println("Math.pow(2.0, 0.0) -> " + Math.pow(2.0, 0.0));
        System.out.println("Math.pow(0.0, 0.0) -> " + Math.pow(0.0, 0.0));
        System.out.println("Math.pow(-2.0, 3.0) -> " + Math.pow(-2.0, 3.0));
        System.out.println("Math.pow(-2.0, 0.5) -> " + Math.pow(-2.0, 0.5));
        System.out.println("Math.pow(1.0, Double.POSITIVE_INFINITY) -> " + Math.pow(1.0, Double.POSITIVE_INFINITY));
        System.out.println("Math.pow(2.0, Double.POSITIVE_INFINITY) -> " + Math.pow(2.0, Double.POSITIVE_INFINITY));
        System.out.println("Math.pow(0.5, Double.POSITIVE_INFINITY) -> " + Math.pow(0.5, Double.POSITIVE_INFINITY));

        section("sqrt-basic");
        System.out.println("Math.sqrt(16.0) -> " + Math.sqrt(16.0));
        System.out.println("Math.sqrt(2.0)  -> " + Math.sqrt(2.0));
        System.out.println("Math.sqrt(0.0)  -> " + Math.sqrt(0.0));
        System.out.println("Math.sqrt(-0.0) -> " + Math.sqrt(-0.0));

        section("sqrt-special");
        System.out.println("Math.sqrt(-4.0) -> " + Math.sqrt(-4.0));
        System.out.println("Math.sqrt(Double.NaN) -> " + Math.sqrt(Double.NaN));
        System.out.println("Math.sqrt(Double.POSITIVE_INFINITY) -> " + Math.sqrt(Double.POSITIVE_INFINITY));

        section("sin-basic");
        System.out.println("Math.sin(0.0)      -> " + Math.sin(0.0));
        System.out.println("Math.sin(Math.PI / 2) -> " + Math.sin(Math.PI / 2));
        System.out.println("Math.sin(Math.PI / 6) -> " + Math.sin(Math.PI / 6));

        section("sin-special");
        System.out.println("Math.sin(-0.0) -> " + Math.sin(-0.0));
        System.out.println("Math.sin(Double.NaN) -> " + Math.sin(Double.NaN));
        System.out.println("Math.sin(Double.POSITIVE_INFINITY) -> " + Math.sin(Double.POSITIVE_INFINITY));

        section("tan-basic");
        System.out.println("Math.tan(0.0)      -> " + Math.tan(0.0));
        System.out.println("Math.tan(Math.PI / 4) -> " + Math.tan(Math.PI / 4));
        System.out.println("Math.tan(-0.0) -> " + Math.tan(-0.0));

        section("tan-special");
        System.out.println("Math.tan(Double.NaN) -> " + Math.tan(Double.NaN));
        System.out.println("Math.tan(Double.POSITIVE_INFINITY) -> " + Math.tan(Double.POSITIVE_INFINITY));
        System.out.println("Math.tan(Double.NEGATIVE_INFINITY) -> " + Math.tan(Double.NEGATIVE_INFINITY));

        section("sinh-basic");
        System.out.println("Math.sinh(0.0)  -> " + Math.sinh(0.0));
        System.out.println("Math.sinh(1.0)  -> " + Math.sinh(1.0));
        System.out.println("Math.sinh(-0.0) -> " + Math.sinh(-0.0));

        section("sinh-special");
        System.out.println("Math.sinh(Double.NaN) -> " + Math.sinh(Double.NaN));
        System.out.println("Math.sinh(Double.POSITIVE_INFINITY) -> " + Math.sinh(Double.POSITIVE_INFINITY));
        System.out.println("Math.sinh(Double.NEGATIVE_INFINITY) -> " + Math.sinh(Double.NEGATIVE_INFINITY));
    }
}
