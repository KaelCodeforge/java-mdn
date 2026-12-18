public class CharacterJob005CodeUnits {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("isValidCodePoint-basic");
        System.out.println("isValidCodePoint(0) -> " + Character.isValidCodePoint(0));
        System.out.println("isValidCodePoint(0xD800) -> " + Character.isValidCodePoint(0xD800) + "（代理区也算合法码点）");
        System.out.println("isValidCodePoint(0x10FFFF) -> " + Character.isValidCodePoint(0x10FFFF));
        System.out.println("isValidCodePoint(0x110000) -> " + Character.isValidCodePoint(0x110000));
        System.out.println("isValidCodePoint(-1) -> " + Character.isValidCodePoint(-1));
        System.out.println("范围 [" + Character.MIN_CODE_POINT + ", " + Character.MAX_CODE_POINT + "]");

        section("isWhitespace-basic");
        System.out.println("isWhitespace(' ') -> " + Character.isWhitespace(' '));
        System.out.println("isWhitespace('\\t') -> " + Character.isWhitespace('\t'));
        System.out.println("isWhitespace('\\n') -> " + Character.isWhitespace('\n'));
        System.out.println("isWhitespace('\\u000B') -> " + Character.isWhitespace('\u000B'));
        System.out.println("isWhitespace('\\u3000') -> " + Character.isWhitespace('\u3000') + "（全角空格）");
        System.out.println("isWhitespace('\\u00A0') -> " + Character.isWhitespace('\u00A0') + "（不换行空格不算）");
        System.out.println("isWhitespace('\\u2007') -> " + Character.isWhitespace('\u2007') + "（figure space 不算）");
        System.out.println("isWhitespace('a') -> " + Character.isWhitespace('a'));
        System.out.println("isWhitespace(0x3000) -> " + Character.isWhitespace(0x3000));
        System.out.println("isWhitespace(0x1F600) -> " + Character.isWhitespace(0x1F600));

        section("lowSurrogate-basic");
        char low = Character.lowSurrogate(0x1F600);
        char high = Character.highSurrogate(0x1F600);
        System.out.println("lowSurrogate(0x1F600) -> (int) " + (int) low + "，U+"
                + Integer.toHexString(low).toUpperCase());
        System.out.println("isLowSurrogate(low) -> " + Character.isLowSurrogate(low));
        System.out.println("highSurrogate(0x1F600) -> (int) " + (int) high + "，U+"
                + Integer.toHexString(high).toUpperCase());
        System.out.println("toCodePoint(high, low) == 0x1F600 -> "
                + (Character.toCodePoint(high, low) == 0x1F600));
        char lowMin = Character.lowSurrogate(0x10000);
        System.out.println("lowSurrogate(0x10000) -> U+" + Integer.toHexString(lowMin).toUpperCase());

        section("offsetByCodePoints-basic");
        String text = "A\uD83D\uDE00B";
        System.out.println("text 长度（char 数） -> " + text.length());
        System.out.println("offsetByCodePoints(text, 0, 1) -> " + Character.offsetByCodePoints(text, 0, 1));
        System.out.println("offsetByCodePoints(text, 0, 2) -> " + Character.offsetByCodePoints(text, 0, 2));
        System.out.println("offsetByCodePoints(text, 3, 1) -> " + Character.offsetByCodePoints(text, 3, 1));
        System.out.println("offsetByCodePoints(text, 4, -1) -> " + Character.offsetByCodePoints(text, 4, -1));
        System.out.println("offsetByCodePoints(text, 3, -1) -> " + Character.offsetByCodePoints(text, 3, -1));
        char[] array = {'X', 'A', '\uD83D', '\uDE00', 'B', 'Y'};
        System.out.println("array: start=1,count=4,index=1,+1 -> "
                + Character.offsetByCodePoints(array, 1, 4, 1, 1));
        System.out.println("array: start=1,count=4,index=1,+2 -> "
                + Character.offsetByCodePoints(array, 1, 4, 1, 2));
        System.out.println("array: start=1,count=4,index=4,-1 -> "
                + Character.offsetByCodePoints(array, 1, 4, 4, -1));

        section("offsetByCodePoints-out-of-bounds");
        String text2 = "A\uD83D\uDE00B";
        try {
            Character.offsetByCodePoints(text2, -1, 1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("index = -1 -> " + ex.getClass().getName());
        }
        try {
            Character.offsetByCodePoints(text2, 0, 5);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("offset 超出末尾 -> " + ex.getClass().getName());
        }
        try {
            char[] array2 = {'A', 'B'};
            Character.offsetByCodePoints(array2, 0, 1, 0, 2);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("数组偏移超出子数组 -> " + ex.getClass().getName());
        }

        section("reverseBytes-basic");
        char a = 'A';
        System.out.println("reverseBytes('A') -> (int) " + (int) Character.reverseBytes(a)
                + "，U+" + Integer.toHexString(Character.reverseBytes(a)).toUpperCase());
        char b = Character.reverseBytes('\u1234');
        System.out.println("reverseBytes('\\u1234') -> U+" + Integer.toHexString(b).toUpperCase());
        System.out.println("reverseBytes(reverseBytes('\\u1234')) == '\\u1234' -> "
                + (Character.reverseBytes(b) == '\u1234'));
        System.out.println("reverseBytes('\\u00FF') -> U+"
                + Integer.toHexString(Character.reverseBytes('\u00FF')).toUpperCase());

        section("toChars-basic");
        char[] pair = Character.toChars(0x1F600);
        System.out.println("toChars(0x1F600) 长度 -> " + pair.length);
        System.out.println("高代理 -> U+" + Integer.toHexString(pair[0]).toUpperCase()
                + "，低代理 -> U+" + Integer.toHexString(pair[1]).toUpperCase());
        char[] single = Character.toChars('A');
        System.out.println("toChars('A') 长度 -> " + single.length + "，值 -> " + single[0]);
        char[] destination = new char[4];
        int n1 = Character.toChars(0x1F600, destination, 0);
        int n2 = Character.toChars('B', destination, 2);
        System.out.println("写入代理对返回 -> " + n1 + "，写入 BMP 返回 -> " + n2);
        System.out.println("目标数组前 3 个 -> " + (int) destination[0] + ", "
                + (int) destination[1] + ", " + destination[2]);

        section("toChars-invalid");
        try {
            Character.toChars(-1);
        } catch (IllegalArgumentException ex) {
            System.out.println("toChars(-1) -> " + ex.getClass().getName());
        }
        try {
            Character.toChars(0x110000, new char[2], 0);
        } catch (IllegalArgumentException ex) {
            System.out.println("toChars(0x110000, dst, 0) -> " + ex.getClass().getName());
        }
        try {
            Character.toChars(0x1F600, null, 0);
        } catch (NullPointerException ex) {
            System.out.println("dst 为 null -> " + ex.getClass().getName());
        }
        try {
            Character.toChars(0x1F600, new char[1], 0);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("dst 放不下代理对 -> " + ex.getClass().getName());
        }
        try {
            Character.toChars('A', new char[2], 2);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("destinationIndex 越界 -> " + ex.getClass().getName());
        }

        section("toCodePoint-basic");
        char high2 = '\uD83D';
        char low2 = '\uDE00';
        int cp = Character.toCodePoint(high2, low2);
        System.out.println("toCodePoint(0xD83D, 0xDE00) -> " + cp
                + "，U+" + Integer.toHexString(cp).toUpperCase());
        System.out.println("isSurrogatePair(high2, low2) -> " + Character.isSurrogatePair(high2, low2));
        int bogus = Character.toCodePoint('A', 'B');
        System.out.println("不校验代理对：toCodePoint('A', 'B') -> " + bogus
                + "，等于 0x1F600? " + (bogus == 0x1F600));
    }
}
