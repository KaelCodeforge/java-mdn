/** Math 的一组数值方法：双曲正切、角度换算、long 到 int 的精确转换、ulp。 */
public class MathJob017 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("tanh-basic");
        System.out.println("tanh(0.0)  = " + Math.tanh(0.0));
        System.out.println("tanh(-0.0) = " + Math.tanh(-0.0));
        System.out.println("tanh(1.0) 约 " + (Math.round(Math.tanh(1.0) * 10000) / 10000.0));
        System.out.println("tanh(-1.0) == -tanh(1.0): " + (Math.tanh(-1.0) == -Math.tanh(1.0)));
        System.out.println("tanh(20.0) 饱和到 1.0: " + Math.tanh(20.0));
        System.out.println("|tanh(x)| <= 1: " + (Math.abs(Math.tanh(1.0)) <= 1.0));

        section("tanh-special");
        System.out.println("tanh(NaN)  = " + Math.tanh(Double.NaN));
        System.out.println("tanh(+Inf) = " + Math.tanh(Double.POSITIVE_INFINITY));
        System.out.println("tanh(-Inf) = " + Math.tanh(Double.NEGATIVE_INFINITY));
        System.out.println("tanh(-0.0) 保留负号: " + (Double.doubleToRawLongBits(Math.tanh(-0.0)) < 0));

        section("toRadians-basic");
        System.out.println("toRadians(180.0) == Math.PI: " + (Math.toRadians(180.0) == Math.PI));
        System.out.println("toRadians(90.0)  == Math.PI / 2: " + (Math.toRadians(90.0) == Math.PI / 2));
        System.out.println("toRadians(360.0) == 2 * Math.PI: " + (Math.toRadians(360.0) == 2 * Math.PI));
        System.out.println("toRadians(0.0)  = " + Math.toRadians(0.0));
        System.out.println("toRadians(-45.0) 约 " + (Math.round(Math.toRadians(-45.0) * 10000) / 10000.0));
        System.out.println("cos(toRadians(90.0)) 精确等于 0.0? " + (Math.cos(Math.toRadians(90.0)) == 0.0));

        section("toDegrees-basic");
        System.out.println("toDegrees(Math.PI) = " + Math.toDegrees(Math.PI));
        System.out.println("toDegrees(Math.PI / 2) = " + Math.toDegrees(Math.PI / 2));
        System.out.println("toDegrees(Math.PI / 6) 约 " + (Math.round(Math.toDegrees(Math.PI / 6) * 10000) / 10000.0));
        System.out.println("toDegrees(0.0) = " + Math.toDegrees(0.0));
        System.out.println("toDegrees(toRadians(37.5)) 约 " + (Math.round(Math.toDegrees(Math.toRadians(37.5)) * 10000) / 10000.0));
        System.out.println("cos(toRadians(90.0)) 精确等于 0.0? " + (Math.cos(Math.toRadians(90.0)) == 0.0));

        section("toIntExact-basic");
        System.out.println("toIntExact(0L)                = " + Math.toIntExact(0L));
        System.out.println("toIntExact(42L)               = " + Math.toIntExact(42L));
        System.out.println("toIntExact(-1L)               = " + Math.toIntExact(-1L));
        System.out.println("toIntExact(Integer.MAX_VALUE) = " + Math.toIntExact(Integer.MAX_VALUE));
        System.out.println("toIntExact(Integer.MIN_VALUE) = " + Math.toIntExact(Integer.MIN_VALUE));

        section("toIntExact-overflow");
        long justOver = (long) Integer.MAX_VALUE + 1L;
        try {
            Math.toIntExact(justOver);
        } catch (ArithmeticException e) {
            System.out.println("MAX_VALUE + 1 抛: " + e.getClass().getName() + "，消息: " + e.getMessage());
        }
        long justUnder = (long) Integer.MIN_VALUE - 1L;
        try {
            Math.toIntExact(justUnder);
        } catch (ArithmeticException e) {
            System.out.println("MIN_VALUE - 1 抛: " + e.getClass().getName() + "，消息: " + e.getMessage());
        }
        try {
            Math.toIntExact(Long.MAX_VALUE);
        } catch (ArithmeticException e) {
            System.out.println("Long.MAX_VALUE 也抛: " + e.getMessage());
        }

        section("ulp-double-basic");
        System.out.println("ulp(1.0)  = " + Math.ulp(1.0));
        System.out.println("ulp(-1.0) == ulp(1.0): " + (Math.ulp(-1.0) == Math.ulp(1.0)));
        System.out.println("ulp(2.0) == 2 * ulp(1.0): " + (Math.ulp(2.0) == 2 * Math.ulp(1.0)));
        System.out.println("nextUp(1.0) - 1.0 == ulp(1.0): " + (Math.nextUp(1.0) - 1.0 == Math.ulp(1.0)));
        System.out.println("ulp(1024.0) = " + Math.ulp(1024.0));

        section("ulp-double-special");
        System.out.println("ulp(NaN)  = " + Math.ulp(Double.NaN));
        System.out.println("ulp(+Inf) = " + Math.ulp(Double.POSITIVE_INFINITY));
        System.out.println("ulp(-Inf) = " + Math.ulp(Double.NEGATIVE_INFINITY));
        System.out.println("ulp(0.0)  = " + Math.ulp(0.0));
        System.out.println("ulp(-0.0) = " + Math.ulp(-0.0));
        System.out.println("ulp(MAX_VALUE) == 2^971: " + (Math.ulp(Double.MAX_VALUE) == Math.pow(2.0, 971)));

        section("ulp-float-basic");
        System.out.println("ulp(1.0f)  = " + Math.ulp(1.0f));
        System.out.println("ulp(-1.0f) == ulp(1.0f): " + (Math.ulp(-1.0f) == Math.ulp(1.0f)));
        System.out.println("ulp(2.0f) == 2 * ulp(1.0f): " + (Math.ulp(2.0f) == 2 * Math.ulp(1.0f)));
        System.out.println("nextUp(1.0f) - 1.0f == ulp(1.0f): " + (Math.nextUp(1.0f) - 1.0f == Math.ulp(1.0f)));

        section("ulp-float-special");
        System.out.println("ulp(NaN)  = " + Math.ulp(Float.NaN));
        System.out.println("ulp(+Inf) = " + Math.ulp(Float.POSITIVE_INFINITY));
        System.out.println("ulp(-Inf) = " + Math.ulp(Float.NEGATIVE_INFINITY));
        System.out.println("ulp(0.0f) = " + Math.ulp(0.0f));
        System.out.println("ulp(-0.0f) = " + Math.ulp(-0.0f));
        System.out.println("ulp(Float.MAX_VALUE) == 2^104: " + (Math.ulp(Float.MAX_VALUE) == (float) Math.pow(2.0, 104)));
    }
}
