// Integer 的基础：常量字段、构造器、装箱、相等与比较、十进制/进制字符串、数值收窄
public class IntegerBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("field-bytes");
        System.out.println("一个 int 占 " + Integer.BYTES + " 字节，正好是 SIZE / 8");

        section("field-max");
        System.out.println("MAX_VALUE = " + Integer.MAX_VALUE);
        System.out.println("再加 1 就回绕成：" + (Integer.MAX_VALUE + 1));

        section("field-min");
        System.out.println("MIN_VALUE = " + Integer.MIN_VALUE);
        System.out.println("取绝对值还是它自己（没有对应的正数）：" + (Math.abs(Integer.MIN_VALUE) == Integer.MIN_VALUE));

        section("field-size");
        System.out.println("SIZE = " + Integer.SIZE);
        System.out.println("MAX_VALUE 的二进制正好 31 位：" + Integer.toBinaryString(Integer.MAX_VALUE).length());

        section("field-type");
        System.out.println("TYPE 就是 int.class：" + (Integer.TYPE == int.class));
        System.out.println("它的名字：" + Integer.TYPE.getName());

        section("ctor");
        Integer a = new Integer(42);
        Integer b = new Integer("42");
        System.out.println("new Integer(42) -> " + a + "，new Integer(\"42\") -> " + b);
        System.out.println("两个对象用 == 比是 false：" + (a == b));
        System.out.println("但 equals 是 true：" + a.equals(b));

        section("valueof");
        Integer c1 = Integer.valueOf(127);
        Integer c2 = Integer.valueOf(127);
        System.out.println("127 两次装箱同一个对象：" + (c1 == c2));
        Integer d1 = Integer.valueOf(1000);
        Integer d2 = Integer.valueOf(1000);
        System.out.println("1000 两次装箱是两个对象：" + (d1 == d2));
        System.out.println("valueOf(\"ff\", 16) = " + Integer.valueOf("ff", 16));

        section("equals");
        Integer x = Integer.valueOf(42);
        System.out.println("同值 Integer：" + x.equals(Integer.valueOf(42)));
        System.out.println("同值 Long（类型不同）：" + x.equals(42L));
        System.out.println("和 null：" + x.equals(null));

        section("hashcode");
        Integer y = Integer.valueOf(42);
        System.out.println("hashCode() 直接就是值：" + y.hashCode());
        System.out.println("静态 hashCode(int) 一样：" + Integer.hashCode(42));

        section("compare");
        System.out.println("compare(1, 2) = " + Integer.compare(1, 2));
        System.out.println("compare(2, 2) = " + Integer.compare(2, 2));
        System.out.println("compare(3, 2) = " + Integer.compare(3, 2));
        System.out.println("MAX_VALUE 减 -1 会溢出，compare 不会：" + Integer.compare(Integer.MAX_VALUE, -1));

        section("compareto");
        System.out.println("5 比 9：" + Integer.valueOf(5).compareTo(Integer.valueOf(9)));
        System.out.println("9 比 5：" + Integer.valueOf(9).compareTo(Integer.valueOf(5)));
        System.out.println("7 比 7：" + Integer.valueOf(7).compareTo(Integer.valueOf(7)));

        section("tostring");
        Integer z = Integer.valueOf(42);
        System.out.println(z.toString());
        System.out.println("拼字符串时自动调用：" + ("值=" + z));

        section("tostring-int");
        System.out.println(Integer.toString(255));
        System.out.println(Integer.toString(-255));

        section("tostring-radix");
        System.out.println("255 的十六进制：" + Integer.toString(255, 16));
        System.out.println("-255 的十六进制带负号：" + Integer.toString(-255, 16));
        System.out.println("5 的二进制：" + Integer.toString(5, 2));
        System.out.println("进制越界不出异常，退回十进制：" + Integer.toString(5, 37));

        section("bytevalue");
        System.out.println("300 截成 byte：" + Integer.valueOf(300).byteValue());
        System.out.println("-1 截成 byte：" + Integer.valueOf(-1).byteValue());

        section("shortvalue");
        System.out.println("300 截成 short：" + Integer.valueOf(300).shortValue());
        System.out.println("65537 截成 short：" + Integer.valueOf(65537).shortValue());

        section("intvalue");
        Integer v = Integer.valueOf(-7);
        System.out.println("intValue() 原样返回：" + v.intValue());

        section("longvalue");
        System.out.println("-1 符号扩展成 long：" + Integer.valueOf(-1).longValue());

        section("floatvalue");
        System.out.println("16777217 转 float：" + Integer.valueOf(16777217).floatValue());

        section("doublevalue");
        System.out.println("16777217 转 double 仍然精确：" + Integer.valueOf(16777217).doubleValue());
    }
}
