// Float 的数值转换、判断、解析、格式化与 valueOf 示例
public class FloatJob033 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("intValue-basic");
        System.out.println("new Float(3.99f).intValue() = " + new Float(3.99f).intValue());
        System.out.println("new Float(-3.99f).intValue() = " + new Float(-3.99f).intValue());
        System.out.println("new Float(42f).intValue() = " + new Float(42f).intValue());
        System.out.println("new Float(\"-7.5\").intValue() = " + new Float("-7.5").intValue());

        section("intValue-special");
        System.out.println("NaN -> " + Float.valueOf(Float.NaN).intValue());
        System.out.println("POSITIVE_INFINITY -> " + Float.valueOf(Float.POSITIVE_INFINITY).intValue());
        System.out.println("NEGATIVE_INFINITY -> " + Float.valueOf(Float.NEGATIVE_INFINITY).intValue());
        System.out.println("1e20f -> " + Float.valueOf(1e20f).intValue());
        System.out.println("-1e20f -> " + Float.valueOf(-1e20f).intValue());
        System.out.println("0.0f -> " + Float.valueOf(0.0f).intValue());
        System.out.println("-0.0f -> " + Float.valueOf(-0.0f).intValue());

        section("isFinite-basic");
        System.out.println("Float.isFinite(1.5f) = " + Float.isFinite(1.5f));
        System.out.println("Float.isFinite(0.0f) = " + Float.isFinite(0.0f));
        System.out.println("Float.isFinite(-0.0f) = " + Float.isFinite(-0.0f));
        System.out.println("Float.isFinite(Float.MIN_VALUE) = " + Float.isFinite(Float.MIN_VALUE));
        System.out.println("Float.isFinite(Float.MAX_VALUE) = " + Float.isFinite(Float.MAX_VALUE));

        section("isFinite-special");
        System.out.println("NaN -> " + Float.isFinite(Float.NaN));
        System.out.println("POSITIVE_INFINITY -> " + Float.isFinite(Float.POSITIVE_INFINITY));
        System.out.println("NEGATIVE_INFINITY -> " + Float.isFinite(Float.NEGATIVE_INFINITY));
        System.out.println("Float.MAX_VALUE * 2 -> " + Float.isFinite(Float.MAX_VALUE * 2));

        section("isInfinite-instance");
        System.out.println("new Float(Float.POSITIVE_INFINITY).isInfinite() = "
                + new Float(Float.POSITIVE_INFINITY).isInfinite());
        System.out.println("new Float(Float.NEGATIVE_INFINITY).isInfinite() = "
                + new Float(Float.NEGATIVE_INFINITY).isInfinite());
        System.out.println("new Float(1.0f).isInfinite() = " + new Float(1.0f).isInfinite());
        System.out.println("new Float(Float.NaN).isInfinite() = " + new Float(Float.NaN).isInfinite());

        section("isInfinite-static");
        System.out.println("Float.isInfinite(Float.POSITIVE_INFINITY) = "
                + Float.isInfinite(Float.POSITIVE_INFINITY));
        System.out.println("Float.isInfinite(Float.NEGATIVE_INFINITY) = "
                + Float.isInfinite(Float.NEGATIVE_INFINITY));
        System.out.println("Float.isInfinite(Float.MAX_VALUE) = " + Float.isInfinite(Float.MAX_VALUE));
        System.out.println("Float.isInfinite(Float.NaN) = " + Float.isInfinite(Float.NaN));
        System.out.println("Float.MAX_VALUE * 2 = " + (Float.MAX_VALUE * 2));

        section("isNaN-instance");
        System.out.println("new Float(Float.NaN).isNaN() = " + new Float(Float.NaN).isNaN());
        System.out.println("new Float(\"NaN\").isNaN() = " + new Float("NaN").isNaN());
        System.out.println("new Float(1.0f).isNaN() = " + new Float(1.0f).isNaN());
        System.out.println("new Float(Float.POSITIVE_INFINITY).isNaN() = "
                + new Float(Float.POSITIVE_INFINITY).isNaN());

        section("isNaN-static");
        System.out.println("Float.isNaN(Float.NaN) = " + Float.isNaN(Float.NaN));
        System.out.println("Float.isNaN(0.0f / 0.0f) = " + Float.isNaN(0.0f / 0.0f));
        System.out.println("Float.isNaN(Float.POSITIVE_INFINITY) = "
                + Float.isNaN(Float.POSITIVE_INFINITY));
        System.out.println("NaN == NaN -> " + (Float.NaN == Float.NaN));

        section("longValue-basic");
        System.out.println("new Float(12345.99f).longValue() = " + new Float(12345.99f).longValue());
        System.out.println("new Float(-12345.99f).longValue() = " + new Float(-12345.99f).longValue());
        System.out.println("new Float(1e15f).longValue() = " + new Float(1e15f).longValue());

        section("longValue-special");
        System.out.println("NaN -> " + Float.valueOf(Float.NaN).longValue());
        System.out.println("POSITIVE_INFINITY -> " + Float.valueOf(Float.POSITIVE_INFINITY).longValue());
        System.out.println("NEGATIVE_INFINITY -> " + Float.valueOf(Float.NEGATIVE_INFINITY).longValue());
        System.out.println("1e30f -> " + Float.valueOf(1e30f).longValue());
        System.out.println("-1e30f -> " + Float.valueOf(-1e30f).longValue());

        section("max-basic");
        System.out.println("Float.max(1.5f, 2.5f) = " + Float.max(1.5f, 2.5f));
        System.out.println("Float.max(-1.5f, -2.5f) = " + Float.max(-1.5f, -2.5f));
        System.out.println("Float.max(3.0f, 3.0f) = " + Float.max(3.0f, 3.0f));

        section("max-special");
        System.out.println("Float.max(Float.NaN, 1.0f) = " + Float.max(Float.NaN, 1.0f));
        System.out.println("Float.max(1.0f, Float.NaN) = " + Float.max(1.0f, Float.NaN));
        System.out.println("Float.max(-0.0f, 0.0f) = " + Float.max(-0.0f, 0.0f));
        System.out.println("Float.max(-0.0f, 0.0f) 的符号: 1.0f / 结果 = "
                + (1.0f / Float.max(-0.0f, 0.0f)));

        section("min-basic");
        System.out.println("Float.min(1.5f, 2.5f) = " + Float.min(1.5f, 2.5f));
        System.out.println("Float.min(-1.5f, -2.5f) = " + Float.min(-1.5f, -2.5f));
        System.out.println("Float.min(3.0f, 3.0f) = " + Float.min(3.0f, 3.0f));

        section("min-special");
        System.out.println("Float.min(Float.NaN, 1.0f) = " + Float.min(Float.NaN, 1.0f));
        System.out.println("Float.min(1.0f, Float.NaN) = " + Float.min(1.0f, Float.NaN));
        System.out.println("Float.min(-0.0f, 0.0f) = " + Float.min(-0.0f, 0.0f));
        System.out.println("Float.min(-0.0f, 0.0f) 的符号: 1.0f / 结果 = "
                + (1.0f / Float.min(-0.0f, 0.0f)));

        section("parseFloat-basic");
        System.out.println("Float.parseFloat(\"3.14\") = " + Float.parseFloat("3.14"));
        System.out.println("Float.parseFloat(\"  1.5f  \") = " + Float.parseFloat("  1.5f  "));
        System.out.println("Float.parseFloat(\"-2.5e2\") = " + Float.parseFloat("-2.5e2"));
        System.out.println("Float.parseFloat(\"0x1.8p1\") = " + Float.parseFloat("0x1.8p1"));
        System.out.println("Float.parseFloat(\"NaN\") = " + Float.parseFloat("NaN"));
        System.out.println("Float.parseFloat(\"Infinity\") = " + Float.parseFloat("Infinity"));

        section("parseFloat-special");
        System.out.println("溢出: Float.parseFloat(\"1e40\") = " + Float.parseFloat("1e40"));
        System.out.println("下溢: Float.parseFloat(\"1e-50\") = " + Float.parseFloat("1e-50"));
        System.out.println("负零: 1.0f / Float.parseFloat(\"-0.0\") = "
                + (1.0f / Float.parseFloat("-0.0")));

        section("parseFloat-errors");
        try {
            Float.parseFloat("abc");
        } catch (NumberFormatException ex) {
            System.out.println("parseFloat(\"abc\") -> " + ex.getClass().getName());
        }
        try {
            Float.parseFloat("");
        } catch (NumberFormatException ex) {
            System.out.println("parseFloat(\"\") -> " + ex.getClass().getName());
        }
        try {
            Float.parseFloat("1_0");
        } catch (NumberFormatException ex) {
            System.out.println("parseFloat(\"1_0\") -> " + ex.getClass().getName());
        }
        try {
            Float.parseFloat(null);
        } catch (NullPointerException ex) {
            System.out.println("parseFloat(null) -> " + ex.getClass().getName());
        }

        section("shortValue-basic");
        System.out.println("new Float(123.99f).shortValue() = " + new Float(123.99f).shortValue());
        System.out.println("new Float(-123.99f).shortValue() = " + new Float(-123.99f).shortValue());
        System.out.println("new Float(32767f).shortValue() = " + new Float(32767f).shortValue());

        section("shortValue-special");
        System.out.println("NaN -> " + Float.valueOf(Float.NaN).shortValue());
        System.out.println("POSITIVE_INFINITY -> " + Float.valueOf(Float.POSITIVE_INFINITY).shortValue());
        System.out.println("NEGATIVE_INFINITY -> " + Float.valueOf(Float.NEGATIVE_INFINITY).shortValue());
        System.out.println("40000f -> " + Float.valueOf(40000f).shortValue());
        System.out.println("-40000f -> " + Float.valueOf(-40000f).shortValue());

        section("sum-basic");
        System.out.println("Float.sum(1.5f, 2.25f) = " + Float.sum(1.5f, 2.25f));
        System.out.println("Float.sum(-1.5f, 1.5f) = " + Float.sum(-1.5f, 1.5f));
        System.out.println("Float.sum(0.1f, 0.2f) = " + Float.sum(0.1f, 0.2f));
        System.out.println("与 + 运算符结果一致: " + (Float.sum(0.1f, 0.2f) == (0.1f + 0.2f)));
        System.out.println("Float.sum(Float.MAX_VALUE, Float.MAX_VALUE) = "
                + Float.sum(Float.MAX_VALUE, Float.MAX_VALUE));

        section("sum-special");
        System.out.println("Float.sum(Float.NaN, 1.0f) = " + Float.sum(Float.NaN, 1.0f));
        System.out.println("Float.sum(Float.POSITIVE_INFINITY, 1.0f) = "
                + Float.sum(Float.POSITIVE_INFINITY, 1.0f));
        System.out.println("Float.sum(POSITIVE_INFINITY, NEGATIVE_INFINITY) = "
                + Float.sum(Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY));

        section("toHexString-basic");
        System.out.println("1.0f -> " + Float.toHexString(1.0f));
        System.out.println("-1.0f -> " + Float.toHexString(-1.0f));
        System.out.println("2.0f -> " + Float.toHexString(2.0f));
        System.out.println("3.0f -> " + Float.toHexString(3.0f));
        System.out.println("0.5f -> " + Float.toHexString(0.5f));
        System.out.println("0.25f -> " + Float.toHexString(0.25f));
        System.out.println("Float.MAX_VALUE -> " + Float.toHexString(Float.MAX_VALUE));

        section("toHexString-special");
        System.out.println("Float.MIN_NORMAL -> " + Float.toHexString(Float.MIN_NORMAL));
        System.out.println("0.0f -> " + Float.toHexString(0.0f));
        System.out.println("-0.0f -> " + Float.toHexString(-0.0f));
        System.out.println("Float.MIN_VALUE -> " + Float.toHexString(Float.MIN_VALUE));
        System.out.println("Float.NaN -> " + Float.toHexString(Float.NaN));
        System.out.println("Float.POSITIVE_INFINITY -> " + Float.toHexString(Float.POSITIVE_INFINITY));
        System.out.println("Float.NEGATIVE_INFINITY -> " + Float.toHexString(Float.NEGATIVE_INFINITY));

        section("toString-static");
        System.out.println("Float.toString(1.5f) = " + Float.toString(1.5f));
        System.out.println("Float.toString(100.0f) = " + Float.toString(100.0f));
        System.out.println("Float.toString(0.001f) = " + Float.toString(0.001f));
        System.out.println("Float.toString(0.0001f) = " + Float.toString(0.0001f));
        System.out.println("Float.toString(10000000.0f) = " + Float.toString(10000000.0f));
        System.out.println("Float.toString(1.1f) = " + Float.toString(1.1f));

        section("toString-special");
        System.out.println("Float.toString(0.0f) = " + Float.toString(0.0f));
        System.out.println("Float.toString(-0.0f) = " + Float.toString(-0.0f));
        System.out.println("Float.toString(Float.NaN) = " + Float.toString(Float.NaN));
        System.out.println("Float.toString(Float.POSITIVE_INFINITY) = "
                + Float.toString(Float.POSITIVE_INFINITY));
        System.out.println("Float.toString(Float.NEGATIVE_INFINITY) = "
                + Float.toString(Float.NEGATIVE_INFINITY));

        section("toString-instance");
        System.out.println("new Float(2.5f).toString() = " + new Float(2.5f).toString());
        System.out.println("new Float(0.0001f).toString() = " + new Float(0.0001f).toString());
        System.out.println("new Float(Float.NaN).toString() = " + new Float(Float.NaN).toString());

        section("valueOf-string");
        Float fromString = Float.valueOf("3.14");
        System.out.println("Float.valueOf(\"3.14\") = " + fromString);
        System.out.println("Float.valueOf(\" 1.5f \") = " + Float.valueOf(" 1.5f "));
        System.out.println("Float.valueOf(\"0x1.8p1\") = " + Float.valueOf("0x1.8p1"));
        System.out.println("Float.valueOf(\"NaN\").isNaN() = " + Float.valueOf("NaN").isNaN());
        System.out.println("Float.valueOf(\"Infinity\") = " + Float.valueOf("Infinity"));
        System.out.println("负零: 1.0f / Float.valueOf(\"-0.0\") = "
                + (1.0f / Float.valueOf("-0.0")));

        section("valueOf-string-errors");
        try {
            Float.valueOf("abc");
        } catch (NumberFormatException ex) {
            System.out.println("Float.valueOf(\"abc\") -> " + ex.getClass().getName());
        }
        try {
            Float.valueOf((String) null);
        } catch (NullPointerException ex) {
            System.out.println("Float.valueOf((String) null) -> " + ex.getClass().getName());
        }
        try {
            Float.valueOf("");
        } catch (NumberFormatException ex) {
            System.out.println("Float.valueOf(\"\") -> " + ex.getClass().getName());
        }

        section("valueOf-float");
        Float boxed = Float.valueOf(1.5f);
        System.out.println("Float.valueOf(1.5f) = " + boxed);
        System.out.println("与 new Float(1.5f) 相等: " + boxed.equals(new Float(1.5f)));
        System.out.println("Float.valueOf(-0.0f) 保留负零: 1.0f / 结果 = "
                + (1.0f / Float.valueOf(-0.0f)));
        System.out.println("Float.valueOf(Float.NaN).isNaN() = " + Float.valueOf(Float.NaN).isNaN());
        System.out.println("Float.valueOf(Float.MAX_VALUE) = " + Float.valueOf(Float.MAX_VALUE));
    }
}
