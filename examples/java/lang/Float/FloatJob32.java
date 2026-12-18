// Float 的常量字段、构造器、数值转换、比较、哈希与位表示示例
public class FloatJob32 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("class-overview");
        Float price = new Float(19.9f);
        System.out.println("包装一个 float: " + price.floatValue());
        System.out.println("解析文本: " + Float.parseFloat("3.14"));
        System.out.println("再转回文本: " + price.toString());
        System.out.println("NaN 不等于自身: " + (Float.NaN == Float.NaN));
        System.out.println("Infinity 来自溢出: " + (Float.MAX_VALUE * 2));
        System.out.println("比较大小: " + Float.compare(1.0f, 2.0f));

        section("field-BYTES");
        System.out.println("Float.BYTES = " + Float.BYTES);
        System.out.println("Float.SIZE / Byte.SIZE = " + (Float.SIZE / Byte.SIZE));
        System.out.println("BYTES * 8 == SIZE: " + (Float.BYTES * 8 == Float.SIZE));

        section("constructors-basic");
        System.out.println("new Float(1.5f).floatValue() = " + new Float(1.5f).floatValue());
        System.out.println("new Float(1.5d).floatValue() = " + new Float(1.5d).floatValue());
        System.out.println("new Float(\"3.14\").floatValue() = " + new Float("3.14").floatValue());
        System.out.println("new Float(\"1.5f\").floatValue() = " + new Float("1.5f").floatValue());
        System.out.println("new Float(0.1d) 收窄到 float: " + new Float(0.1d).floatValue());
        System.out.println("等同于 0.1f: " + (new Float(0.1d).floatValue() == 0.1f));
        System.out.println("new Float(Double.MAX_VALUE) 溢出为: " + new Float(Double.MAX_VALUE).floatValue());
        System.out.println("new Float(\"NaN\").isNaN() = " + new Float("NaN").isNaN());
        System.out.println("与 valueOf(String) 结果相等: "
                + new Float("2.5").equals(Float.valueOf("2.5")));

        section("constructors-invalid");
        try {
            new Float("abc");
        } catch (NumberFormatException ex) {
            System.out.println("new Float(\"abc\") -> " + ex.getClass().getName());
            System.out.println("消息: " + ex.getMessage());
        }
        try {
            new Float("");
        } catch (NumberFormatException ex) {
            System.out.println("new Float(\"\") -> " + ex.getClass().getName());
            System.out.println("消息: " + ex.getMessage());
        }

        section("field-MAX_EXPONENT");
        System.out.println("Float.MAX_EXPONENT = " + Float.MAX_EXPONENT);
        System.out.println("Math.getExponent(Float.MAX_VALUE) = " + Math.getExponent(Float.MAX_VALUE));
        System.out.println("两者相等: " + (Float.MAX_EXPONENT == Math.getExponent(Float.MAX_VALUE)));

        section("field-MAX_VALUE");
        System.out.println("Float.MAX_VALUE = " + Float.MAX_VALUE);
        System.out.println("等于十六进制字面量 0x1.fffffeP+127f: " + (Float.MAX_VALUE == 0x1.fffffeP+127f));
        System.out.println("等于 intBitsToFloat(0x7f7fffff): "
                + (Float.MAX_VALUE == Float.intBitsToFloat(0x7f7fffff)));
        System.out.println("乘以 2 = " + (Float.MAX_VALUE * 2));

        section("field-MIN_EXPONENT");
        System.out.println("Float.MIN_EXPONENT = " + Float.MIN_EXPONENT);
        System.out.println("Math.getExponent(Float.MIN_NORMAL) = " + Math.getExponent(Float.MIN_NORMAL));
        System.out.println("两者相等: " + (Float.MIN_EXPONENT == Math.getExponent(Float.MIN_NORMAL)));

        section("field-MIN_NORMAL");
        System.out.println("Float.MIN_NORMAL = " + Float.MIN_NORMAL);
        System.out.println("等于 0x1.0p-126f: " + (Float.MIN_NORMAL == 0x1.0p-126f));
        System.out.println("等于 intBitsToFloat(0x00800000): "
                + (Float.MIN_NORMAL == Float.intBitsToFloat(0x00800000)));
        System.out.println("除以 2（变成非规格化数）: " + (Float.MIN_NORMAL / 2));
        System.out.println("除以 2 仍大于 0: " + (Float.MIN_NORMAL / 2 > 0));

        section("field-MIN_VALUE");
        System.out.println("Float.MIN_VALUE = " + Float.MIN_VALUE);
        System.out.println("等于 0x0.000002P-126f: " + (Float.MIN_VALUE == 0x0.000002P-126f));
        System.out.println("等于 intBitsToFloat(0x1): " + (Float.MIN_VALUE == Float.intBitsToFloat(0x1)));
        System.out.println("大于 0: " + (Float.MIN_VALUE > 0));
        System.out.println("除以 2 = " + (Float.MIN_VALUE / 2));

        section("field-NEGATIVE_INFINITY");
        System.out.println("Float.NEGATIVE_INFINITY = " + Float.NEGATIVE_INFINITY);
        System.out.println("等于 -1.0f / 0.0f: " + (Float.NEGATIVE_INFINITY == -1.0f / 0.0f));
        System.out.println("等于 intBitsToFloat(0xff800000): "
                + (Float.NEGATIVE_INFINITY == Float.intBitsToFloat(0xff800000)));
        System.out.println("Float.isInfinite: " + Float.isInfinite(Float.NEGATIVE_INFINITY));

        section("field-NaN");
        System.out.println("Float.NaN = " + Float.NaN);
        System.out.println("NaN == NaN: " + (Float.NaN == Float.NaN));
        System.out.println("Float.isNaN(Float.NaN): " + Float.isNaN(Float.NaN));
        System.out.println("Float.isNaN(0.0f / 0.0f): " + Float.isNaN(0.0f / 0.0f));
        System.out.println("等于 intBitsToFloat(0x7fc00000) 的结果: "
                + Float.isNaN(Float.intBitsToFloat(0x7fc00000)));

        section("field-POSITIVE_INFINITY");
        System.out.println("Float.POSITIVE_INFINITY = " + Float.POSITIVE_INFINITY);
        System.out.println("等于 1.0f / 0.0f: " + (Float.POSITIVE_INFINITY == 1.0f / 0.0f));
        System.out.println("等于 intBitsToFloat(0x7f800000): "
                + (Float.POSITIVE_INFINITY == Float.intBitsToFloat(0x7f800000)));
        System.out.println("Float.MAX_VALUE * 2 = " + (Float.MAX_VALUE * 2));
        System.out.println("Float.isInfinite: " + Float.isInfinite(Float.POSITIVE_INFINITY));

        section("field-SIZE");
        System.out.println("Float.SIZE = " + Float.SIZE);
        System.out.println("Float.SIZE / 8 = " + (Float.SIZE / 8));
        System.out.println("SIZE == 32: " + (Float.SIZE == 32));

        section("field-TYPE");
        System.out.println("Float.TYPE == float.class: " + (Float.TYPE == float.class));
        System.out.println("Float.TYPE.getName(): " + Float.TYPE.getName());
        System.out.println("Float.TYPE == Float.class: " + (Float.TYPE == Float.class));
        System.out.println("Float.class.getName(): " + Float.class.getName());

        section("byteValue-basic");
        System.out.println("new Float(100.5f).byteValue() = " + new Float(100.5f).byteValue());
        System.out.println("new Float(130.0f).byteValue() = " + new Float(130.0f).byteValue());
        System.out.println("new Float(300.0f).byteValue() = " + new Float(300.0f).byteValue());
        System.out.println("new Float(-3.9f).byteValue() = " + new Float(-3.9f).byteValue());
        System.out.println("new Float(Float.NaN).byteValue() = " + new Float(Float.NaN).byteValue());
        System.out.println("new Float(Infinity).byteValue() = " + new Float(Float.POSITIVE_INFINITY).byteValue());

        section("compare-basic");
        System.out.println("Float.compare(1.0f, 2.0f) = " + Float.compare(1.0f, 2.0f));
        System.out.println("Float.compare(2.0f, 1.0f) = " + Float.compare(2.0f, 1.0f));
        System.out.println("Float.compare(1.5f, 1.5f) = " + Float.compare(1.5f, 1.5f));
        System.out.println("Float.compare(NaN, Infinity) = " + Float.compare(Float.NaN, Float.POSITIVE_INFINITY));
        System.out.println("Float.compare(Infinity, NaN) = " + Float.compare(Float.POSITIVE_INFINITY, Float.NaN));
        System.out.println("Float.compare(NaN, NaN) = " + Float.compare(Float.NaN, Float.NaN));
        System.out.println("Float.compare(0.0f, -0.0f) = " + Float.compare(0.0f, -0.0f));
        System.out.println("Float.compare(-0.0f, 0.0f) = " + Float.compare(-0.0f, 0.0f));

        section("compareTo-basic");
        System.out.println("1.5f compareTo 2.5f = " + Float.valueOf(1.5f).compareTo(Float.valueOf(2.5f)));
        System.out.println("2.5f compareTo 1.5f = " + Float.valueOf(2.5f).compareTo(Float.valueOf(1.5f)));
        System.out.println("1.5f compareTo 1.5f = " + Float.valueOf(1.5f).compareTo(Float.valueOf(1.5f)));
        System.out.println("new Float(NaN) compareTo new Float(NaN) = "
                + new Float(Float.NaN).compareTo(new Float(Float.NaN)));
        System.out.println("NaN compareTo Infinity = "
                + new Float(Float.NaN).compareTo(new Float(Float.POSITIVE_INFINITY)));
        System.out.println("+0.0f compareTo -0.0f = "
                + new Float(0.0f).compareTo(new Float(-0.0f)));
        try {
            new Float(1.0f).compareTo(null);
        } catch (NullPointerException ex) {
            System.out.println("compareTo(null) -> " + ex.getClass().getName());
        }

        section("doubleValue-basic");
        System.out.println("new Float(1.5f).doubleValue() = " + new Float(1.5f).doubleValue());
        System.out.println("new Float(0.1f).doubleValue() = " + new Float(0.1f).doubleValue());
        System.out.println("与 (double) 0.1f 一致: " + (new Float(0.1f).doubleValue() == (double) 0.1f));
        System.out.println("new Float(Float.MAX_VALUE).doubleValue() = " + new Float(Float.MAX_VALUE).doubleValue());
        System.out.println("new Float(Float.NaN).doubleValue() isNaN = "
                + Double.isNaN(new Float(Float.NaN).doubleValue()));
        System.out.println("new Float(Infinity).doubleValue() = "
                + new Float(Float.POSITIVE_INFINITY).doubleValue());
        double negativeZeroDouble = new Float(-0.0f).doubleValue();
        System.out.println("new Float(-0.0f).doubleValue() -> 1.0 / 它 = " + (1.0 / negativeZeroDouble));

        section("equals-basic");
        System.out.println("1.5f equals 1.5f: " + Float.valueOf(1.5f).equals(Float.valueOf(1.5f)));
        System.out.println("NaN equals NaN: " + new Float(Float.NaN).equals(new Float(Float.NaN)));
        System.out.println("+0.0f equals -0.0f: " + Float.valueOf(0.0f).equals(Float.valueOf(-0.0f)));
        System.out.println("1.0f equals null: " + new Float(1.0f).equals(null));
        System.out.println("Float 1.0f equals Double 1.0: " + new Float(1.0f).equals(Double.valueOf(1.0)));
        System.out.println("1.0f equals 字符串: " + new Float(1.0f).equals("1.0"));
        System.out.println("0.1f equals Float.valueOf(0.1f): " + new Float(0.1f).equals(Float.valueOf(0.1f)));

        section("floatToIntBits-basic");
        System.out.println("1.0f -> 0x" + Integer.toHexString(Float.floatToIntBits(1.0f)));
        System.out.println("-1.0f -> 0x" + Integer.toHexString(Float.floatToIntBits(-1.0f)));
        System.out.println("1.5f -> 0x" + Integer.toHexString(Float.floatToIntBits(1.5f)));
        System.out.println("0.0f -> 0x" + Integer.toHexString(Float.floatToIntBits(0.0f)));
        System.out.println("-0.0f -> 0x" + Integer.toHexString(Float.floatToIntBits(-0.0f)));
        System.out.println("Infinity -> 0x" + Integer.toHexString(Float.floatToIntBits(Float.POSITIVE_INFINITY)));
        System.out.println("-Infinity -> 0x" + Integer.toHexString(Float.floatToIntBits(Float.NEGATIVE_INFINITY)));
        System.out.println("NaN -> 0x" + Integer.toHexString(Float.floatToIntBits(Float.NaN)));
        float payloadNaN1 = Float.intBitsToFloat(0x7fc00001);
        System.out.println("带载荷的 NaN -> 0x" + Integer.toHexString(Float.floatToIntBits(payloadNaN1)));
        System.out.println("十进制: floatToIntBits(1.0f) = " + Float.floatToIntBits(1.0f));

        section("floatToRawIntBits-basic");
        System.out.println("1.0f -> 0x" + Integer.toHexString(Float.floatToRawIntBits(1.0f)));
        System.out.println("1.5f -> 0x" + Integer.toHexString(Float.floatToRawIntBits(1.5f)));
        System.out.println("-0.0f -> 0x" + Integer.toHexString(Float.floatToRawIntBits(-0.0f)));
        System.out.println("Infinity -> 0x" + Integer.toHexString(Float.floatToRawIntBits(Float.POSITIVE_INFINITY)));
        System.out.println("NaN -> 0x" + Integer.toHexString(Float.floatToRawIntBits(Float.NaN)));
        float payloadNaN2 = Float.intBitsToFloat(0x7fc00001);
        System.out.println("保留 NaN 载荷: 0x" + Integer.toHexString(Float.floatToRawIntBits(payloadNaN2)));
        System.out.println("对照 floatToIntBits 折叠为: 0x" + Integer.toHexString(Float.floatToIntBits(payloadNaN2)));
        System.out.println("往返: floatToRawIntBits(intBitsToFloat(0x3fc00000)) = 0x"
                + Integer.toHexString(Float.floatToRawIntBits(Float.intBitsToFloat(0x3fc00000))));

        section("floatValue-basic");
        System.out.println("new Float(1.25f).floatValue() = " + new Float(1.25f).floatValue());
        System.out.println("new Float(0.1f).floatValue() = " + new Float(0.1f).floatValue());
        System.out.println("new Float(Float.MAX_VALUE).floatValue() == Float.MAX_VALUE: "
                + (new Float(Float.MAX_VALUE).floatValue() == Float.MAX_VALUE));
        System.out.println("new Float(Float.NaN).floatValue() isNaN: "
                + Float.isNaN(new Float(Float.NaN).floatValue()));
        float negativeZeroFloat = new Float(-0.0f).floatValue();
        System.out.println("new Float(-0.0f).floatValue() -> 1.0f / 它 = " + (1.0f / negativeZeroFloat));

        section("hashCode-basic");
        System.out.println("new Float(1.0f).hashCode() = " + new Float(1.0f).hashCode());
        System.out.println("十六进制: 0x" + Integer.toHexString(new Float(1.0f).hashCode()));
        System.out.println("Float.hashCode(1.0f) == new Float(1.0f).hashCode(): "
                + (Float.hashCode(1.0f) == new Float(1.0f).hashCode()));
        System.out.println("Float.hashCode(0.0f) = " + Float.hashCode(0.0f));
        System.out.println("Float.hashCode(-0.0f) = " + Float.hashCode(-0.0f));
        System.out.println("Float.hashCode(NaN) = " + Float.hashCode(Float.NaN));
        System.out.println("与 floatToIntBits 一致: " + (Float.hashCode(-1.0f) == Float.floatToIntBits(-1.0f)));

        section("intBitsToFloat-basic");
        System.out.println("0x3f800000 -> " + Float.intBitsToFloat(0x3f800000));
        System.out.println("0xbf800000 -> " + Float.intBitsToFloat(0xbf800000));
        System.out.println("0x7f800000 -> " + Float.intBitsToFloat(0x7f800000));
        System.out.println("0xff800000 -> " + Float.intBitsToFloat(0xff800000));
        System.out.println("0x7fc00000 isNaN = " + Float.isNaN(Float.intBitsToFloat(0x7fc00000)));
        System.out.println("0x7f800001 isNaN = " + Float.isNaN(Float.intBitsToFloat(0x7f800001)));
        System.out.println("0xffffffff isNaN = " + Float.isNaN(Float.intBitsToFloat(0xffffffff)));
        System.out.println("0x00000000 -> " + Float.intBitsToFloat(0));
        float negativeZeroInt = Float.intBitsToFloat(0x80000000);
        System.out.println("0x80000000 -> " + negativeZeroInt + "，1.0f / 它 = " + (1.0f / negativeZeroInt));
        System.out.println("0x00000001 == Float.MIN_VALUE: "
                + (Float.intBitsToFloat(0x00000001) == Float.MIN_VALUE));
    }
}
