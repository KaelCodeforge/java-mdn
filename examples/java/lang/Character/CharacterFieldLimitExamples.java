public class CharacterFieldLimitExamples {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("max-code-point-basic");
        System.out.println("MAX_CODE_POINT = " + Character.MAX_CODE_POINT);
        System.out.println(String.format("MAX_CODE_POINT 十六进制 = U+%06X", Character.MAX_CODE_POINT));
        System.out.println("isValidCodePoint(MAX_CODE_POINT) -> "
                + Character.isValidCodePoint(Character.MAX_CODE_POINT));
        System.out.println("isValidCodePoint(MAX_CODE_POINT + 1) -> "
                + Character.isValidCodePoint(Character.MAX_CODE_POINT + 1));
        System.out.println("toChars(MAX_CODE_POINT).length -> "
                + Character.toChars(Character.MAX_CODE_POINT).length);

        section("min-code-point-basic");
        System.out.println("MIN_CODE_POINT = " + Character.MIN_CODE_POINT);
        System.out.println("isValidCodePoint(MIN_CODE_POINT) -> "
                + Character.isValidCodePoint(Character.MIN_CODE_POINT));
        System.out.println("isBmpCodePoint(MIN_CODE_POINT) -> "
                + Character.isBmpCodePoint(Character.MIN_CODE_POINT));
        System.out.println("(char) MIN_CODE_POINT 的整数值 -> " + (int) (char) Character.MIN_CODE_POINT);
        System.out.println("isValidCodePoint(MIN_CODE_POINT - 1) -> "
                + Character.isValidCodePoint(Character.MIN_CODE_POINT - 1));

        section("max-high-surrogate-basic");
        System.out.println("MAX_HIGH_SURROGATE = " + (int) Character.MAX_HIGH_SURROGATE);
        System.out.println(String.format("MAX_HIGH_SURROGATE 十六进制 = U+%04X", (int) Character.MAX_HIGH_SURROGATE));
        System.out.println("isHighSurrogate(MAX_HIGH_SURROGATE) -> "
                + Character.isHighSurrogate(Character.MAX_HIGH_SURROGATE));
        System.out.println("isSurrogate(MAX_HIGH_SURROGATE) -> "
                + Character.isSurrogate(Character.MAX_HIGH_SURROGATE));
        System.out.println("下一个 char 还是高代理吗 -> "
                + Character.isHighSurrogate((char) (Character.MAX_HIGH_SURROGATE + 1)));

        section("max-low-surrogate-basic");
        System.out.println("MAX_LOW_SURROGATE = " + (int) Character.MAX_LOW_SURROGATE);
        System.out.println(String.format("MAX_LOW_SURROGATE 十六进制 = U+%04X", (int) Character.MAX_LOW_SURROGATE));
        System.out.println("isLowSurrogate(MAX_LOW_SURROGATE) -> "
                + Character.isLowSurrogate(Character.MAX_LOW_SURROGATE));
        System.out.println("isSurrogatePair(MAX_HIGH_SURROGATE, MAX_LOW_SURROGATE) -> "
                + Character.isSurrogatePair(Character.MAX_HIGH_SURROGATE, Character.MAX_LOW_SURROGATE));
        System.out.println("这对代理拼出的码点 = "
                + String.format("U+%06X", Character.toCodePoint(Character.MAX_HIGH_SURROGATE, Character.MAX_LOW_SURROGATE)));

        section("max-surrogate-basic");
        System.out.println("MAX_SURROGATE = " + (int) Character.MAX_SURROGATE);
        System.out.println(String.format("MAX_SURROGATE 十六进制 = U+%04X", (int) Character.MAX_SURROGATE));
        System.out.println("MAX_SURROGATE == MAX_LOW_SURROGATE -> "
                + (Character.MAX_SURROGATE == Character.MAX_LOW_SURROGATE));
        System.out.println("isSurrogate(MAX_SURROGATE) -> " + Character.isSurrogate(Character.MAX_SURROGATE));
        System.out.println("isSurrogate(MAX_SURROGATE + 1) -> "
                + Character.isSurrogate((char) (Character.MAX_SURROGATE + 1)));

        section("max-value-basic");
        System.out.println("MAX_VALUE = " + (int) Character.MAX_VALUE);
        System.out.println(String.format("MAX_VALUE 十六进制 = U+%04X", (int) Character.MAX_VALUE));
        System.out.println("isBmpCodePoint(MAX_VALUE) -> " + Character.isBmpCodePoint(Character.MAX_VALUE));
        System.out.println("isValidCodePoint(MAX_VALUE) -> " + Character.isValidCodePoint(Character.MAX_VALUE));
        System.out.println("MAX_VALUE + 1 转回 char 的整数值 -> " + (int) (char) (Character.MAX_VALUE + 1));

        section("max-radix-basic");
        System.out.println("MAX_RADIX = " + Character.MAX_RADIX);
        System.out.println("255 按 36 进制写出 -> " + Integer.toString(255, Character.MAX_RADIX));
        System.out.println("digit('Z', MAX_RADIX) -> " + Character.digit('Z', Character.MAX_RADIX));
        System.out.println("forDigit(35, MAX_RADIX) -> " + Character.forDigit(35, Character.MAX_RADIX));
        System.out.println("digit('1', MAX_RADIX + 1) -> "
                + Character.digit('1', Character.MAX_RADIX + 1));
        System.out.println("forDigit(10, MAX_RADIX + 1) 的整数值 -> "
                + (int) Character.forDigit(10, Character.MAX_RADIX + 1));
        try {
            Integer.valueOf("1", Character.MAX_RADIX + 1);
        } catch (NumberFormatException e) {
            System.out.println("基数 37 解析数字抛: " + e.getClass().getSimpleName());
        }
    }
}
