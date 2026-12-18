import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ByteJob049 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        Byte boxed = 100;
        byte primitive = boxed;
        System.out.println("boxed = " + boxed + ", primitive = " + primitive);
        System.out.println("boxed 的类名 = " + boxed.getClass().getName());
        System.out.println("范围 = " + Byte.MIN_VALUE + " ~ " + Byte.MAX_VALUE);
        System.out.println("valueOf 复用缓存对象: " + (Byte.valueOf((byte) 100) == Byte.valueOf((byte) 100)));
        System.out.println("new Byte 每次新建对象: " + (new Byte((byte) 100) != Byte.valueOf((byte) 100)));

        section("BYTES-basic");
        System.out.println("Byte.BYTES = " + Byte.BYTES);
        System.out.println("Byte.SIZE = " + Byte.SIZE);
        System.out.println("BYTES * 8 == SIZE: " + (Byte.BYTES * 8 == Byte.SIZE));
        System.out.println("Integer.BYTES / Byte.BYTES = " + (Integer.BYTES / Byte.BYTES));

        section("constructors-basic");
        Byte fromPrimitive = new Byte((byte) 12);
        Byte fromString = new Byte("123");
        System.out.println("new Byte((byte) 12) = " + fromPrimitive);
        System.out.println("new Byte(\"123\") = " + fromString);
        System.out.println("new Byte(\"-128\") = " + new Byte("-128"));
        try {
            new Byte("128");
        } catch (NumberFormatException e) {
            System.out.println("new Byte(\"128\") -> " + e.getClass().getSimpleName());
            System.out.println("消息: " + e.getMessage());
        }
        System.out.println("new 的对象与缓存对象不同: " + (new Byte((byte) 1) != Byte.valueOf((byte) 1)));

        section("MAX_VALUE-basic");
        System.out.println("Byte.MAX_VALUE = " + Byte.MAX_VALUE);
        byte wrappedMax = (byte) (Byte.MAX_VALUE + 1);
        System.out.println("(byte) (MAX_VALUE + 1) = " + wrappedMax);
        System.out.println("回绕后等于 MIN_VALUE: " + (wrappedMax == Byte.MIN_VALUE));

        section("MIN_VALUE-basic");
        System.out.println("Byte.MIN_VALUE = " + Byte.MIN_VALUE);
        byte wrappedMin = (byte) (Byte.MIN_VALUE - 1);
        System.out.println("(byte) (MIN_VALUE - 1) = " + wrappedMin);
        System.out.println("回绕后等于 MAX_VALUE: " + (wrappedMin == Byte.MAX_VALUE));
        System.out.println("Math.abs((int) MIN_VALUE) = " + Math.abs((int) Byte.MIN_VALUE));
        System.out.println("(byte) Math.abs(MIN_VALUE) = " + (byte) Math.abs(Byte.MIN_VALUE));

        section("SIZE-basic");
        System.out.println("Byte.SIZE = " + Byte.SIZE);
        System.out.println("Byte.BYTES = " + Byte.BYTES);
        System.out.println("Integer.SIZE / Byte.SIZE = " + (Integer.SIZE / Byte.SIZE));
        System.out.println("1 << Byte.SIZE = " + (1 << Byte.SIZE));

        section("TYPE-basic");
        System.out.println("Byte.TYPE == byte.class: " + (Byte.TYPE == byte.class));
        System.out.println("Byte.TYPE.getName() = " + Byte.TYPE.getName());
        System.out.println("Byte.TYPE.isPrimitive() = " + Byte.TYPE.isPrimitive());
        System.out.println("Byte.class == Byte.TYPE: " + (Byte.class == Byte.TYPE));
        System.out.println("Byte.class.getName() = " + Byte.class.getName());

        section("byteValue-basic");
        System.out.println("100 的 byteValue = " + Byte.valueOf((byte) 100).byteValue());
        System.out.println("-128 的 byteValue = " + Byte.valueOf((byte) -128).byteValue());
        System.out.println("byteValue() == 自动拆箱: " + (Byte.valueOf((byte) -7).byteValue() == -7));

        section("compare-basic");
        System.out.println("compare(1, 2) < 0: " + (Byte.compare((byte) 1, (byte) 2) < 0));
        System.out.println("compare(2, 2) == 0: " + (Byte.compare((byte) 2, (byte) 2) == 0));
        System.out.println("compare(3, 2) > 0: " + (Byte.compare((byte) 3, (byte) 2) > 0));
        System.out.println("compare(-1, 1) < 0: " + (Byte.compare((byte) -1, (byte) 1) < 0));
        System.out.println("MIN 与 MAX: " + (Byte.compare(Byte.MIN_VALUE, Byte.MAX_VALUE) < 0));

        section("compareTo-basic");
        Byte ca = Byte.valueOf((byte) 10);
        Byte cb = Byte.valueOf((byte) 20);
        System.out.println("a.compareTo(b) < 0: " + (ca.compareTo(cb) < 0));
        System.out.println("a.compareTo(a) == 0: " + (ca.compareTo(ca) == 0));
        System.out.println("b.compareTo(a) > 0: " + (cb.compareTo(ca) > 0));
        List<Byte> list = new ArrayList<>(Arrays.asList((byte) 3, (byte) -1, (byte) 2));
        Collections.sort(list);
        System.out.println("排序后: " + list);
        Byte[] array = {(byte) 3, (byte) -1, (byte) 2};
        Arrays.sort(array);
        System.out.println("数组排序后: " + Arrays.toString(array));

        section("decode-basic");
        System.out.println("decode(\"123\") = " + Byte.decode("123"));
        System.out.println("decode(\"0x1F\") = " + Byte.decode("0x1F"));
        System.out.println("decode(\"#1F\") = " + Byte.decode("#1F"));
        System.out.println("decode(\"010\")（八进制） = " + Byte.decode("010"));
        System.out.println("decode(\"-0x10\") = " + Byte.decode("-0x10"));
        System.out.println("decode(\"-128\") = " + Byte.decode("-128"));
        try {
            Byte.decode("128");
        } catch (NumberFormatException e) {
            System.out.println("decode(\"128\") -> " + e.getClass().getSimpleName());
            System.out.println("消息: " + e.getMessage());
        }
        try {
            Byte.decode("1_0");
        } catch (NumberFormatException e) {
            System.out.println("decode(\"1_0\") -> " + e.getClass().getSimpleName());
        }
        try {
            Byte.decode(" 12");
        } catch (NumberFormatException e) {
            System.out.println("decode(\" 12\") -> " + e.getClass().getSimpleName());
        }

        section("doubleValue-basic");
        Byte d = Byte.valueOf((byte) 100);
        System.out.println("100 的 doubleValue() = " + d.doubleValue());
        System.out.println("MIN_VALUE 的 doubleValue() = " + Byte.valueOf(Byte.MIN_VALUE).doubleValue());
        System.out.println("精确往返: " + ((byte) d.doubleValue() == 100));

        section("equals-basic");
        Byte a = new Byte((byte) 5);
        Byte b = new Byte((byte) 5);
        Byte c = new Byte((byte) 6);
        System.out.println("a.equals(b) = " + a.equals(b));
        System.out.println("a.equals(c) = " + a.equals(c));
        System.out.println("a.equals(null) = " + a.equals(null));
        System.out.println("a.equals(Short.valueOf((short) 5)) = " + a.equals(Short.valueOf((short) 5)));
        System.out.println("a.equals(\"5\") = " + a.equals("5"));
        System.out.println("a == b: " + (a == b));

        section("floatValue-basic");
        Byte f = Byte.valueOf((byte) -123);
        System.out.println("-123 的 floatValue() = " + f.floatValue());
        System.out.println("MAX_VALUE 的 floatValue() = " + Byte.valueOf(Byte.MAX_VALUE).floatValue());
        System.out.println("精确往返: " + ((byte) f.floatValue() == -123));

        section("hashCode-basic");
        Byte h1 = Byte.valueOf((byte) 123);
        Byte h2 = new Byte((byte) 123);
        System.out.println("h1.hashCode() = " + h1.hashCode());
        System.out.println("h2.hashCode() = " + h2.hashCode());
        System.out.println("Byte.hashCode((byte) 123) = " + Byte.hashCode((byte) 123));
        System.out.println("相等对象哈希相同: " + (h1.hashCode() == h2.hashCode()));
        System.out.println("与 intValue() 一致: " + (h1.hashCode() == h1.intValue()));
        System.out.println("负数的哈希值就是它本身: " + Byte.valueOf((byte) -7).hashCode());

        section("intValue-basic");
        System.out.println("min.intValue() = " + Byte.valueOf(Byte.MIN_VALUE).intValue());
        System.out.println("max.intValue() = " + Byte.valueOf(Byte.MAX_VALUE).intValue());
        System.out.println("intValue() 与自动拆箱一致: " + (Byte.valueOf((byte) -7).intValue() == -7));

        section("longValue-basic");
        Byte l = Byte.valueOf(Byte.MIN_VALUE);
        System.out.println("longValue() = " + l.longValue());
        System.out.println("MAX_VALUE 的 longValue() = " + Byte.valueOf(Byte.MAX_VALUE).longValue());
        System.out.println("longValue() 的类型: " + ((Object) l.longValue()).getClass().getSimpleName());

        section("parseByte-basic");
        System.out.println("parseByte(\"123\") = " + Byte.parseByte("123"));
        System.out.println("parseByte(\"-128\") = " + Byte.parseByte("-128"));
        System.out.println("parseByte(\"+12\") = " + Byte.parseByte("+12"));
        System.out.println("parseByte(\"7f\", 16) = " + Byte.parseByte("7f", 16));
        System.out.println("parseByte(\"177\", 8) = " + Byte.parseByte("177", 8));
        System.out.println("parseByte(\"1010\", 2) = " + Byte.parseByte("1010", 2));
        try {
            Byte.parseByte("128");
        } catch (NumberFormatException e) {
            System.out.println("parseByte(\"128\") -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            Byte.parseByte("12a");
        } catch (NumberFormatException e) {
            System.out.println("parseByte(\"12a\") -> " + e.getClass().getSimpleName());
        }
        try {
            Byte.parseByte("");
        } catch (NumberFormatException e) {
            System.out.println("parseByte(\"\") -> " + e.getClass().getSimpleName());
        }
        try {
            Byte.parseByte("10", 1);
        } catch (NumberFormatException e) {
            System.out.println("parseByte(\"10\", 1) -> " + e.getClass().getSimpleName());
        }

        section("shortValue-basic");
        Byte s = Byte.valueOf((byte) -123);
        System.out.println("shortValue() = " + s.shortValue());
        System.out.println("shortValue() == -123: " + (s.shortValue() == -123));
        System.out.println("MIN_VALUE 的 shortValue() = " + Byte.valueOf(Byte.MIN_VALUE).shortValue());

        section("toString-basic");
        Byte ts = Byte.valueOf((byte) -123);
        System.out.println("ts.toString() = " + ts.toString());
        System.out.println("Byte.toString((byte) 127) = " + Byte.toString((byte) 127));
        System.out.println("Byte.toString(Byte.MIN_VALUE) = " + Byte.toString(Byte.MIN_VALUE));
        System.out.println("Byte.toString((byte) 0) = " + Byte.toString((byte) 0));
        System.out.println("字符串拼接自动调用 toString: " + ("值=" + ts));

        section("toUnsignedInt-basic");
        System.out.println("toUnsignedInt((byte) -1) = " + Byte.toUnsignedInt((byte) -1));
        System.out.println("toUnsignedInt(Byte.MIN_VALUE) = " + Byte.toUnsignedInt(Byte.MIN_VALUE));
        System.out.println("toUnsignedInt((byte) 127) = " + Byte.toUnsignedInt((byte) 127));
        System.out.println("toUnsignedInt((byte) 0) = " + Byte.toUnsignedInt((byte) 0));
        System.out.println("对比普通拓宽 (int) (byte) -1 = " + (int) (byte) -1);

        section("toUnsignedLong-basic");
        System.out.println("toUnsignedLong((byte) -1) = " + Byte.toUnsignedLong((byte) -1));
        System.out.println("toUnsignedLong(Byte.MIN_VALUE) = " + Byte.toUnsignedLong(Byte.MIN_VALUE));
        System.out.println("toUnsignedLong((byte) 127) = " + Byte.toUnsignedLong((byte) 127));
        System.out.println("结果类型: " + ((Object) Byte.toUnsignedLong((byte) -1)).getClass().getSimpleName());
        System.out.println("等于 value & 0xFFL: " + (Byte.toUnsignedLong((byte) -1) == ((byte) -1 & 0xFFL)));

        section("valueOf-basic");
        System.out.println("valueOf(\"123\") = " + Byte.valueOf("123"));
        System.out.println("valueOf(\"-128\") = " + Byte.valueOf("-128"));
        System.out.println("valueOf(\"7f\", 16) = " + Byte.valueOf("7f", 16));
        System.out.println("valueOf(\"1111111\", 2) = " + Byte.valueOf("1111111", 2));
        System.out.println("valueOf((byte) 100) == valueOf((byte) 100): "
                + (Byte.valueOf((byte) 100) == Byte.valueOf((byte) 100)));
        System.out.println("valueOf 与 new 不同: " + (Byte.valueOf((byte) 100) != new Byte((byte) 100)));
        try {
            Byte.valueOf("128");
        } catch (NumberFormatException e) {
            System.out.println("valueOf(\"128\") -> " + e.getClass().getSimpleName());
        }
    }
}
