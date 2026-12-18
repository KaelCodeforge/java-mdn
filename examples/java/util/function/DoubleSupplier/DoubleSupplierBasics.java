import java.util.function.DoubleSupplier;

/** DoubleSupplier：无参、返回 double 的供应函数，包括常量与带状态的实现 */
public class DoubleSupplierBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        DoubleSupplier pi = () -> 3.14;
        System.out.println("pi.getAsDouble(): " + pi.getAsDouble());

        section("get-as-double-basic");
        DoubleSupplier oneThird = () -> 1.0 / 3.0;
        System.out.println("oneThird.getAsDouble(): " + oneThird.getAsDouble());
        DoubleSupplier max = () -> Double.MAX_VALUE;
        System.out.println("MAX_VALUE: " + max.getAsDouble());

        section("get-as-double-stateful");
        DoubleSupplier countdown = new DoubleSupplier() {
            private double next = 2.5;

            @Override
            public double getAsDouble() {
                double current = next;
                next -= 0.5;
                return current;
            }
        };
        System.out.println("连续三次: " + countdown.getAsDouble() + ", "
                + countdown.getAsDouble() + ", " + countdown.getAsDouble());

        section("get-as-double-special");
        DoubleSupplier nan = () -> Double.NaN;
        DoubleSupplier infinity = () -> 1.0 / 0.0;
        System.out.println("nan.getAsDouble(): " + nan.getAsDouble());
        System.out.println("isNaN: " + Double.isNaN(nan.getAsDouble()));
        System.out.println("infinity.getAsDouble(): " + infinity.getAsDouble());
    }
}
