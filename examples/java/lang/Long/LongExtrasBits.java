// Long 的位操作：前后导零、位反转、字节反转、循环移位
public class LongExtrasBits {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("leading-zeros");
        System.out.println("numberOfLeadingZeros(1) = " + Long.numberOfLeadingZeros(1L));
        System.out.println("numberOfLeadingZeros(0) = " + Long.numberOfLeadingZeros(0L));
        System.out.println("numberOfLeadingZeros(-1) = " + Long.numberOfLeadingZeros(-1L));
        System.out.println("numberOfLeadingZeros(Long.MIN_VALUE) = " + Long.numberOfLeadingZeros(Long.MIN_VALUE));
        System.out.println("numberOfLeadingZeros(1L << 40) = " + Long.numberOfLeadingZeros(1L << 40));
        System.out.println("由此算 floor(log2(1024)) = " + (63 - Long.numberOfLeadingZeros(1024L)));

        section("trailing-zeros");
        System.out.println("numberOfTrailingZeros(8) = " + Long.numberOfTrailingZeros(8L));
        System.out.println("numberOfTrailingZeros(0) = " + Long.numberOfTrailingZeros(0L));
        System.out.println("numberOfTrailingZeros(-1) = " + Long.numberOfTrailingZeros(-1L));
        System.out.println("numberOfTrailingZeros(Long.MIN_VALUE) = " + Long.numberOfTrailingZeros(Long.MIN_VALUE));
        System.out.println("numberOfTrailingZeros(1L << 40) = " + Long.numberOfTrailingZeros(1L << 40));

        section("reverse-bits");
        System.out.println("reverse(0) = " + Long.reverse(0L));
        System.out.println("reverse(1) = " + Long.reverse(1L));
        System.out.println("reverse(1) 的十六进制：" + Long.toHexString(Long.reverse(1L)));
        System.out.println("reverse(0x0123456789ABCDEF) = " + Long.toHexString(Long.reverse(0x0123456789ABCDEFL)));
        System.out.println("反两遍还原：" + (Long.reverse(Long.reverse(0x0123456789ABCDEFL)) == 0x0123456789ABCDEFL));

        section("reverse-bytes");
        System.out.println("reverseBytes(0x0102030405060708) = " + Long.toHexString(Long.reverseBytes(0x0102030405060708L)));
        System.out.println("reverseBytes(1) = " + Long.toHexString(Long.reverseBytes(1L)));
        System.out.println("reverseBytes(Long.MIN_VALUE) = " + Long.toHexString(Long.reverseBytes(Long.MIN_VALUE)));
        System.out.println("字节反转两遍还原：" + (Long.reverseBytes(Long.reverseBytes(0x0102030405060708L)) == 0x0102030405060708L));

        section("rotate-left");
        System.out.println("0x8000000000000001 循环左移 1 位：" + Long.toHexString(Long.rotateLeft(0x8000000000000001L, 1)));
        System.out.println("同样普通左移会丢掉最高位：" + Long.toHexString(0x8000000000000001L << 1));
        System.out.println("旋转 64 位等于没动：" + Long.toHexString(Long.rotateLeft(0x8000000000000001L, 64)));
        System.out.println("rotateLeft(1, -1) == rotateRight(1, 1)：" + (Long.rotateLeft(1L, -1) == Long.rotateRight(1L, 1)));
        System.out.println("rotateLeft(1, -1) = " + Long.toHexString(Long.rotateLeft(1L, -1)));

        section("rotate-right");
        System.out.println("3 循环右移 1 位：" + Long.toHexString(Long.rotateRight(3L, 1)));
        System.out.println("3 普通右移 1 位：" + (3L >>> 1));
        System.out.println("rotateRight(1, -1) == rotateLeft(1, 1)：" + (Long.rotateRight(1L, -1) == Long.rotateLeft(1L, 1)));
        System.out.println("旋转 65 位等于旋 1 位：" + Long.toHexString(Long.rotateRight(1L, 65)));
    }
}
