// Integer 的算术侧：无符号比较 / 除法 / 取余，以及 sum / max / min
public class IntegerArith {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("compare-unsigned");
        System.out.println("有符号比较 -1 < 1：" + Integer.compare(-1, 1));
        System.out.println("无符号比较把 -1 当 4294967295 > 1：" + Integer.compareUnsigned(-1, 1));

        section("unsigned-long");
        System.out.println("toUnsignedLong(-1) = " + Integer.toUnsignedLong(-1));
        System.out.println("toUnsignedLong(MIN_VALUE) = " + Integer.toUnsignedLong(Integer.MIN_VALUE));

        section("divide-unsigned");
        System.out.println("-1 / 2 = " + (-1 / 2));
        System.out.println("divideUnsigned(-1, 2) = " + Integer.divideUnsigned(-1, 2));

        section("remainder-unsigned");
        System.out.println("-1 % 10 = " + (-1 % 10));
        System.out.println("remainderUnsigned(-1, 10) = " + Integer.remainderUnsigned(-1, 10));

        section("sum");
        System.out.println("sum(MAX_VALUE, 1) 回绕成：" + Integer.sum(Integer.MAX_VALUE, 1));

        section("max");
        System.out.println("max(-5, 5) = " + Integer.max(-5, 5));

        section("min");
        System.out.println("min(-5, 5) = " + Integer.min(-5, 5));
    }
}
