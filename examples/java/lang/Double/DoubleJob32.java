// Double 的判定、位转换、数值转换、解析与格式化示例
public class DoubleJob32 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("isFinite-basic");
        System.out.println("Double.isFinite(0.0) = " + Double.isFinite(0.0));
        System.out.println("Double.isFinite(-0.0) = " + Double.isFinite(-0.0));
        System.out.println("Double.isFinite(1.5) = " + Double.isFinite(1.5));
        System.out.println("Double.isFinite(-1.5) = " + Double.isFinite(-1.5));
        System.out.println("Double.isFinite(MAX_VALUE) = " + Double.isFinite(Double.MAX_VALUE));
        System.out.println("Double.isFinite(MIN_VALUE) = " + Double.isFinite(Double.MIN_VALUE));
        System.out.println("Double.isFinite(NaN) = " + Double.isFinite(Double.NaN));
        System.out.println("Double.isFinite(Infinity) = " + Double.isFinite(Double.POSITIVE_INFINITY));
        System.out.println("Double.isFinite(-Infinity) = " + Double.isFinite(Double.NEGATIVE_INFINITY));
        System.out.println("1.0 / 0.0 不是有限值: " + !Double.isFinite(1.0 / 0.0));

        section("isInfinite-basic");
        System.out.println("new Double(Infinity).isInfinite() = " + new Double(Double.POSITIVE_INFINITY).isInfinite());
        System.out.println("new Double(-Infinity).isInfinite() = " + new Double(Double.NEGATIVE_INFINITY).isInfinite());
        System.out.println("new Double(1.0).isInfinite() = " + new Double(1.0).isInfinite());
        System.out.println("new Double(NaN).isInfinite() = " + new Double(Double.NaN).isInfinite());
        System.out.println("Double.isInfinite(Infinity) = " + Double.isInfinite(Double.POSITIVE_INFINITY));
        System.out.println("Double.isInfinite(-Infinity) = " + Double.isInfinite(Double.NEGATIVE_INFINITY));
        System.out.println("Double.isInfinite(NaN) = " + Double.isInfinite(Double.NaN));

        section("isNaN-basic");
        System.out.println("new Double(NaN).isNaN() = " + new Double(Double.NaN).isNaN());
        System.out.println("new Double(1.0).isNaN() = " + new Double(1.0).isNaN());
        System.out.println("Double.isNaN(NaN) = " + Double.isNaN(Double.NaN));
        System.out.println("Double.isNaN(0.0 / 0.0) = " + Double.isNaN(0.0 / 0.0));
        System.out.println("Double.isNaN(Infinity - Infinity) = " + Double.isNaN(Double.POSITIVE_INFINITY - Double.POSITIVE_INFINITY));
        System.out.println("Double.isNaN(0.0) = " + Double.isNaN(0.0));
        System.out.println("NaN != NaN: " + (Double.NaN != Double.NaN));

        section("longBitsToDouble-basic");
        System.out.println("0x7ff0000000000000L -> " + Double.longBitsToDouble(0x7ff0000000000000L));
        System.out.println("0xfff0000000000000L -> " + Double.longBitsToDouble(0xfff0000000000000L));
        System.out.println("0x7ff8000000000000L isNaN = " + Double.isNaN(Double.longBitsToDouble(0x7ff8000000000000L)));
        System.out.println("0x7ff0000000000001L isNaN = " + Double.isNaN(Double.longBitsToDouble(0x7ff0000000000001L)));
        System.out.println("0xffffffffffffffffL isNaN = " + Double.isNaN(Double.longBitsToDouble(0xffffffffffffffffL)));
        System.out.println("0x3ff0000000000000L -> " + Double.longBitsToDouble(0x3ff0000000000000L));
        System.out.println("0x0000000000000000L -> " + Double.longBitsToDouble(0x0000000000000000L));
        double negativeZero = Double.longBitsToDouble(0x8000000000000000L);
        System.out.println("0x8000000000000000L -> " + negativeZero + "，1.0 / 它 = " + (1.0 / negativeZero));
        System.out.println("0x0000000000000001L == Double.MIN_VALUE: "
                + (Double.longBitsToDouble(0x0000000000000001L) == Double.MIN_VALUE));
        long bits = Double.doubleToLongBits(3.14);
        System.out.println("3.14 的位模式 -> 0x" + Long.toHexString(bits)
                + "，再转回 -> " + Double.longBitsToDouble(bits));

        section("longValue-basic");
        System.out.println("new Double(3.99).longValue() = " + new Double(3.99).longValue());
        System.out.println("new Double(-3.99).longValue() = " + new Double(-3.99).longValue());
        System.out.println("new Double(0.5).longValue() = " + new Double(0.5).longValue());
        System.out.println("new Double(Double.MAX_VALUE).longValue() = " + new Double(Double.MAX_VALUE).longValue());
        System.out.println("new Double(1e19).longValue() = " + new Double(1e19).longValue());
        System.out.println("new Double(Double.NaN).longValue() = " + new Double(Double.NaN).longValue());
        System.out.println("new Double(Infinity).longValue() = " + new Double(Double.POSITIVE_INFINITY).longValue());
        System.out.println("new Double(-Infinity).longValue() = " + new Double(Double.NEGATIVE_INFINITY).longValue());

        section("max-basic");
        System.out.println("Double.max(1.5, 2.5) = " + Double.max(1.5, 2.5));
        System.out.println("Double.max(-1.5, -2.5) = " + Double.max(-1.5, -2.5));
        System.out.println("Double.max(3.0, 3.0) = " + Double.max(3.0, 3.0));
        System.out.println("Double.max(1.0, NaN) isNaN = " + Double.isNaN(Double.max(1.0, Double.NaN)));
        System.out.println("Double.max(NaN, 1.0) isNaN = " + Double.isNaN(Double.max(Double.NaN, 1.0)));
        System.out.println("Double.max(-0.0, 0.0) 的位 = 0x"
                + Long.toHexString(Double.doubleToLongBits(Double.max(-0.0, 0.0))));
        System.out.println("Double.max(-Infinity, Infinity) = " + Double.max(Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY));

        section("min-basic");
        System.out.println("Double.min(1.5, 2.5) = " + Double.min(1.5, 2.5));
        System.out.println("Double.min(-1.5, -2.5) = " + Double.min(-1.5, -2.5));
        System.out.println("Double.min(0.0, -0.0) 的位 = 0x"
                + Long.toHexString(Double.doubleToLongBits(Double.min(0.0, -0.0))));
        System.out.println("Double.min(1.0, NaN) isNaN = " + Double.isNaN(Double.min(1.0, Double.NaN)));
        System.out.println("Double.min(Infinity, -Infinity) = " + Double.min(Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY));

        section("parseDouble-basic");
        System.out.println("parseDouble(\"3.14\") = " + Double.parseDouble("3.14"));
        System.out.println("parseDouble(\"  -2.5 \") = " + Double.parseDouble("  -2.5 "));
        System.out.println("parseDouble(\"1.0E3\") = " + Double.parseDouble("1.0E3"));
        System.out.println("parseDouble(\"42\") = " + Double.parseDouble("42"));
        System.out.println("parseDouble(\"0x1.8p1\") = " + Double.parseDouble("0x1.8p1"));
        System.out.println("parseDouble(\"1.0d\") = " + Double.parseDouble("1.0d"));
        System.out.println("parseDouble(\"NaN\") isNaN = " + Double.isNaN(Double.parseDouble("NaN")));
        System.out.println("parseDouble(\"-Infinity\") = " + Double.parseDouble("-Infinity"));

        section("parseDouble-exceptions");
        try {
            Double.parseDouble("abc");
        } catch (NumberFormatException ex) {
            System.out.println("parseDouble(\"abc\") -> " + ex.getClass().getName());
            System.out.println("消息: " + ex.getMessage());
        }
        try {
            Double.parseDouble("");
        } catch (NumberFormatException ex) {
            System.out.println("parseDouble(\"\") -> " + ex.getClass().getName());
        }
        try {
            Double.parseDouble(null);
        } catch (NullPointerException ex) {
            System.out.println("parseDouble(null) -> " + ex.getClass().getName());
        }

        section("shortValue-basic");
        System.out.println("new Double(300.9).shortValue() = " + new Double(300.9).shortValue());
        System.out.println("new Double(3.99).shortValue() = " + new Double(3.99).shortValue());
        System.out.println("new Double(-3.99).shortValue() = " + new Double(-3.99).shortValue());
        System.out.println("new Double(70000.0).shortValue() = " + new Double(70000.0).shortValue());
        System.out.println("new Double(1e20).shortValue() = " + new Double(1e20).shortValue());
        System.out.println("new Double(Double.NaN).shortValue() = " + new Double(Double.NaN).shortValue());
        System.out.println("new Double(Infinity).shortValue() = " + new Double(Double.POSITIVE_INFINITY).shortValue());

        section("sum-basic");
        System.out.println("Double.sum(1.5, 2.5) = " + Double.sum(1.5, 2.5));
        System.out.println("Double.sum(0.1, 0.2) = " + Double.sum(0.1, 0.2));
        System.out.println("Double.sum(1.0, Infinity) = " + Double.sum(1.0, Double.POSITIVE_INFINITY));
        System.out.println("Double.sum(Infinity, -Infinity) isNaN = "
                + Double.isNaN(Double.sum(Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY)));
        System.out.println("Double.sum(MAX_VALUE, MAX_VALUE) = " + Double.sum(Double.MAX_VALUE, Double.MAX_VALUE));
        System.out.println("Double.sum(-0.0, -0.0) 的位 = 0x"
                + Long.toHexString(Double.doubleToLongBits(Double.sum(-0.0, -0.0))));
        System.out.println("Double.sum(-0.0, 0.0) 的位 = 0x"
                + Long.toHexString(Double.doubleToLongBits(Double.sum(-0.0, 0.0))));
        System.out.println("与 + 运算符一致: " + (Double.sum(0.1, 0.2) == (0.1 + 0.2)));

        section("toHexString-basic");
        System.out.println("toHexString(1.0) = " + Double.toHexString(1.0));
        System.out.println("toHexString(-1.0) = " + Double.toHexString(-1.0));
        System.out.println("toHexString(2.0) = " + Double.toHexString(2.0));
        System.out.println("toHexString(3.0) = " + Double.toHexString(3.0));
        System.out.println("toHexString(0.5) = " + Double.toHexString(0.5));
        System.out.println("toHexString(0.25) = " + Double.toHexString(0.25));
        System.out.println("toHexString(0.0) = " + Double.toHexString(0.0));
        System.out.println("toHexString(-0.0) = " + Double.toHexString(-0.0));
        System.out.println("toHexString(MAX_VALUE) = " + Double.toHexString(Double.MAX_VALUE));
        System.out.println("toHexString(MIN_NORMAL) = " + Double.toHexString(Double.MIN_NORMAL));
        System.out.println("toHexString(MIN_VALUE) = " + Double.toHexString(Double.MIN_VALUE));
        System.out.println("toHexString(NaN) = " + Double.toHexString(Double.NaN));
        System.out.println("toHexString(Infinity) = " + Double.toHexString(Double.POSITIVE_INFINITY));
        System.out.println("toHexString(-Infinity) = " + Double.toHexString(Double.NEGATIVE_INFINITY));

        section("toString-basic");
        System.out.println("new Double(2.5).toString() = " + new Double(2.5).toString());
        System.out.println("Double.toString(1.0) = " + Double.toString(1.0));
        System.out.println("Double.toString(0.1) = " + Double.toString(0.1));
        System.out.println("Double.toString(9999999.0) = " + Double.toString(9999999.0));
        System.out.println("Double.toString(1.0E7) = " + Double.toString(10000000.0));
        System.out.println("Double.toString(1.0E-3) = " + Double.toString(0.001));
        System.out.println("Double.toString(1.0E-4) = " + Double.toString(0.0001));
        System.out.println("Double.toString(-0.0) = " + Double.toString(-0.0));
        System.out.println("Double.toString(NaN) = " + Double.toString(Double.NaN));
        System.out.println("Double.toString(Infinity) = " + Double.toString(Double.POSITIVE_INFINITY));
        System.out.println("Double.toString(-Infinity) = " + Double.toString(Double.NEGATIVE_INFINITY));
        System.out.println("0.1 + 0.2 = " + Double.toString(0.1 + 0.2));

        section("valueOf-basic");
        System.out.println("Double.valueOf(\"3.14\") = " + Double.valueOf("3.14"));
        System.out.println("Double.valueOf(\" 2.5 \") = " + Double.valueOf(" 2.5 "));
        System.out.println("Double.valueOf(\"1.0d\") = " + Double.valueOf("1.0d"));
        System.out.println("Double.valueOf(\"0x1.8p1\") = " + Double.valueOf("0x1.8p1"));
        System.out.println("Double.valueOf(\"NaN\").isNaN() = " + Double.valueOf("NaN").isNaN());
        System.out.println("Double.valueOf(\"-Infinity\") = " + Double.valueOf("-Infinity"));
        System.out.println("Double.valueOf(3.14) = " + Double.valueOf(3.14));
        System.out.println("valueOf(double) 与 new Double 相等: "
                + Double.valueOf(3.14).equals(new Double(3.14)));
        System.out.println("+0.0 与 -0.0 equals = " + Double.valueOf(0.0).equals(Double.valueOf(-0.0)));

        section("valueOf-exceptions");
        try {
            Double.valueOf("abc");
        } catch (NumberFormatException ex) {
            System.out.println("Double.valueOf(\"abc\") -> " + ex.getClass().getName());
            System.out.println("消息: " + ex.getMessage());
        }
        try {
            Double.valueOf((String) null);
        } catch (NullPointerException ex) {
            System.out.println("Double.valueOf((String) null) -> " + ex.getClass().getName());
        }
    }
}
