// Integer 的位侧：进制字符串、位计数、循环移位、位反转、符号
public class IntegerBits {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("hex-string");
        System.out.println("255 的十六进制：" + Integer.toHexString(255));
        System.out.println("-1 的十六进制是 8 位全 f：" + Integer.toHexString(-1));

        section("octal-string");
        System.out.println("255 的八进制：" + Integer.toOctalString(255));
        System.out.println("-1 的八进制：" + Integer.toOctalString(-1));

        section("binary-string");
        System.out.println("5 的二进制：" + Integer.toBinaryString(5));
        System.out.println("-1 的二进制正好 32 位：" + Integer.toBinaryString(-1).length());

        section("unsigned-string");
        System.out.println("把 -1 当无符号数转十进制：" + Integer.toUnsignedString(-1));
        System.out.println("和 toUnsignedLong 的结果一致：" + (Long.parseLong(Integer.toUnsignedString(-1)) == Integer.toUnsignedLong(-1)));

        section("unsigned-string-radix");
        System.out.println("-1 的无符号十六进制：" + Integer.toUnsignedString(-1, 16));
        System.out.println("-1 的无符号二进制长度：" + Integer.toUnsignedString(-1, 2).length());

        section("bit-count");
        System.out.println("bitCount(0xFF) = " + Integer.bitCount(0xFF));
        System.out.println("bitCount(-1) = " + Integer.bitCount(-1));

        section("highest-one-bit");
        System.out.println("highestOneBit(100) = " + Integer.highestOneBit(100));
        System.out.println("highestOneBit(0) = " + Integer.highestOneBit(0));

        section("lowest-one-bit");
        System.out.println("lowestOneBit(100) = " + Integer.lowestOneBit(100));
        System.out.println("lowestOneBit(0) = " + Integer.lowestOneBit(0));

        section("leading-zeros");
        System.out.println("numberOfLeadingZeros(1) = " + Integer.numberOfLeadingZeros(1));
        System.out.println("numberOfLeadingZeros(0) = " + Integer.numberOfLeadingZeros(0));

        section("trailing-zeros");
        System.out.println("numberOfTrailingZeros(8) = " + Integer.numberOfTrailingZeros(8));
        System.out.println("numberOfTrailingZeros(0) = " + Integer.numberOfTrailingZeros(0));

        section("rotate-left");
        int top = 0x80000001;
        System.out.println("0x80000001 循环左移 1 位：" + Integer.toHexString(Integer.rotateLeft(top, 1)));
        System.out.println("同样的数普通左移会丢掉最高位：" + Integer.toHexString(top << 1));
        System.out.println("旋 33 位等于旋 1 位：" + Integer.toHexString(Integer.rotateLeft(top, 33)));

        section("rotate-right");
        System.out.println("3 循环右移 1 位：" + Integer.toHexString(Integer.rotateRight(3, 1)));
        System.out.println("3 普通右移 1 位：" + Integer.toHexString(3 >>> 1));

        section("reverse");
        System.out.println("reverse(0x12345678) = " + Integer.toHexString(Integer.reverse(0x12345678)));

        section("reverse-bytes");
        System.out.println("reverseBytes(0x12345678) = " + Integer.toHexString(Integer.reverseBytes(0x12345678)));

        section("signum");
        System.out.println("signum(-5) = " + Integer.signum(-5));
        System.out.println("signum(0) = " + Integer.signum(0));
        System.out.println("signum(9) = " + Integer.signum(9));
    }
}
