import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ShortJob046 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-basics");
        Short boxed = 120;
        short primitive = boxed;
        System.out.println("boxed = " + boxed + ", primitive = " + primitive);
        System.out.println("boxed 的类名 = " + boxed.getClass().getName());
        System.out.println("缓存范围内同一个对象: " + (Short.valueOf((short) 120) == Short.valueOf((short) 120)));
        System.out.println("超出缓存范围不是同一个对象: " + (Short.valueOf((short) 300) == Short.valueOf((short) 300)));
        System.out.println("相等用 equals: " + Short.valueOf((short) 300).equals(Short.valueOf((short) 300)));

        section("BYTES-basic");
        System.out.println("Short.BYTES = " + Short.BYTES);
        System.out.println("Short.SIZE  = " + Short.SIZE);
        System.out.println("BYTES * 8 == SIZE: " + (Short.BYTES * 8 == Short.SIZE));

        section("MAX_VALUE-basic");
        System.out.println("Short.MAX_VALUE = " + Short.MAX_VALUE);
        short wrappedMax = (short) (Short.MAX_VALUE + 1);
        System.out.println("(short) (MAX_VALUE + 1) = " + wrappedMax);
        System.out.println("回绕后等于 MIN_VALUE: " + (wrappedMax == Short.MIN_VALUE));

        section("MIN_VALUE-basic");
        System.out.println("Short.MIN_VALUE = " + Short.MIN_VALUE);
        short wrappedMin = (short) (Short.MIN_VALUE - 1);
        System.out.println("(short) (MIN_VALUE - 1) = " + wrappedMin);
        System.out.println("回绕后等于 MAX_VALUE: " + (wrappedMin == Short.MAX_VALUE));
        System.out.println("Math.abs((int) MIN_VALUE) = " + Math.abs((int) Short.MIN_VALUE));
        System.out.println("(short) Math.abs(MIN_VALUE) = " + (short) Math.abs(Short.MIN_VALUE));

        section("SIZE-basic");
        System.out.println("Short.SIZE = " + Short.SIZE);
        System.out.println("Integer.SIZE / Short.SIZE = " + (Integer.SIZE / Short.SIZE));
        System.out.println("1 << Short.SIZE = " + (1 << Short.SIZE));

        section("TYPE-basic");
        System.out.println("Short.TYPE == short.class: " + (Short.TYPE == short.class));
        System.out.println("Short.TYPE.getName() = " + Short.TYPE.getName());
        System.out.println("Short.TYPE.isPrimitive() = " + Short.TYPE.isPrimitive());
        System.out.println("Short.class == Short.TYPE: " + (Short.class == Short.TYPE));
        System.out.println("Short.class.getName() = " + Short.class.getName());

        section("constructors-basic");
        Short fromPrimitive = new Short((short) 12);
        Short fromString = new Short("123");
        System.out.println("new Short((short) 12) = " + fromPrimitive);
        System.out.println("new Short(\"123\") = " + fromString);
        System.out.println("new Short(\"-32768\") = " + new Short("-32768"));
        try {
            new Short("32768");
        } catch (NumberFormatException e) {
            System.out.println("new Short(\"32768\") -> " + e.getClass().getSimpleName());
            System.out.println("消息: " + e.getMessage());
        }
        System.out.println("new 的对象与缓存对象不同: " + (new Short((short) 1) != Short.valueOf((short) 1)));

        section("byteValue-basic");
        System.out.println("300 的 byteValue = " + Short.valueOf((short) 300).byteValue());
        System.out.println("128 的 byteValue = " + Short.valueOf((short) 128).byteValue());
        System.out.println("-1 的 byteValue = " + Short.valueOf((short) -1).byteValue());
        System.out.println("0x1234 的低字节（十六进制） = 0x"
                + Integer.toHexString(Short.valueOf((short) 0x1234).byteValue() & 0xFF));

        section("shortValue-basic");
        Short s = Short.valueOf((short) -12345);
        System.out.println("shortValue() = " + s.shortValue());
        System.out.println("shortValue() == -12345: " + (s.shortValue() == -12345));
        System.out.println("shortValue() == s（自动拆箱）: " + (s.shortValue() == s));

        section("intValue-basic");
        System.out.println("min.intValue() = " + Short.valueOf(Short.MIN_VALUE).intValue());
        System.out.println("max.intValue() = " + Short.valueOf(Short.MAX_VALUE).intValue());
        System.out.println("intValue() 与自动拆箱一致: " + (Short.valueOf((short) -7).intValue() == -7));

        section("longValue-basic");
        Short l = Short.valueOf((short) -32768);
        System.out.println("longValue() = " + l.longValue());
        System.out.println("MAX_VALUE 的 longValue() = " + Short.valueOf(Short.MAX_VALUE).longValue());
        System.out.println("longValue() 的类型: " + ((Object) l.longValue()).getClass().getSimpleName());

        section("floatValue-basic");
        Short f1 = Short.valueOf((short) 12345);
        Short f2 = Short.valueOf((short) -32768);
        System.out.println("12345 的 floatValue() = " + f1.floatValue());
        System.out.println("-32768 的 floatValue() = " + f2.floatValue());
        System.out.println("精确往返: " + ((short) f1.floatValue() == 12345));

        section("doubleValue-basic");
        Short d = Short.valueOf((short) 12345);
        System.out.println("12345 的 doubleValue() = " + d.doubleValue());
        System.out.println("MIN_VALUE 的 doubleValue() = " + Short.valueOf(Short.MIN_VALUE).doubleValue());
        System.out.println("精确往返: " + ((short) d.doubleValue() == 12345));

        section("equals-basic");
        Short a = new Short((short) 5);
        Short b = new Short((short) 5);
        Short c = new Short((short) 6);
        System.out.println("a.equals(b) = " + a.equals(b));
        System.out.println("a.equals(c) = " + a.equals(c));
        System.out.println("a.equals(null) = " + a.equals(null));
        System.out.println("a.equals(Integer.valueOf(5)) = " + a.equals(Integer.valueOf(5)));
        System.out.println("a.equals(\"5\") = " + a.equals("5"));
        System.out.println("a == b: " + (a == b));

        section("hashCode-basic");
        Short h1 = Short.valueOf((short) 123);
        Short h2 = new Short((short) 123);
        System.out.println("h1.hashCode() = " + h1.hashCode());
        System.out.println("h2.hashCode() = " + h2.hashCode());
        System.out.println("Short.hashCode((short) 123) = " + Short.hashCode((short) 123));
        System.out.println("相等对象哈希相同: " + (h1.hashCode() == h2.hashCode()));
        System.out.println("与 intValue() 一致: " + (h1.hashCode() == h1.intValue()));
        System.out.println("负数的哈希值就是它本身: " + Short.valueOf((short) -7).hashCode());

        section("compare-basic");
        System.out.println("compare(1, 2) < 0: " + (Short.compare((short) 1, (short) 2) < 0));
        System.out.println("compare(2, 2) == 0: " + (Short.compare((short) 2, (short) 2) == 0));
        System.out.println("compare(3, 2) > 0: " + (Short.compare((short) 3, (short) 2) > 0));
        System.out.println("compare(-1, 1) < 0: " + (Short.compare((short) -1, (short) 1) < 0));
        System.out.println("MIN 与 MAX: " + (Short.compare(Short.MIN_VALUE, Short.MAX_VALUE) < 0));

        section("compareTo-basic");
        Short ca = Short.valueOf((short) 10);
        Short cb = Short.valueOf((short) 20);
        System.out.println("a.compareTo(b) < 0: " + (ca.compareTo(cb) < 0));
        System.out.println("a.compareTo(a) == 0: " + (ca.compareTo(ca) == 0));
        System.out.println("b.compareTo(a) > 0: " + (cb.compareTo(ca) > 0));
        List<Short> list = new ArrayList<>(Arrays.asList((short) 3, (short) -1, (short) 2));
        Collections.sort(list);
        System.out.println("排序后: " + list);
        Short[] array = {(short) 3, (short) -1, (short) 2};
        Arrays.sort(array);
        System.out.println("数组排序后: " + Arrays.toString(array));

        section("decode-basic");
        System.out.println("decode(\"123\") = " + Short.decode("123"));
        System.out.println("decode(\"0x1F\") = " + Short.decode("0x1F"));
        System.out.println("decode(\"#1F\") = " + Short.decode("#1F"));
        System.out.println("decode(\"010\")（八进制） = " + Short.decode("010"));
        System.out.println("decode(\"-0x10\") = " + Short.decode("-0x10"));
        System.out.println("decode(\"-32768\") = " + Short.decode("-32768"));
        try {
            Short.decode("32768");
        } catch (NumberFormatException e) {
            System.out.println("decode(\"32768\") -> " + e.getClass().getSimpleName());
            System.out.println("消息: " + e.getMessage());
        }
        try {
            Short.decode("1_0");
        } catch (NumberFormatException e) {
            System.out.println("decode(\"1_0\") -> " + e.getClass().getSimpleName());
        }
        try {
            Short.decode(" 12");
        } catch (NumberFormatException e) {
            System.out.println("decode(\" 12\") -> " + e.getClass().getSimpleName());
        }

        section("parseShort-basic");
        System.out.println("parseShort(\"123\") = " + Short.parseShort("123"));
        System.out.println("parseShort(\"-32768\") = " + Short.parseShort("-32768"));
        System.out.println("parseShort(\"+12\") = " + Short.parseShort("+12"));
        System.out.println("parseShort(\"7fff\", 16) = " + Short.parseShort("7fff", 16));
        System.out.println("parseShort(\"77777\", 8) = " + Short.parseShort("77777", 8));
        System.out.println("parseShort(\"1010\", 2) = " + Short.parseShort("1010", 2));
        try {
            Short.parseShort("32768");
        } catch (NumberFormatException e) {
            System.out.println("parseShort(\"32768\") -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            Short.parseShort("12a");
        } catch (NumberFormatException e) {
            System.out.println("parseShort(\"12a\") -> " + e.getClass().getSimpleName());
        }
        try {
            Short.parseShort("");
        } catch (NumberFormatException e) {
            System.out.println("parseShort(\"\") -> " + e.getClass().getSimpleName());
        }
        try {
            Short.parseShort("10", 1);
        } catch (NumberFormatException e) {
            System.out.println("parseShort(\"10\", 1) -> " + e.getClass().getSimpleName());
        }

        section("reverseBytes-basic");
        short v = (short) 0x1234;
        short r = Short.reverseBytes(v);
        System.out.println("reverseBytes(0x1234) = 0x" + Integer.toHexString(r & 0xFFFF));
        System.out.println("reverseBytes(0x00FF) = " + Short.reverseBytes((short) 0x00FF));
        System.out.println("再反转一次还原: " + (Short.reverseBytes(r) == v));

        section("toString-basic");
        Short ts = Short.valueOf((short) -123);
        System.out.println("ts.toString() = " + ts.toString());
        System.out.println("Short.toString((short) 32767) = " + Short.toString((short) 32767));
        System.out.println("Short.toString(Short.MIN_VALUE) = " + Short.toString(Short.MIN_VALUE));
        System.out.println("Short.toString((short) 0) = " + Short.toString((short) 0));
        System.out.println("字符串拼接自动调用 toString: " + ("值=" + ts));

        section("toUnsignedInt-basic");
        System.out.println("toUnsignedInt((short) -1) = " + Short.toUnsignedInt((short) -1));
        System.out.println("toUnsignedInt(Short.MIN_VALUE) = " + Short.toUnsignedInt(Short.MIN_VALUE));
        System.out.println("toUnsignedInt((short) 32767) = " + Short.toUnsignedInt((short) 32767));
        System.out.println("toUnsignedInt((short) 0) = " + Short.toUnsignedInt((short) 0));
        System.out.println("对比普通拓宽 (int) (short) -1 = " + (int) (short) -1);

        section("toUnsignedLong-basic");
        System.out.println("toUnsignedLong((short) -1) = " + Short.toUnsignedLong((short) -1));
        System.out.println("toUnsignedLong(Short.MIN_VALUE) = " + Short.toUnsignedLong(Short.MIN_VALUE));
        System.out.println("toUnsignedLong((short) 32767) = " + Short.toUnsignedLong((short) 32767));
        System.out.println("结果类型: " + ((Object) Short.toUnsignedLong((short) -1)).getClass().getSimpleName());
        System.out.println("等于 value & 0xFFFFL: " + (Short.toUnsignedLong((short) -1) == ((short) -1 & 0xFFFFL)));
    }
}
