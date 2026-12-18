// Long 的算术与符号：max / min / sum / signum / remainderUnsigned / shortValue
public class LongExtrasMath {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("max-basic");
        System.out.println("max(3, 9) = " + Long.max(3L, 9L));
        System.out.println("max(-5, -2) = " + Long.max(-5L, -2L));
        System.out.println("max(Long.MIN_VALUE, Long.MAX_VALUE) = " + Long.max(Long.MIN_VALUE, Long.MAX_VALUE));
        System.out.println("相等时：max(7, 7) = " + Long.max(7L, 7L));

        section("min-basic");
        System.out.println("min(3, 9) = " + Long.min(3L, 9L));
        System.out.println("min(-5, -2) = " + Long.min(-5L, -2L));
        System.out.println("min(Long.MIN_VALUE, Long.MAX_VALUE) = " + Long.min(Long.MIN_VALUE, Long.MAX_VALUE));
        System.out.println("相等时：min(7, 7) = " + Long.min(7L, 7L));

        section("sum-basic");
        System.out.println("sum(2, 3) = " + Long.sum(2L, 3L));
        System.out.println("sum(Long.MAX_VALUE, 1) = " + Long.sum(Long.MAX_VALUE, 1L));
        System.out.println("溢出回绕到 Long.MIN_VALUE 了吗：" + (Long.sum(Long.MAX_VALUE, 1L) == Long.MIN_VALUE));
        System.out.println("sum(Long.MIN_VALUE, -1) = " + Long.sum(Long.MIN_VALUE, -1L));

        section("signum-basic");
        System.out.println("signum(-5) = " + Long.signum(-5L));
        System.out.println("signum(0) = " + Long.signum(0L));
        System.out.println("signum(9) = " + Long.signum(9L));
        System.out.println("signum(Long.MIN_VALUE) = " + Long.signum(Long.MIN_VALUE));
        System.out.println("signum(Long.MAX_VALUE) = " + Long.signum(Long.MAX_VALUE));

        section("remainder-unsigned");
        System.out.println("remainderUnsigned(17, 5) = " + Long.remainderUnsigned(17L, 5L));
        System.out.println("有符号的 -1 % 10 = " + (-1L % 10L));
        System.out.println("-1 当成无符号数是 " + Long.toUnsignedString(-1L));
        System.out.println("remainderUnsigned(-1, 10) = " + Long.remainderUnsigned(-1L, 10L));
        try {
            Long.remainderUnsigned(1L, 0L);
        } catch (ArithmeticException e) {
            System.out.println("除数为 0 抛：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("short-value");
        System.out.println("Long.valueOf(70000).shortValue() = " + Long.valueOf(70000L).shortValue());
        System.out.println("Long.valueOf(32768).shortValue() = " + Long.valueOf(32768L).shortValue());
        System.out.println("Long.valueOf(-1).shortValue() = " + Long.valueOf(-1L).shortValue());
        System.out.println("Long.valueOf(0x123456789ABCDEFL).shortValue() = " + Long.valueOf(0x123456789ABCDEFL).shortValue());
    }
}
