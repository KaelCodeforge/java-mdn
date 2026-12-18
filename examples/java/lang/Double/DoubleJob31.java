// Double 的常量字段、构造器、数值转换、比较、哈希与位表示示例
public class DoubleJob31 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("class-overview");
        Double price = new Double(19.9);
        System.out.println("包装一个 double: " + price.doubleValue());
        System.out.println("解析文本: " + Double.parseDouble("3.14"));
        System.out.println("再转回文本: " + price.toString());
        System.out.println("NaN 不等于自身: " + (Double.NaN == Double.NaN));
        System.out.println("Infinity 来自溢出: " + Double.MAX_VALUE * 2);
        System.out.println("比较大小: " + Double.compare(1.0, 2.0));

        section("field-bytes");
        System.out.println("Double.BYTES = " + Double.BYTES);
        System.out.println("Double.SIZE / 8 = " + (Double.SIZE / 8));
        System.out.println("BYTES * 8 == SIZE: " + (Double.BYTES * 8 == Double.SIZE));

        section("field-max-exponent");
        System.out.println("Double.MAX_EXPONENT = " + Double.MAX_EXPONENT);
        System.out.println("Math.getExponent(Double.MAX_VALUE) = " + Math.getExponent(Double.MAX_VALUE));
        System.out.println("两者相等: " + (Double.MAX_EXPONENT == Math.getExponent(Double.MAX_VALUE)));

        section("field-max-value");
        System.out.println("Double.MAX_VALUE = " + Double.MAX_VALUE);
        System.out.println("乘以 2 = " + (Double.MAX_VALUE * 2));
        System.out.println("等于十六进制字面量 0x1.fffffffffffffP+1023: " + (Double.MAX_VALUE == 0x1.fffffffffffffP+1023));

        section("field-min-exponent");
        System.out.println("Double.MIN_EXPONENT = " + Double.MIN_EXPONENT);
        System.out.println("Math.getExponent(Double.MIN_NORMAL) = " + Math.getExponent(Double.MIN_NORMAL));
        System.out.println("两者相等: " + (Double.MIN_EXPONENT == Math.getExponent(Double.MIN_NORMAL)));

        section("field-min-normal");
        System.out.println("Double.MIN_NORMAL = " + Double.MIN_NORMAL);
        System.out.println("等于 0x1.0p-1022: " + (Double.MIN_NORMAL == 0x1.0p-1022));
        System.out.println("等于 longBitsToDouble(0x0010000000000000L): "
                + (Double.MIN_NORMAL == Double.longBitsToDouble(0x0010000000000000L)));

        section("field-min-value");
        System.out.println("Double.MIN_VALUE = " + Double.MIN_VALUE);
        System.out.println("等于 0x0.0000000000001P-1022: " + (Double.MIN_VALUE == 0x0.0000000000001P-1022));
        System.out.println("等于 longBitsToDouble(0x1L): " + (Double.MIN_VALUE == Double.longBitsToDouble(0x1L)));
        System.out.println("除以 2 = " + (Double.MIN_VALUE / 2));

        section("field-negative-infinity");
        System.out.println("Double.NEGATIVE_INFINITY = " + Double.NEGATIVE_INFINITY);
        System.out.println("-1.0 / 0.0 相等: " + (Double.NEGATIVE_INFINITY == -1.0 / 0.0));
        System.out.println("等于 longBitsToDouble(0xfff0000000000000L): "
                + (Double.NEGATIVE_INFINITY == Double.longBitsToDouble(0xfff0000000000000L)));
        System.out.println("Double.isInfinite: " + Double.isInfinite(Double.NEGATIVE_INFINITY));

        section("field-nan");
        System.out.println("Double.NaN = " + Double.NaN);
        System.out.println("NaN == NaN: " + (Double.NaN == Double.NaN));
        System.out.println("Double.isNaN(Double.NaN): " + Double.isNaN(Double.NaN));
        System.out.println("0.0d / 0.0 是 NaN: " + Double.isNaN(0.0d / 0.0));
        System.out.println("等于 longBitsToDouble(0x7ff8000000000000L) 的结果: "
                + Double.isNaN(Double.longBitsToDouble(0x7ff8000000000000L)));

        section("field-positive-infinity");
        System.out.println("Double.POSITIVE_INFINITY = " + Double.POSITIVE_INFINITY);
        System.out.println("1.0 / 0.0 相等: " + (Double.POSITIVE_INFINITY == 1.0 / 0.0));
        System.out.println("等于 longBitsToDouble(0x7ff0000000000000L): "
                + (Double.POSITIVE_INFINITY == Double.longBitsToDouble(0x7ff0000000000000L)));
        System.out.println("Double.MAX_VALUE * 2 = " + (Double.MAX_VALUE * 2));

        section("field-size");
        System.out.println("Double.SIZE = " + Double.SIZE);
        System.out.println("Double.BYTES * 8 = " + (Double.BYTES * 8));
        System.out.println("SIZE == 64: " + (Double.SIZE == 64));

        section("field-type");
        System.out.println("Double.TYPE == double.class: " + (Double.TYPE == double.class));
        System.out.println("Double.TYPE.getName(): " + Double.TYPE.getName());
        System.out.println("Double.TYPE.isPrimitive(): " + Double.TYPE.isPrimitive());
        System.out.println("Double.class == Double.TYPE: " + (Double.class == Double.TYPE));

        section("constructors-string");
        Double fromText = new Double("3.14");
        System.out.println("new Double(\"3.14\") = " + fromText);
        System.out.println("doubleValue() = " + fromText.doubleValue());
        System.out.println("new Double(\" -2.5e2 \") = " + new Double(" -2.5e2 "));
        System.out.println("new Double(\"0x1.8p1\") = " + new Double("0x1.8p1"));

        section("constructors-string-invalid");
        try {
            new Double("abc");
        } catch (NumberFormatException e) {
            System.out.println("类型 = " + e.getClass().getName());
            System.out.println("消息 = " + e.getMessage());
        }
        try {
            new Double("");
        } catch (NumberFormatException e) {
            System.out.println("空串 -> " + e.getClass().getName());
        }
        try {
            new Double((String) null);
        } catch (NullPointerException e) {
            System.out.println("null 字符串 -> " + e.getClass().getName());
        }

        section("constructors-double");
        Double positive = new Double(1.5);
        System.out.println("new Double(1.5) = " + positive);
        System.out.println("doubleValue() = " + positive.doubleValue());
        System.out.println("new Double(-0.0) = " + new Double(-0.0));
        System.out.println("new Double(Double.NaN) = " + new Double(Double.NaN));
        System.out.println("new Double(Double.POSITIVE_INFINITY) = " + new Double(Double.POSITIVE_INFINITY));

        section("byteValue-basic");
        System.out.println("new Double(65.9).byteValue() = " + new Double(65.9).byteValue());
        System.out.println("new Double(-65.9).byteValue() = " + new Double(-65.9).byteValue());
        System.out.println("new Double(200.0).byteValue() = " + new Double(200.0).byteValue());
        System.out.println("new Double(Double.NaN).byteValue() = " + new Double(Double.NaN).byteValue());
        System.out.println("new Double(Double.POSITIVE_INFINITY).byteValue() = " + new Double(Double.POSITIVE_INFINITY).byteValue());

        section("compare-basic");
        System.out.println("Double.compare(1.0, 2.0) = " + Double.compare(1.0, 2.0));
        System.out.println("Double.compare(2.0, 1.0) = " + Double.compare(2.0, 1.0));
        System.out.println("Double.compare(1.0, 1.0) = " + Double.compare(1.0, 1.0));
        System.out.println("Double.compare(0.0, -0.0) = " + Double.compare(0.0, -0.0));
        System.out.println("Double.compare(-0.0, 0.0) = " + Double.compare(-0.0, 0.0));

        section("compare-nan");
        System.out.println("Double.compare(NaN, NaN) = " + Double.compare(Double.NaN, Double.NaN));
        System.out.println("Double.compare(NaN, POSITIVE_INFINITY) = " + Double.compare(Double.NaN, Double.POSITIVE_INFINITY));
        System.out.println("Double.compare(POSITIVE_INFINITY, NaN) = " + Double.compare(Double.POSITIVE_INFINITY, Double.NaN));
        System.out.println("NaN > 任何非 NaN: " + (Double.compare(Double.NaN, Double.MAX_VALUE) > 0));

        section("compareTo-basic");
        Double one = new Double(1.5);
        Double two = new Double(2.5);
        System.out.println("1.5 compareTo 2.5 = " + one.compareTo(two));
        System.out.println("2.5 compareTo 1.5 = " + two.compareTo(one));
        System.out.println("1.5 compareTo 1.5 = " + one.compareTo(new Double(1.5)));

        section("compareTo-special");
        System.out.println("NaN compareTo NaN = " + new Double(Double.NaN).compareTo(new Double(Double.NaN)));
        System.out.println("NaN compareTo POSITIVE_INFINITY = "
                + new Double(Double.NaN).compareTo(new Double(Double.POSITIVE_INFINITY)));
        System.out.println("+0.0 compareTo -0.0 = " + new Double(0.0).compareTo(new Double(-0.0)));

        section("doubleToLongBits-basic");
        System.out.println("1.0 -> 0x" + Long.toHexString(Double.doubleToLongBits(1.0)));
        System.out.println("-2.0 -> 0x" + Long.toHexString(Double.doubleToLongBits(-2.0)));
        System.out.println("0.0 -> 0x" + Long.toHexString(Double.doubleToLongBits(0.0)));
        System.out.println("-0.0 -> 0x" + Long.toHexString(Double.doubleToLongBits(-0.0)));
        System.out.println("回程 longBitsToDouble == 3.14: "
                + (Double.longBitsToDouble(Double.doubleToLongBits(3.14)) == 3.14));

        section("doubleToLongBits-special");
        System.out.println("POSITIVE_INFINITY -> 0x" + Long.toHexString(Double.doubleToLongBits(Double.POSITIVE_INFINITY)));
        System.out.println("NEGATIVE_INFINITY -> 0x" + Long.toHexString(Double.doubleToLongBits(Double.NEGATIVE_INFINITY)));
        System.out.println("NaN -> 0x" + Long.toHexString(Double.doubleToLongBits(Double.NaN)));
        System.out.println("0.0d / 0.0 -> 0x" + Long.toHexString(Double.doubleToLongBits(0.0d / 0.0)));

        section("doubleToRawLongBits-basic");
        System.out.println("1.0 raw -> 0x" + Long.toHexString(Double.doubleToRawLongBits(1.0)));
        System.out.println("与 doubleToLongBits(1.0) 相同: "
                + (Double.doubleToRawLongBits(1.0) == Double.doubleToLongBits(1.0)));
        System.out.println("-0.75 raw -> 0x" + Long.toHexString(Double.doubleToRawLongBits(-0.75)));
        System.out.println("roundtrip: " + Double.longBitsToDouble(Double.doubleToRawLongBits(-0.75)));

        section("doubleToRawLongBits-special");
        System.out.println("POSITIVE_INFINITY raw -> 0x" + Long.toHexString(Double.doubleToRawLongBits(Double.POSITIVE_INFINITY)));
        System.out.println("NEGATIVE_INFINITY raw -> 0x" + Long.toHexString(Double.doubleToRawLongBits(Double.NEGATIVE_INFINITY)));
        System.out.println("NaN raw -> 0x" + Long.toHexString(Double.doubleToRawLongBits(Double.NaN)));
        System.out.println("0.0d / 0.0 raw -> 0x" + Long.toHexString(Double.doubleToRawLongBits(0.0d / 0.0)));

        section("doubleValue-basic");
        Double value = new Double(3.5);
        double raw = value.doubleValue();
        System.out.println("doubleValue() = " + raw);
        System.out.println("doubleValue() == 3.5: " + (raw == 3.5));
        System.out.println("new Double(-0.0).doubleValue() = " + new Double(-0.0).doubleValue());
        System.out.println("new Double(Double.NaN).doubleValue() 是 NaN: "
                + Double.isNaN(new Double(Double.NaN).doubleValue()));

        section("equals-basic");
        Double one2 = new Double(1.0);
        System.out.println("1.0 equals 1.0 = " + one2.equals(new Double(1.0)));
        System.out.println("1.0 equals 2.0 = " + one2.equals(new Double(2.0)));
        System.out.println("与 null 比较 = " + one2.equals(null));
        System.out.println("与 String 比较 = " + one2.equals("1.0"));

        section("equals-special");
        System.out.println("NaN equals NaN = " + new Double(Double.NaN).equals(new Double(Double.NaN)));
        System.out.println("+0.0 equals -0.0 = " + new Double(0.0).equals(new Double(-0.0)));
        System.out.println("NaN == NaN（运算符）= " + (Double.NaN == Double.NaN));
        System.out.println("+0.0 == -0.0（运算符）= " + (0.0 == -0.0));

        section("floatValue-basic");
        System.out.println("new Double(1.5).floatValue() = " + new Double(1.5).floatValue());
        System.out.println("new Double(0.1).floatValue() = " + new Double(0.1).floatValue());
        System.out.println("new Double(-2.75).floatValue() = " + new Double(-2.75).floatValue());
        System.out.println("new Double(1e300).floatValue() = " + new Double(1e300).floatValue());

        section("hashCode-basic");
        Double one3 = new Double(1.0);
        System.out.println("new Double(1.0).hashCode() = " + one3.hashCode());
        System.out.println("Double.hashCode(1.0) = " + Double.hashCode(1.0));
        System.out.println("两者相等 = " + (one3.hashCode() == Double.hashCode(1.0)));
        long bits = Double.doubleToLongBits(1.0);
        System.out.println("(int)(bits ^ (bits >>> 32)) = " + (int) (bits ^ (bits >>> 32)));

        section("hashCode-special");
        System.out.println("Double.hashCode(0.0) = " + Double.hashCode(0.0));
        System.out.println("Double.hashCode(-0.0) = " + Double.hashCode(-0.0));
        System.out.println("Double.hashCode(Double.NaN) = " + Double.hashCode(Double.NaN));
        System.out.println("Double.hashCode(Double.POSITIVE_INFINITY) = " + Double.hashCode(Double.POSITIVE_INFINITY));

        section("intValue-basic");
        System.out.println("new Double(3.99).intValue() = " + new Double(3.99).intValue());
        System.out.println("new Double(-3.99).intValue() = " + new Double(-3.99).intValue());
        System.out.println("new Double(42.0).intValue() = " + new Double(42.0).intValue());
        System.out.println("new Double(1e20).intValue() = " + new Double(1e20).intValue());
        System.out.println("new Double(Double.NaN).intValue() = " + new Double(Double.NaN).intValue());
        System.out.println("new Double(Double.POSITIVE_INFINITY).intValue() = " + new Double(Double.POSITIVE_INFINITY).intValue());
    }
}
