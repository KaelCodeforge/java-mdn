// Long 的字符串输出：二进制 / 十六进制 / 八进制 / 十进制 / 无符号 / 指定进制
public class LongExtrasFormat {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("binary-string");
        System.out.println("toBinaryString(5) = " + Long.toBinaryString(5L));
        System.out.println("toBinaryString(0) = " + Long.toBinaryString(0L));
        System.out.println("-1 的二进制长度：" + Long.toBinaryString(-1L).length());
        System.out.println("Long.MIN_VALUE 的二进制：" + Long.toBinaryString(Long.MIN_VALUE));
        System.out.println("1L << 40 的二进制长度：" + Long.toBinaryString(1L << 40).length());
        System.out.println("按无符号解析回来还是 -1：" + (Long.parseUnsignedLong(Long.toBinaryString(-1L), 2) == -1L));

        section("hex-string");
        System.out.println("toHexString(255) = " + Long.toHexString(255L));
        System.out.println("toHexString(0) = " + Long.toHexString(0L));
        System.out.println("toHexString(-1) = " + Long.toHexString(-1L));
        System.out.println("toHexString(Long.MIN_VALUE) = " + Long.toHexString(Long.MIN_VALUE));
        System.out.println("转大写：" + Long.toHexString(255L).toUpperCase());
        System.out.println("按无符号解析回来还是 -1：" + (Long.parseUnsignedLong(Long.toHexString(-1L), 16) == -1L));

        section("octal-string");
        System.out.println("toOctalString(255) = " + Long.toOctalString(255L));
        System.out.println("toOctalString(8) = " + Long.toOctalString(8L));
        System.out.println("toOctalString(0) = " + Long.toOctalString(0L));
        System.out.println("toOctalString(-1) = " + Long.toOctalString(-1L));
        System.out.println("-1 的八进制长度：" + Long.toOctalString(-1L).length());
        System.out.println("按无符号解析回来还是 -1：" + (Long.parseUnsignedLong(Long.toOctalString(-1L), 8) == -1L));

        section("to-string");
        System.out.println("Long.valueOf(42L).toString() = " + Long.valueOf(42L).toString());
        System.out.println("toString(42L) = " + Long.toString(42L));
        System.out.println("toString(-42L) = " + Long.toString(-42L));
        System.out.println("toString(0L) = " + Long.toString(0L));
        System.out.println("toString(Long.MAX_VALUE) = " + Long.toString(Long.MAX_VALUE));
        System.out.println("toString(Long.MIN_VALUE) = " + Long.toString(Long.MIN_VALUE));

        section("to-string-radix");
        System.out.println("toString(255, 16) = " + Long.toString(255L, 16));
        System.out.println("toString(255, 16) 转大写 = " + Long.toString(255L, 16).toUpperCase());
        System.out.println("toString(-255, 16) = " + Long.toString(-255L, 16));
        System.out.println("toString(255, 2) = " + Long.toString(255L, 2));
        System.out.println("toString(255, 36) = " + Long.toString(255L, 36));
        System.out.println("toString(-1, 2) = " + Long.toString(-1L, 2));
        System.out.println("toString(0, 16) = " + Long.toString(0L, 16));
        System.out.println("进制 1 不合法，回落到十进制：" + Long.toString(42L, 1));
        System.out.println("进制 37 不合法，回落到十进制：" + Long.toString(42L, 37));

        section("unsigned-string");
        System.out.println("toUnsignedString(-1) = " + Long.toUnsignedString(-1L));
        System.out.println("toUnsignedString(Long.MIN_VALUE) = " + Long.toUnsignedString(Long.MIN_VALUE));
        System.out.println("toUnsignedString(42) = " + Long.toUnsignedString(42L));
        System.out.println("toUnsignedString(0) = " + Long.toUnsignedString(0L));

        section("unsigned-string-radix");
        System.out.println("toUnsignedString(-1, 16) = " + Long.toUnsignedString(-1L, 16));
        System.out.println("toUnsignedString(-1, 8) = " + Long.toUnsignedString(-1L, 8));
        System.out.println("toUnsignedString(-1, 2).length() = " + Long.toUnsignedString(-1L, 2).length());
        System.out.println("toUnsignedString(Long.MIN_VALUE, 16) = " + Long.toUnsignedString(Long.MIN_VALUE, 16));
        System.out.println("toUnsignedString(255, 16) = " + Long.toUnsignedString(255L, 16));
        System.out.println("进制 1 不合法，回落到十进制：" + Long.toUnsignedString(42L, 1));
    }
}
