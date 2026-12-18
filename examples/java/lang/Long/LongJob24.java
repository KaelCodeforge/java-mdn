// Long 的字段、构造器、比较、无符号算术与位运算成员示例
public class LongJob24 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("field-bytes");
        System.out.println("Long.BYTES = " + Long.BYTES);
        System.out.println("Long.SIZE / 8 = " + (Long.SIZE / 8));
        System.out.println("SIZE == BYTES * 8: " + (Long.SIZE == Long.BYTES * 8));

        section("field-max");
        System.out.println("Long.MAX_VALUE = " + Long.MAX_VALUE);
        System.out.println("Long.MAX_VALUE + 1 = " + (Long.MAX_VALUE + 1));
        System.out.println("等于 parseLong(\"9223372036854775807\"): " + (Long.MAX_VALUE == Long.parseLong("9223372036854775807")));

        section("field-min");
        System.out.println("Long.MIN_VALUE = " + Long.MIN_VALUE);
        System.out.println("十六进制: 0x" + Long.toHexString(Long.MIN_VALUE));
        System.out.println("Long.MIN_VALUE - 1 = " + (Long.MIN_VALUE - 1));
        System.out.println("Math.abs(MIN_VALUE) 仍是 MIN_VALUE: " + (Math.abs(Long.MIN_VALUE) == Long.MIN_VALUE));

        section("field-size");
        System.out.println("Long.SIZE = " + Long.SIZE);
        System.out.println("Long.SIZE == Long.BYTES * 8: " + (Long.SIZE == Long.BYTES * 8));
        System.out.println("Long.MAX_VALUE 的二进制位数: " + Long.toBinaryString(Long.MAX_VALUE).length());

        section("field-type");
        System.out.println("Long.TYPE == long.class: " + (Long.TYPE == long.class));
        System.out.println("Long.TYPE.getName(): " + Long.TYPE.getName());
        System.out.println("Long.class.getName(): " + Long.class.getName());
        System.out.println("Long.TYPE.isPrimitive(): " + Long.TYPE.isPrimitive());

        section("constructors-basic");
        Long fromLong = new Long(42L);
        Long fromString = new Long("123");
        System.out.println("new Long(42L) = " + fromLong);
        System.out.println("new Long(\"123\") = " + fromString);
        System.out.println("new Long(\"-9223372036854775808\") = " + new Long("-9223372036854775808"));

        section("constructors-invalid");
        try {
            new Long("abc");
        } catch (NumberFormatException ex) {
            System.out.println("new Long(\"abc\") -> " + ex.getClass().getName());
            System.out.println("message: " + ex.getMessage());
        }
        try {
            new Long("");
        } catch (NumberFormatException ex) {
            System.out.println("new Long(\"\") -> " + ex.getClass().getName());
        }

        section("bitCount-basic");
        System.out.println("bitCount(0L) = " + Long.bitCount(0L));
        System.out.println("bitCount(0xFFL) = " + Long.bitCount(0xFFL));
        System.out.println("bitCount(-1L) = " + Long.bitCount(-1L));
        System.out.println("bitCount(Long.MAX_VALUE) = " + Long.bitCount(Long.MAX_VALUE));
        System.out.println("bitCount(Long.MIN_VALUE) = " + Long.bitCount(Long.MIN_VALUE));

        section("byteValue-basic");
        Long small = Long.valueOf(42L);
        Long big = Long.valueOf(0x1FFL);
        System.out.println("42L -> byte: " + small.byteValue());
        System.out.println("511L (0x1FF) 截断低 8 位 -> " + big.byteValue());
        System.out.println("128L -> byte: " + Long.valueOf(128L).byteValue());
        System.out.println("和直接强转一致: " + (big.byteValue() == (byte) 0x1FFL));

        section("compare-basic");
        System.out.println("compare(1L, 2L) = " + Long.compare(1L, 2L));
        System.out.println("compare(2L, 2L) = " + Long.compare(2L, 2L));
        System.out.println("compare(3L, 2L) = " + Long.compare(3L, 2L));
        System.out.println("compare(MIN_VALUE, MAX_VALUE) = " + Long.compare(Long.MIN_VALUE, Long.MAX_VALUE));
        System.out.println("与 compareTo 结果一致: " + (Long.compare(1L, 2L) == Long.valueOf(1L).compareTo(2L)));

        section("compareTo-basic");
        Long one = Long.valueOf(1L);
        Long two = Long.valueOf(2L);
        System.out.println("1.compareTo(2) = " + one.compareTo(two));
        System.out.println("2.compareTo(2) = " + two.compareTo(Long.valueOf(2L)));
        System.out.println("2.compareTo(1) = " + two.compareTo(one));
        System.out.println("MIN.compareTo(MAX) = " + Long.valueOf(Long.MIN_VALUE).compareTo(Long.MAX_VALUE));

        section("compareTo-null");
        try {
            Long.valueOf(1L).compareTo(null);
        } catch (NullPointerException ex) {
            System.out.println("compareTo(null) -> " + ex.getClass().getName());
        }

        section("compareUnsigned-basic");
        System.out.println("有符号 compare(-1L, 1L) = " + Long.compare(-1L, 1L));
        System.out.println("无符号 compareUnsigned(-1L, 1L) = " + Long.compareUnsigned(-1L, 1L));
        System.out.println("compareUnsigned(Long.MIN_VALUE, Long.MAX_VALUE) = " + Long.compareUnsigned(Long.MIN_VALUE, Long.MAX_VALUE));
        System.out.println("compareUnsigned(-1L, -1L) = " + Long.compareUnsigned(-1L, -1L));

        section("decode-basic");
        System.out.println("decode(\"123\") = " + Long.decode("123"));
        System.out.println("decode(\"0x1F\") = " + Long.decode("0x1F"));
        System.out.println("decode(\"#1F\") = " + Long.decode("#1F"));
        System.out.println("decode(\"017\") = " + Long.decode("017"));
        System.out.println("decode(\"-0x10\") = " + Long.decode("-0x10"));
        System.out.println("decode(\"+123\") = " + Long.decode("+123"));
        System.out.println("decode(\"-9223372036854775808\") = " + Long.decode("-9223372036854775808"));

        section("decode-invalid");
        try {
            Long.decode("");
        } catch (NumberFormatException ex) {
            System.out.println("decode(\"\") -> " + ex.getClass().getName());
        }
        try {
            Long.decode(" 1");
        } catch (NumberFormatException ex) {
            System.out.println("decode(\" 1\")（含空格）-> " + ex.getClass().getName());
        }
        try {
            Long.decode("1_0");
        } catch (NumberFormatException ex) {
            System.out.println("decode(\"1_0\")（不支持下划线）-> " + ex.getClass().getName());
        }
        try {
            Long.decode("9223372036854775808");
        } catch (NumberFormatException ex) {
            System.out.println("decode(\"9223372036854775808\")（超出上限）-> " + ex.getClass().getName());
        }
        try {
            Long.decode("1-0");
        } catch (NumberFormatException ex) {
            System.out.println("decode(\"1-0\")（符号位置不对）-> " + ex.getClass().getName());
        }

        section("divideUnsigned-basic");
        System.out.println("有符号 -2L / 2L = " + (-2L / 2L));
        System.out.println("无符号 divideUnsigned(-2L, 2L) = " + Long.divideUnsigned(-2L, 2L));
        System.out.println("divideUnsigned(-1L, 2L) = " + Long.divideUnsigned(-1L, 2L));
        System.out.println("divideUnsigned(Long.MIN_VALUE, -1L) = " + Long.divideUnsigned(Long.MIN_VALUE, -1L));
        System.out.println("divideUnsigned(-1L, -1L) = " + Long.divideUnsigned(-1L, -1L));

        section("divideUnsigned-zero");
        try {
            Long.divideUnsigned(10L, 0L);
        } catch (ArithmeticException ex) {
            System.out.println("divideUnsigned(10L, 0L) -> " + ex.getClass().getName());
            System.out.println("message: " + ex.getMessage());
        }
        try {
            Long.divideUnsigned(-10L, 0L);
        } catch (ArithmeticException ex) {
            System.out.println("divideUnsigned(-10L, 0L) -> " + ex.getClass().getName());
        }

        section("doubleValue-basic");
        System.out.println("Long.valueOf(42L).doubleValue() = " + Long.valueOf(42L).doubleValue());
        System.out.println("Long.valueOf(-7L).doubleValue() = " + Long.valueOf(-7L).doubleValue());
        System.out.println("Long.MAX_VALUE 转 double = " + Long.valueOf(Long.MAX_VALUE).doubleValue());
        System.out.println("超出精度后 MAX 与 MAX-1 转 double 相等: " + (Long.valueOf(Long.MAX_VALUE).doubleValue() == Long.valueOf(Long.MAX_VALUE - 1).doubleValue()));

        section("equals-basic");
        Long a = Long.valueOf(1000L);
        Long b = Long.valueOf(1000L);
        Long c = Long.valueOf(2000L);
        System.out.println("a.equals(b)（值相同）: " + a.equals(b));
        System.out.println("a.equals(c)（值不同）: " + a.equals(c));
        System.out.println("a == b（缓存外是两个对象）: " + (a == b));
        System.out.println("a.equals(1000)（Integer）: " + a.equals(1000));
        System.out.println("a.equals(null): " + a.equals(null));

        section("equals-cache");
        System.out.println("Long.valueOf(127L) == Long.valueOf(127L): " + (Long.valueOf(127L) == Long.valueOf(127L)));
        System.out.println("Long.valueOf(-128L) == Long.valueOf(-128L): " + (Long.valueOf(-128L) == Long.valueOf(-128L)));
        System.out.println("Long.valueOf(128L) == Long.valueOf(128L): " + (Long.valueOf(128L) == Long.valueOf(128L)));

        section("floatValue-basic");
        System.out.println("Long.valueOf(42L).floatValue() = " + Long.valueOf(42L).floatValue());
        System.out.println("Long.MAX_VALUE 转 float = " + Long.valueOf(Long.MAX_VALUE).floatValue());
        float rounded = Long.valueOf((1L << 24) + 1).floatValue();
        System.out.println("(1L << 24) + 1 转 float = " + rounded);
        System.out.println("和 (float) (1L << 24) 相等: " + (rounded == (float) (1L << 24)));

        section("getLong-basic");
        System.setProperty("job24.long.hex", "0x20");
        System.setProperty("job24.long.dec", "123");
        System.setProperty("job24.long.bad", "abc");
        System.out.println("getLong(\"job24.long.hex\") = " + Long.getLong("job24.long.hex"));
        System.out.println("getLong(\"job24.long.dec\") = " + Long.getLong("job24.long.dec"));
        System.out.println("属性不存在: " + Long.getLong("job24.long.missing"));
        System.out.println("格式不对: " + Long.getLong("job24.long.bad"));
        System.out.println("名字为 null: " + Long.getLong(null));
        System.clearProperty("job24.long.hex");
        System.clearProperty("job24.long.dec");
        System.clearProperty("job24.long.bad");

        section("getLong-defaults");
        System.setProperty("job24.long.oct", "017");
        System.setProperty("job24.long.bad", "abc");
        System.out.println("八进制属性 decode 为: " + Long.getLong("job24.long.oct"));
        System.out.println("不存在时用 long 默认值: " + Long.getLong("job24.long.missing", 7L));
        System.out.println("格式不对时用 long 默认值: " + Long.getLong("job24.long.bad", 9L));
        System.out.println("不存在时用 Long 默认值: " + Long.getLong("job24.long.missing", Long.valueOf(99L)));
        System.out.println("空名字用 long 默认值: " + Long.getLong("", 5L));
        System.clearProperty("job24.long.oct");
        System.clearProperty("job24.long.bad");

        section("hashCode-basic");
        Long hOne = Long.valueOf(1L);
        Long hCancelled = Long.valueOf(0x00000001_00000001L);
        System.out.println("Long.valueOf(1L).hashCode() = " + hOne.hashCode());
        System.out.println("高低 32 位相同则异或为 0: " + hCancelled.hashCode());
        System.out.println("静态方法 Long.hashCode(1L) = " + Long.hashCode(1L));
        System.out.println("实例方法与静态方法一致: " + (hOne.hashCode() == Long.hashCode(hOne.longValue())));

        section("hashCode-large");
        long v = 0x123456789ABCDEF0L;
        System.out.println("v 的 longValue(): " + v);
        System.out.println("Long.hashCode(v) = " + Long.hashCode(v));
        System.out.println("低 32 位 ^ 高 32 位 = " + Integer.toHexString(0x9ABCDEF0 ^ 0x12345678));
        System.out.println("hashCode 就是低 32 位 ^ 高 32 位: " + (Long.hashCode(v) == (0x9ABCDEF0 ^ 0x12345678)));

        section("highestOneBit-basic");
        System.out.println("highestOneBit(100) = " + Long.highestOneBit(100L));
        System.out.println("highestOneBit(1) = " + Long.highestOneBit(1L));
        System.out.println("highestOneBit(0) = " + Long.highestOneBit(0L));
        System.out.println("highestOneBit(-1) = " + Long.highestOneBit(-1L));
        System.out.println("highestOneBit(-1) 的十六进制 = 0x" + Long.toHexString(Long.highestOneBit(-1L)));

        section("intValue-basic");
        System.out.println("123L -> int: " + Long.valueOf(123L).intValue());
        System.out.println("0x1_0000_0005L -> int: " + Long.valueOf(0x1_0000_0005L).intValue());
        System.out.println("0x8000_0000L -> int: " + Long.valueOf(0x8000_0000L).intValue());
        System.out.println("和直接强转一致: " + (Long.valueOf(0x1_0000_0005L).intValue() == (int) 0x1_0000_0005L));

        section("longValue-basic");
        Long boxed = Long.valueOf(42L);
        Long minBoxed = Long.valueOf(Long.MIN_VALUE);
        System.out.println("boxed.longValue() = " + boxed.longValue());
        System.out.println("boxed.longValue() + 1 = " + (boxed.longValue() + 1));
        System.out.println("minBoxed.longValue() == Long.MIN_VALUE: " + (minBoxed.longValue() == Long.MIN_VALUE));

        section("lowestOneBit-basic");
        System.out.println("lowestOneBit(100) = " + Long.lowestOneBit(100L));
        System.out.println("lowestOneBit(96) = " + Long.lowestOneBit(96L));
        System.out.println("lowestOneBit(0) = " + Long.lowestOneBit(0L));
        System.out.println("lowestOneBit(-1) = " + Long.lowestOneBit(-1L));
        System.out.println("lowestOneBit(8) 的二进制 = " + Long.toBinaryString(Long.lowestOneBit(8L)));
    }
}
