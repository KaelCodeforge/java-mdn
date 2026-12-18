import java.util.Locale;

/** Math 的绝对值、取整、三角函数、指数对数、精确运算与位运算示例 */
public class MathJob015 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static String fmt(double value) {
        return String.format(Locale.ROOT, "%.6f", value);
    }

    public static void main(String[] args) {
        section("E-basic");
        {
            System.out.println("Math.E -> " + Math.E);
            System.out.println("exp(1) 与 E 相等 -> " + (Math.exp(1) == Math.E));
            System.out.println("log(E) -> " + Math.log(Math.E));
            System.out.println("E 约等于 2.718281828 -> " + (Math.abs(Math.E - 2.718281828459045) < 1e-15));
        }

        section("PI-basic");
        {
            System.out.println("Math.PI -> " + Math.PI);
            System.out.println("cos(PI) -> " + Math.cos(Math.PI));
            System.out.println("约等于 3.141592653589793 -> " + (Math.abs(Math.PI - 3.141592653589793) < 1e-15));
            System.out.println("PI / 2 约等于 1.570796 -> " + fmt(Math.PI / 2));
        }

        section("IEEEremainder-basic");
        {
            System.out.println("IEEEremainder(5.0, 2.0) -> " + Math.IEEEremainder(5.0, 2.0));
            System.out.println("IEEEremainder(5.0, 3.0) -> " + Math.IEEEremainder(5.0, 3.0));
            System.out.println("IEEEremainder(-5.0, 3.0) -> " + Math.IEEEremainder(-5.0, 3.0));
            System.out.println("IEEEremainder(5.0, 2.5) -> " + Math.IEEEremainder(5.0, 2.5));
            System.out.println("IEEEremainder(7.0, 3.0) -> " + Math.IEEEremainder(7.0, 3.0));
            System.out.println("对比 % 运算符 5.0 % 3.0 -> " + (5.0 % 3.0));
            System.out.println("对比 % 运算符 7.0 % 3.0 -> " + (7.0 % 3.0));
        }

        section("IEEEremainder-special");
        {
            System.out.println("被除数为 -5.0、余数为零时带负号 -> " + Math.IEEEremainder(-5.0, 2.5));
            System.out.println("其倒数 -> " + (1.0 / Math.IEEEremainder(-5.0, 2.5)));
            System.out.println("除数为无限大 -> " + Math.IEEEremainder(5.0, Double.POSITIVE_INFINITY));
            System.out.println("被除数为 NaN -> " + Math.IEEEremainder(Double.NaN, 2.0));
            System.out.println("除数为 0 -> " + Math.IEEEremainder(5.0, 0.0));
            System.out.println("被除数为无限大 -> " + Math.IEEEremainder(Double.POSITIVE_INFINITY, 2.0));
        }

        section("abs-basic");
        {
            System.out.println("abs(int -5) -> " + Math.abs(-5));
            System.out.println("abs(int 5) -> " + Math.abs(5));
            System.out.println("abs(long -100L) -> " + Math.abs(-100L));
            System.out.println("abs(double -3.5) -> " + Math.abs(-3.5));
            System.out.println("abs(float -1.25f) -> " + Math.abs(-1.25f));
        }

        section("abs-special");
        {
            System.out.println("abs(-0.0) 的倒数 -> " + (1.0 / Math.abs(-0.0)));
            System.out.println("abs(float -0.0f) 的倒数 -> " + (1.0f / Math.abs(-0.0f)));
            System.out.println("abs(-Infinity) -> " + Math.abs(Double.NEGATIVE_INFINITY));
            System.out.println("abs(NaN) -> " + Math.abs(Double.NaN));
            System.out.println("abs(Integer.MIN_VALUE) 溢出后仍是负数 -> "
                    + (Math.abs(Integer.MIN_VALUE) == Integer.MIN_VALUE));
            System.out.println("abs(Long.MIN_VALUE) 溢出后仍是负数 -> "
                    + (Math.abs(Long.MIN_VALUE) == Long.MIN_VALUE));
        }

        section("acos-basic");
        {
            System.out.println("acos(1) -> " + Math.acos(1.0));
            System.out.println("acos(0) 约等于 PI/2 -> " + fmt(Math.acos(0.0)));
            System.out.println("acos(-1) 约等于 PI -> " + fmt(Math.acos(-1.0)));
            System.out.println("acos(0.5) 约等于 PI/3 -> " + fmt(Math.acos(0.5)));
        }

        section("acos-special");
        {
            System.out.println("acos(2) 超出定义域 -> " + Math.acos(2.0));
            System.out.println("acos(-2) 超出定义域 -> " + Math.acos(-2.0));
            System.out.println("acos(NaN) -> " + Math.acos(Double.NaN));
            System.out.println("结果在 [0, PI] 内 -> " + (Math.acos(-0.5) >= 0 && Math.acos(-0.5) <= Math.PI));
        }

        section("addExact-basic");
        {
            System.out.println("addExact(1, 2) -> " + Math.addExact(1, 2));
            System.out.println("addExact(-10, 3) -> " + Math.addExact(-10, 3));
            System.out.println("addExact(1L, 2L) -> " + Math.addExact(1L, 2L));
            System.out.println("addExact(Integer.MAX_VALUE, 0) -> " + Math.addExact(Integer.MAX_VALUE, 0));
        }

        section("addExact-overflow");
        {
            try {
                Math.addExact(Integer.MAX_VALUE, 1);
                System.out.println("未抛异常");
            } catch (ArithmeticException ex) {
                System.out.println("int 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
            }
            try {
                Math.addExact(Long.MAX_VALUE, 1L);
                System.out.println("未抛异常");
            } catch (ArithmeticException ex) {
                System.out.println("long 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
            }
            System.out.println("溢出边界往下一位 -> " + Math.addExact(Integer.MAX_VALUE - 1, 1));
        }

        section("asin-basic");
        {
            System.out.println("asin(0) -> " + Math.asin(0.0));
            System.out.println("asin(1) 约等于 PI/2 -> " + fmt(Math.asin(1.0)));
            System.out.println("asin(-1) 约等于 -PI/2 -> " + fmt(Math.asin(-1.0)));
            System.out.println("asin(0.5) 约等于 PI/6 -> " + fmt(Math.asin(0.5)));
        }

        section("asin-special");
        {
            System.out.println("asin(2) 超出定义域 -> " + Math.asin(2.0));
            System.out.println("asin(NaN) -> " + Math.asin(Double.NaN));
            System.out.println("asin(-0.0) 的倒数 -> " + (1.0 / Math.asin(-0.0)));
            System.out.println("asin(0.0) 的倒数 -> " + (1.0 / Math.asin(0.0)));
        }

        section("atan-basic");
        {
            System.out.println("atan(0) -> " + Math.atan(0.0));
            System.out.println("atan(1) 约等于 PI/4 -> " + fmt(Math.atan(1.0)));
            System.out.println("atan(-1) 约等于 -PI/4 -> " + fmt(Math.atan(-1.0)));
            System.out.println("atan(-0.0) 的倒数 -> " + (1.0 / Math.atan(-0.0)));
        }

        section("atan-special");
        {
            System.out.println("atan(+Infinity) 约等于 PI/2 -> " + fmt(Math.atan(Double.POSITIVE_INFINITY)));
            System.out.println("atan(-Infinity) 约等于 -PI/2 -> " + fmt(Math.atan(Double.NEGATIVE_INFINITY)));
            System.out.println("atan(NaN) -> " + Math.atan(Double.NaN));
        }

        section("atan2-basic");
        {
            System.out.println("atan2(1, 1) 约等于 PI/4 -> " + fmt(Math.atan2(1.0, 1.0)));
            System.out.println("atan2(1, 0) 约等于 PI/2 -> " + fmt(Math.atan2(1.0, 0.0)));
            System.out.println("atan2(1, -1) 约等于 3*PI/4 -> " + fmt(Math.atan2(1.0, -1.0)));
            System.out.println("atan2(0, 1) -> " + Math.atan2(0.0, 1.0));
            System.out.println("atan2(1, 0) == PI / 2 -> "
                    + (Math.atan2(1.0, 0.0) == Math.PI / 2));
        }

        section("atan2-special");
        {
            System.out.println("atan2(0.0, -1.0) 约等于 PI -> " + fmt(Math.atan2(0.0, -1.0)));
            System.out.println("atan2(-0.0, -1.0) 约等于 -PI -> " + fmt(Math.atan2(-0.0, -1.0)));
            System.out.println("atan2(0.0, 0.0) -> " + Math.atan2(0.0, 0.0));
            System.out.println("atan2(1, +Infinity) -> " + Math.atan2(1.0, Double.POSITIVE_INFINITY));
            System.out.println("atan2(+Infinity, +Infinity) 约等于 PI/4 -> "
                    + fmt(Math.atan2(Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY)));
            System.out.println("atan2(NaN, 1) -> " + Math.atan2(Double.NaN, 1.0));
        }

        section("cbrt-basic");
        {
            System.out.println("cbrt(8) -> " + Math.cbrt(8.0));
            System.out.println("cbrt(-8) -> " + Math.cbrt(-8.0));
            System.out.println("cbrt(0) -> " + Math.cbrt(0.0));
            System.out.println("cbrt(2.0) 立方的回代接近 2 -> " + (Math.abs(Math.cbrt(2.0) * Math.abs(Math.cbrt(2.0)) * Math.cbrt(2.0) - 2.0) < 1e-12));
            System.out.println("cbrt(27) -> " + fmt(Math.cbrt(27.0)));
        }

        section("cbrt-special");
        {
            System.out.println("cbrt(-0.0) 的倒数 -> " + (1.0 / Math.cbrt(-0.0)));
            System.out.println("cbrt(+Infinity) -> " + Math.cbrt(Double.POSITIVE_INFINITY));
            System.out.println("cbrt(-Infinity) -> " + Math.cbrt(Double.NEGATIVE_INFINITY));
            System.out.println("cbrt(NaN) -> " + Math.cbrt(Double.NaN));
        }

        section("ceil-basic");
        {
            System.out.println("ceil(2.1) -> " + Math.ceil(2.1));
            System.out.println("ceil(2.0) -> " + Math.ceil(2.0));
            System.out.println("ceil(-2.1) -> " + Math.ceil(-2.1));
            System.out.println("ceil(-2.9) -> " + Math.ceil(-2.9));
            System.out.println("ceil(1.0 / 3) 约等于 1 -> " + fmt(Math.ceil(1.0 / 3)));
        }

        section("ceil-special");
        {
            System.out.println("ceil(-0.5) 是负零，倒数 -> " + (1.0 / Math.ceil(-0.5)));
            System.out.println("ceil(-0.0) 的倒数 -> " + (1.0 / Math.ceil(-0.0)));
            System.out.println("ceil(NaN) -> " + Math.ceil(Double.NaN));
            System.out.println("ceil(Infinity) -> " + Math.ceil(Double.POSITIVE_INFINITY));
            System.out.println("ceil(x) == -floor(-x) -> "
                    + (Math.ceil(2.3) == -Math.floor(-2.3)));
        }

        section("copySign-basic");
        {
            System.out.println("copySign(3.0, -1.0) -> " + Math.copySign(3.0, -1.0));
            System.out.println("copySign(-3.0, 1.0) -> " + Math.copySign(-3.0, 1.0));
            System.out.println("copySign(3.0, -0.0) -> " + Math.copySign(3.0, -0.0));
            System.out.println("copySign(2.5f, -1.0f) -> " + Math.copySign(2.5f, -1.0f));
            System.out.println("copySign(-2.5f, 1.0f) -> " + Math.copySign(-2.5f, 1.0f));
        }

        section("copySign-special");
        {
            System.out.println("copySign(5.0, -Infinity) -> " + Math.copySign(5.0, Double.NEGATIVE_INFINITY));
            System.out.println("copySign(-5.0, Infinity) -> " + Math.copySign(-5.0, Double.POSITIVE_INFINITY));
            System.out.println("copySign(0.0, -1.0) 的倒数 -> " + (1.0 / Math.copySign(0.0, -1.0)));
            System.out.println("copySign(NaN, -1.0) 仍是 NaN -> " + Double.isNaN(Math.copySign(Double.NaN, -1.0)));
            System.out.println("copySign(1.0, 0.0) -> " + Math.copySign(1.0, 0.0));
        }

        section("cos-basic");
        {
            System.out.println("cos(0) -> " + Math.cos(0.0));
            System.out.println("cos(PI) -> " + Math.cos(Math.PI));
            System.out.println("cos(PI/3) 约等于 0.5 -> " + fmt(Math.cos(Math.PI / 3)));
            System.out.println("cos(PI/2) 接近 0 -> " + (Math.abs(Math.cos(Math.PI / 2)) < 1e-15));
            System.out.println("cos(2*PI) -> " + Math.cos(2 * Math.PI));
        }

        section("cos-special");
        {
            System.out.println("cos(NaN) -> " + Math.cos(Double.NaN));
            System.out.println("cos(Infinity) -> " + Math.cos(Double.POSITIVE_INFINITY));
            System.out.println("cos(-Infinity) -> " + Math.cos(Double.NEGATIVE_INFINITY));
            System.out.println("cos(-1) == cos(1) -> " + (Math.cos(-1.0) == Math.cos(1.0)));
        }

        section("cosh-basic");
        {
            System.out.println("cosh(0) -> " + Math.cosh(0.0));
            System.out.println("cosh(1) 约等于 1.543081 -> " + fmt(Math.cosh(1.0)));
            System.out.println("cosh(-1) == cosh(1) -> " + (Math.cosh(-1.0) == Math.cosh(1.0)));
            System.out.println("cosh(1) 与 (e + e^-1)/2 一致 -> "
                    + (Math.abs(Math.cosh(1.0) - (Math.E + 1 / Math.E) / 2) < 1e-15));
        }

        section("cosh-special");
        {
            System.out.println("cosh(NaN) -> " + Math.cosh(Double.NaN));
            System.out.println("cosh(+Infinity) -> " + Math.cosh(Double.POSITIVE_INFINITY));
            System.out.println("cosh(-Infinity) -> " + Math.cosh(Double.NEGATIVE_INFINITY));
            System.out.println("cosh(-0.0) -> " + Math.cosh(-0.0));
        }

        section("decrementExact-basic");
        {
            System.out.println("decrementExact(10) -> " + Math.decrementExact(10));
            System.out.println("decrementExact(0) -> " + Math.decrementExact(0));
            System.out.println("decrementExact(-5) -> " + Math.decrementExact(-5));
            System.out.println("decrementExact(10L) -> " + Math.decrementExact(10L));
            System.out.println("decrementExact(Integer.MIN_VALUE + 1) -> "
                    + Math.decrementExact(Integer.MIN_VALUE + 1));
        }

        section("decrementExact-overflow");
        {
            try {
                Math.decrementExact(Integer.MIN_VALUE);
                System.out.println("未抛异常");
            } catch (ArithmeticException ex) {
                System.out.println("int 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
            }
            try {
                Math.decrementExact(Long.MIN_VALUE);
                System.out.println("未抛异常");
            } catch (ArithmeticException ex) {
                System.out.println("long 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
            }
        }

        section("exp-basic");
        {
            System.out.println("exp(0) -> " + Math.exp(0.0));
            System.out.println("exp(1) 约等于 E -> " + fmt(Math.exp(1.0)));
            System.out.println("exp(-1) 约等于 0.367879 -> " + fmt(Math.exp(-1.0)));
            System.out.println("exp(2) 约等于 7.389056 -> " + fmt(Math.exp(2.0)));
            System.out.println("exp(1) == Math.E -> " + (Math.exp(1.0) == Math.E));
        }

        section("exp-special");
        {
            System.out.println("exp(-Infinity) -> " + Math.exp(Double.NEGATIVE_INFINITY));
            System.out.println("exp(+Infinity) -> " + Math.exp(Double.POSITIVE_INFINITY));
            System.out.println("exp(NaN) -> " + Math.exp(Double.NaN));
            System.out.println("exp(1000) 溢出为无穷 -> " + Math.exp(1000));
        }

        section("expm1-basic");
        {
            System.out.println("expm1(0) -> " + Math.expm1(0.0));
            System.out.println("expm1(1) 约等于 1.718282 -> " + fmt(Math.expm1(1.0)));
            System.out.println("expm1(1) 与 exp(1)-1 一致 -> "
                    + (Math.abs(Math.expm1(1.0) - (Math.exp(1.0) - 1.0)) < 1e-15));
            System.out.println("expm1(1e-10) -> "
                    + String.format(Locale.ROOT, "%.15e", Math.expm1(1e-10)));
            System.out.println("exp(1e-10)-1 的精度损失 -> "
                    + String.format(Locale.ROOT, "%.15e", Math.exp(1e-10) - 1));
            System.out.println("相对误差更小 -> "
                    + (Math.abs(Math.expm1(1e-10) - 1e-10) < Math.abs((Math.exp(1e-10) - 1) - 1e-10)));
        }

        section("expm1-special");
        {
            System.out.println("expm1(-0.0) 的倒数 -> " + (1.0 / Math.expm1(-0.0)));
            System.out.println("expm1(-Infinity) -> " + Math.expm1(Double.NEGATIVE_INFINITY));
            System.out.println("expm1(+Infinity) -> " + Math.expm1(Double.POSITIVE_INFINITY));
            System.out.println("expm1(NaN) -> " + Math.expm1(Double.NaN));
            System.out.println("expm1(-1000) 不小于 -1 -> " + (Math.expm1(-1000) >= -1.0));
        }

        section("floor-basic");
        {
            System.out.println("floor(2.9) -> " + Math.floor(2.9));
            System.out.println("floor(2.0) -> " + Math.floor(2.0));
            System.out.println("floor(-2.1) -> " + Math.floor(-2.1));
            System.out.println("floor(-2.0) -> " + Math.floor(-2.0));
            System.out.println("floor(1.0 / 3) -> " + Math.floor(1.0 / 3));
        }

        section("floor-special");
        {
            System.out.println("floor(-0.0) 的倒数 -> " + (1.0 / Math.floor(-0.0)));
            System.out.println("floor(-1e-10) -> " + Math.floor(-1e-10));
            System.out.println("floor(NaN) -> " + Math.floor(Double.NaN));
            System.out.println("floor(-Infinity) -> " + Math.floor(Double.NEGATIVE_INFINITY));
            System.out.println("floor(5) -> " + Math.floor(5.0));
        }

        section("floorDiv-basic");
        {
            System.out.println("floorDiv(4, 3) -> " + Math.floorDiv(4, 3) + "，4 / 3 -> " + (4 / 3));
            System.out.println("floorDiv(-4, 3) -> " + Math.floorDiv(-4, 3) + "，-4 / 3 -> " + (-4 / 3));
            System.out.println("floorDiv(4, -3) -> " + Math.floorDiv(4, -3) + "，4 / -3 -> " + (4 / -3));
            System.out.println("floorDiv(-4, -3) -> " + Math.floorDiv(-4, -3));
            System.out.println("floorDiv(6, 3) -> " + Math.floorDiv(6, 3));
            System.out.println("floorDiv(7L, 2L) -> " + Math.floorDiv(7L, 2L));
            System.out.println("floorDiv(-7L, 2L) -> " + Math.floorDiv(-7L, 2L));
        }

        section("floorDiv-special");
        {
            System.out.println("floorDiv(Integer.MIN_VALUE, -1) 溢出得 MIN_VALUE -> "
                    + (Math.floorDiv(Integer.MIN_VALUE, -1) == Integer.MIN_VALUE));
            System.out.println("floorDiv(Long.MIN_VALUE, -1L) 溢出得 MIN_VALUE -> "
                    + (Math.floorDiv(Long.MIN_VALUE, -1L) == Long.MIN_VALUE));
            try {
                Math.floorDiv(1, 0);
            } catch (ArithmeticException ex) {
                System.out.println("除数为 0 -> " + ex.getClass().getName() + ": " + ex.getMessage());
            }
            try {
                Math.floorDiv(1L, 0L);
            } catch (ArithmeticException ex) {
                System.out.println("long 除数为 0 -> " + ex.getClass().getName() + ": " + ex.getMessage());
            }
        }

        section("floorMod-basic");
        {
            System.out.println("floorMod(4, 3) -> " + Math.floorMod(4, 3) + "，4 % 3 -> " + (4 % 3));
            System.out.println("floorMod(-4, 3) -> " + Math.floorMod(-4, 3) + "，-4 % 3 -> " + (-4 % 3));
            System.out.println("floorMod(4, -3) -> " + Math.floorMod(4, -3) + "，4 % -3 -> " + (4 % -3));
            System.out.println("floorMod(-4, -3) -> " + Math.floorMod(-4, -3) + "，-4 % -3 -> " + (-4 % -3));
            System.out.println("floorMod(5L, 3L) -> " + Math.floorMod(5L, 3L));
            System.out.println("floorMod(-5L, 3L) -> " + Math.floorMod(-5L, 3L));
            System.out.println("floorDiv * y + floorMod == x -> "
                    + (Math.floorDiv(-17, 5) * 5 + Math.floorMod(-17, 5) == -17));
        }

        section("floorMod-special");
        {
            try {
                Math.floorMod(1, 0);
            } catch (ArithmeticException ex) {
                System.out.println("除数为 0 -> " + ex.getClass().getName() + ": " + ex.getMessage());
            }
            try {
                Math.floorMod(1L, 0L);
            } catch (ArithmeticException ex) {
                System.out.println("long 除数为 0 -> " + ex.getClass().getName() + ": " + ex.getMessage());
            }
            System.out.println("符号跟随除数 -> "
                    + (Math.floorMod(4, -3) < 0 && Math.floorMod(-4, 3) > 0));
            System.out.println("floorMod(-8, -3) -> " + Math.floorMod(-8, -3));
        }

        section("getExponent-basic");
        {
            System.out.println("getExponent(1.0) -> " + Math.getExponent(1.0));
            System.out.println("getExponent(8.0) -> " + Math.getExponent(8.0));
            System.out.println("getExponent(0.5) -> " + Math.getExponent(0.5));
            System.out.println("getExponent(3.0) -> " + Math.getExponent(3.0));
            System.out.println("getExponent(1.0f) -> " + Math.getExponent(1.0f));
            System.out.println("getExponent(8.0f) -> " + Math.getExponent(8.0f));
            System.out.println("getExponent(0.25f) -> " + Math.getExponent(0.25f));
        }

        section("getExponent-special");
        {
            System.out.println("double 0.0 -> " + Math.getExponent(0.0));
            System.out.println("Double.MIN_EXPONENT - 1 -> " + (Double.MIN_EXPONENT - 1));
            System.out.println("double NaN -> " + Math.getExponent(Double.NaN));
            System.out.println("double Infinity -> " + Math.getExponent(Double.POSITIVE_INFINITY));
            System.out.println("float 0.0f -> " + Math.getExponent(0.0f));
            System.out.println("float NaN -> " + Math.getExponent(Float.NaN));
            System.out.println("float Infinity -> " + Math.getExponent(Float.NEGATIVE_INFINITY));
            System.out.println("次正规数 Double.MIN_VALUE -> " + Math.getExponent(Double.MIN_VALUE));
        }

        section("hypot-basic");
        {
            System.out.println("hypot(3, 4) -> " + Math.hypot(3.0, 4.0));
            System.out.println("hypot(5, 12) -> " + Math.hypot(5.0, 12.0));
            System.out.println("hypot(-3, -4) -> " + Math.hypot(-3.0, -4.0));
            System.out.println("hypot(0, 0) -> " + Math.hypot(0.0, 0.0));
            System.out.println("hypot(1, 1) 约等于 sqrt(2) -> " + fmt(Math.hypot(1.0, 1.0)));
        }

        section("hypot-special");
        {
            System.out.println("大数不溢出 -> " + String.format(Locale.ROOT, "%.4e", Math.hypot(1e200, 1e200)));
            System.out.println("小数不下溢 -> " + String.format(Locale.ROOT, "%.4e", Math.hypot(1e-200, 1e-200)));
            System.out.println("任一为无穷 -> " + Math.hypot(Double.POSITIVE_INFINITY, 1.0));
            System.out.println("无穷优先于 NaN -> " + Math.hypot(Double.POSITIVE_INFINITY, Double.NaN));
            System.out.println("无无穷时 NaN 传播 -> " + Math.hypot(Double.NaN, 1.0));
        }
    }
}
