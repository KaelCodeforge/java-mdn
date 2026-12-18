// Long 的解析与装箱：parseLong / parseUnsignedLong / valueOf
public class LongExtrasParse {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static void showError(Runnable action) {
        try {
            action.run();
            System.out.println("没有抛异常");
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        section("parse-long");
        System.out.println("parseLong(\"0\") = " + Long.parseLong("0"));
        System.out.println("parseLong(\"473\") = " + Long.parseLong("473"));
        System.out.println("parseLong(\"+42\") = " + Long.parseLong("+42"));
        System.out.println("parseLong(\"-0\") = " + Long.parseLong("-0"));
        System.out.println("parseLong(\"9223372036854775807\") = " + Long.parseLong("9223372036854775807"));
        System.out.println("parseLong(\"-9223372036854775808\") = " + Long.parseLong("-9223372036854775808"));

        section("parse-long-radix");
        System.out.println("parseLong(\"-FF\", 16) = " + Long.parseLong("-FF", 16));
        System.out.println("parseLong(\"1100110\", 2) = " + Long.parseLong("1100110", 2));
        System.out.println("parseLong(\"Hazelnut\", 36) = " + Long.parseLong("Hazelnut", 36));
        System.out.println("parseLong(\"zz\", 36) = " + Long.parseLong("zz", 36));
        System.out.println("parseLong(\"777\", 8) = " + Long.parseLong("777", 8));

        section("parse-long-errors");
        showError(() -> Long.parseLong("99", 8));
        showError(() -> Long.parseLong("Hazelnut", 10));
        showError(() -> Long.parseLong("9223372036854775808"));
        showError(() -> Long.parseLong(" 42"));
        showError(() -> Long.parseLong("42L"));
        showError(() -> Long.parseLong("42", 1));
        showError(() -> Long.parseLong("42", 37));
        showError(() -> Long.parseLong(""));
        showError(() -> Long.parseLong((String) null));

        section("parse-unsigned");
        System.out.println("parseUnsignedLong(\"0\") = " + Long.parseUnsignedLong("0"));
        System.out.println("parseUnsignedLong(\"+42\") = " + Long.parseUnsignedLong("+42"));
        System.out.println("parseUnsignedLong(\"9223372036854775807\") = " + Long.parseUnsignedLong("9223372036854775807"));
        long half = Long.parseUnsignedLong("9223372036854775808");
        System.out.println("parseUnsignedLong(\"9223372036854775808\") = " + half);
        System.out.println("它等于 Long.MIN_VALUE：" + (half == Long.MIN_VALUE));
        long maxUnsigned = Long.parseUnsignedLong("18446744073709551615");
        System.out.println("parseUnsignedLong(\"18446744073709551615\") = " + maxUnsigned);
        System.out.println("还原成无符号字符串：" + Long.toUnsignedString(maxUnsigned));

        section("parse-unsigned-radix");
        System.out.println("parseUnsignedLong(\"ffffffffffffffff\", 16) = " + Long.parseUnsignedLong("ffffffffffffffff", 16));
        System.out.println("parseUnsignedLong(\"1777777777777777777777\", 8) = " + Long.parseUnsignedLong("1777777777777777777777", 8));
        System.out.println("按二进制解析 Long.MIN_VALUE 的位模式 = " + Long.parseUnsignedLong(Long.toBinaryString(Long.MIN_VALUE), 2));

        section("parse-unsigned-errors");
        showError(() -> Long.parseUnsignedLong("-1"));
        showError(() -> Long.parseUnsignedLong("18446744073709551616"));
        showError(() -> Long.parseUnsignedLong(""));
        showError(() -> Long.parseUnsignedLong("zz", 35));
        showError(() -> Long.parseUnsignedLong("1", 37));
        showError(() -> Long.parseUnsignedLong((String) null));

        section("value-of-string");
        Long parsed = Long.valueOf("42");
        System.out.println("valueOf(\"42\") = " + parsed);
        System.out.println("与 valueOf(42L) 相等：" + parsed.equals(Long.valueOf(42L)));
        showError(() -> Long.valueOf("9223372036854775808"));

        section("value-of-string-radix");
        System.out.println("valueOf(\"ff\", 16) = " + Long.valueOf("ff", 16));
        System.out.println("valueOf(\"-FF\", 16) = " + Long.valueOf("-FF", 16));
        System.out.println("valueOf(\"zz\", 36) = " + Long.valueOf("zz", 36));
        showError(() -> Long.valueOf("zz", 10));

        section("value-of-long");
        System.out.println("valueOf(99L) 的类型：" + Long.valueOf(99L).getClass().getSimpleName());
        System.out.println("小数值命中缓存（实现行为）：" + (Long.valueOf(42L) == Long.valueOf(42L)));
        System.out.println("超出缓存的 1000 是不同对象：" + (Long.valueOf(1000L) == Long.valueOf(1000L)));
        System.out.println("数值比较用 equals：" + Long.valueOf(1000L).equals(Long.valueOf(1000L)));
        System.out.println("valueOf(Long.MAX_VALUE) = " + Long.valueOf(Long.MAX_VALUE));
    }
}
