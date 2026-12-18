public class CharacterJob003CodePoints {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("charCount-basic");
        System.out.println("charCount('A')            -> " + Character.charCount('A'));
        System.out.println("charCount(0xFFFF)         -> " + Character.charCount(0xFFFF));
        System.out.println("charCount(0x10000)        -> " + Character.charCount(0x10000));
        System.out.println("charCount(0x1F600)        -> " + Character.charCount(0x1F600));
        System.out.println("isValidCodePoint(0x1F600) -> " + Character.isValidCodePoint(0x1F600));

        section("charCount-no-validation");
        System.out.println("charCount(-1)             -> " + Character.charCount(-1));
        System.out.println("isValidCodePoint(-1)      -> " + Character.isValidCodePoint(-1));
        System.out.println("charCount(0x110000)       -> " + Character.charCount(0x110000));
        System.out.println("isValidCodePoint(0x110000) -> " + Character.isValidCodePoint(0x110000));

        section("charValue-basic");
        Character boxed = Character.valueOf('A');
        char prim = boxed.charValue();
        System.out.println("Character.valueOf('A').charValue() -> " + prim);
        System.out.println("charValue() == 'A'                 -> " + (prim == 'A'));
        Character zh = Character.valueOf('中');
        System.out.println("Character.valueOf('中').charValue() -> " + zh.charValue()
                + "（int " + (int) zh.charValue() + "）");
        Character hi = Character.valueOf('\uD83D');
        System.out.println("代理项也能原样取出                  -> " + (int) hi.charValue());

        section("codePointAt-basic");
        String text = "A\uD83D\uDE00B";
        System.out.println("text.length()             -> " + text.length());
        System.out.println("codePointAt(text, 0)      -> " + Character.codePointAt(text, 0) + "（'A'）");
        System.out.println("codePointAt(text, 1)      -> " + Character.codePointAt(text, 1)
                + "（U+" + Integer.toHexString(Character.codePointAt(text, 1)).toUpperCase() + "）");
        System.out.println("codePointAt(text, 2)      -> " + Character.codePointAt(text, 2)
                + "（U+" + Integer.toHexString(Character.codePointAt(text, 2)).toUpperCase() + "，低代理单独返回）");
        System.out.println("codePointAt(text, 3)      -> " + Character.codePointAt(text, 3) + "（'B'）");
        char[] array = text.toCharArray();
        System.out.println("codePointAt(array, 1)     -> " + Character.codePointAt(array, 1));
        System.out.println("codePointAt(array, 1, 2)  -> " + Character.codePointAt(array, 1, 2)
                + "（U+" + Integer.toHexString(Character.codePointAt(array, 1, 2)).toUpperCase()
                + "，limit 截断了代理对）");

        section("codePointAt-out-of-bounds");
        try {
            Character.codePointAt("AB", -1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("codePointAt(\"AB\", -1) -> " + ex.getClass().getName());
        }
        try {
            Character.codePointAt("AB", 2);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("codePointAt(\"AB\", 2)  -> " + ex.getClass().getName());
        }
        try {
            char[] arrayLimit = {'A', 'B'};
            Character.codePointAt(arrayLimit, 0, 3);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("limit 大于数组长度      -> " + ex.getClass().getName());
        }
        try {
            Character.codePointAt((CharSequence) null, 0);
        } catch (NullPointerException ex) {
            System.out.println("sequence 为 null        -> " + ex.getClass().getName());
        }

        section("codePointBefore-basic");
        String text2 = "A\uD83D\uDE00B";
        System.out.println("codePointBefore(text2, 1)    -> " + Character.codePointBefore(text2, 1) + "（'A'）");
        System.out.println("codePointBefore(text2, 2)    -> " + Character.codePointBefore(text2, 2)
                + "（低代理单独返回）");
        System.out.println("codePointBefore(text2, 3)    -> " + Character.codePointBefore(text2, 3)
                + "（U+" + Integer.toHexString(Character.codePointBefore(text2, 3)).toUpperCase() + "）");
        System.out.println("codePointBefore(text2, 4)    -> " + Character.codePointBefore(text2, 4) + "（'B'）");
        char[] array2 = text2.toCharArray();
        System.out.println("codePointBefore(array2, 3)   -> " + Character.codePointBefore(array2, 3));
        System.out.println("codePointBefore(array2, 3, 1) -> " + Character.codePointBefore(array2, 3, 1));
        System.out.println("codePointBefore(array2, 3, 2) -> " + Character.codePointBefore(array2, 3, 2)
                + "（start 截断了代理对）");

        section("codePointBefore-out-of-bounds");
        try {
            Character.codePointBefore("AB", 0);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("codePointBefore(\"AB\", 0) -> " + ex.getClass().getName());
        }
        try {
            Character.codePointBefore("AB", 3);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("index 大于 length         -> " + ex.getClass().getName());
        }
        try {
            char[] arrayBefore = {'A', 'B'};
            Character.codePointBefore(arrayBefore, 1, 1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("index 不大于 start        -> " + ex.getClass().getName());
        }

        section("codePointCount-basic");
        String text3 = "A\uD83D\uDE00B";
        System.out.println("text3.length()                -> " + text3.length());
        System.out.println("codePointCount(text3, 0, 4)   -> " + Character.codePointCount(text3, 0, 4));
        System.out.println("codePointCount(text3, 0, 2)   -> " + Character.codePointCount(text3, 0, 2)
                + "（范围截断，高代理单独算一个）");
        System.out.println("codePointCount(text3, 1, 3)   -> " + Character.codePointCount(text3, 1, 3)
                + "（完整代理对算一个）");
        System.out.println("codePointCount(text3, 1, 1)   -> " + Character.codePointCount(text3, 1, 1));
        char[] array3 = text3.toCharArray();
        System.out.println("codePointCount(array3, 0, 4)  -> " + Character.codePointCount(array3, 0, 4));
        System.out.println("codePointCount(array3, 1, 2)  -> " + Character.codePointCount(array3, 1, 2));

        section("codePointCount-out-of-bounds");
        try {
            Character.codePointCount("abc", 2, 1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("beginIndex 大于 endIndex -> " + ex.getClass().getName());
        }
        try {
            Character.codePointCount("abc", 0, 4);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("endIndex 大于 length     -> " + ex.getClass().getName());
        }
        try {
            char[] arrayCount = {'a', 'b', 'c'};
            Character.codePointCount(arrayCount, 2, 2);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("offset + count 超界      -> " + ex.getClass().getName());
        }

        section("highSurrogate-basic");
        char high = Character.highSurrogate(0x1F600);
        char low = Character.lowSurrogate(0x1F600);
        System.out.println("highSurrogate(0x1F600) -> " + (int) high
                + "（U+" + Integer.toHexString(high).toUpperCase() + "）");
        System.out.println("lowSurrogate(0x1F600)  -> " + (int) low
                + "（U+" + Integer.toHexString(low).toUpperCase() + "）");
        System.out.println("isHighSurrogate(high)  -> " + Character.isHighSurrogate(high));
        System.out.println("toCodePoint(high, low) -> " + Character.toCodePoint(high, low)
                + "（U+" + Integer.toHexString(Character.toCodePoint(high, low)).toUpperCase() + "）");
        System.out.println("highSurrogate(0x10000) -> U+"
                + Integer.toHexString(Character.highSurrogate(0x10000)).toUpperCase());
        System.out.println("highSurrogate(0x10FFFF) -> U+"
                + Integer.toHexString(Character.highSurrogate(0x10FFFF)).toUpperCase());
        System.out.println("与 toChars 的首个 char 一致 -> "
                + (Character.highSurrogate(0x1F600) == Character.toChars(0x1F600)[0]));

        section("isBmpCodePoint-basic");
        System.out.println("isBmpCodePoint('A')      -> " + Character.isBmpCodePoint('A'));
        System.out.println("isBmpCodePoint(0xFFFF)   -> " + Character.isBmpCodePoint(0xFFFF));
        System.out.println("isBmpCodePoint(0x10000)  -> " + Character.isBmpCodePoint(0x10000));
        System.out.println("isBmpCodePoint(0x1F600)  -> " + Character.isBmpCodePoint(0x1F600));
        System.out.println("isBmpCodePoint(0x10FFFF) -> " + Character.isBmpCodePoint(0x10FFFF));
        System.out.println("isBmpCodePoint(-1)       -> " + Character.isBmpCodePoint(-1));
        System.out.println("charCount(0x1F600)       -> " + Character.charCount(0x1F600)
                + "（BMP 之外需要两个 char）");
    }
}
