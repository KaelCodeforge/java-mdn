public class CharacterFieldConstants {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("min-high-surrogate-basic");
        System.out.println("MIN_HIGH_SURROGATE = " + (int) Character.MIN_HIGH_SURROGATE
                + " (U+" + Integer.toHexString(Character.MIN_HIGH_SURROGATE).toUpperCase() + ")");
        System.out.println("isHighSurrogate(MIN_HIGH_SURROGATE) -> "
                + Character.isHighSurrogate(Character.MIN_HIGH_SURROGATE));
        System.out.println("MIN_HIGH_SURROGATE == '\\uD800' -> "
                + (Character.MIN_HIGH_SURROGATE == '\uD800'));
        System.out.println("前一个值 U+D7FF 是代理码元吗 -> "
                + Character.isSurrogate((char) (Character.MIN_HIGH_SURROGATE - 1)));

        section("min-low-surrogate-basic");
        System.out.println("MIN_LOW_SURROGATE = " + (int) Character.MIN_LOW_SURROGATE
                + " (U+" + Integer.toHexString(Character.MIN_LOW_SURROGATE).toUpperCase() + ")");
        System.out.println("isLowSurrogate(MIN_LOW_SURROGATE) -> "
                + Character.isLowSurrogate(Character.MIN_LOW_SURROGATE));
        System.out.println("MIN_LOW_SURROGATE == '\\uDC00' -> "
                + (Character.MIN_LOW_SURROGATE == '\uDC00'));
        System.out.println("前一个值 U+DBFF 是低代理吗 -> "
                + Character.isLowSurrogate((char) (Character.MIN_LOW_SURROGATE - 1)));
        System.out.println("前一个值 U+DBFF 是高代理吗 -> "
                + Character.isHighSurrogate((char) (Character.MIN_LOW_SURROGATE - 1)));

        section("min-radix-basic");
        System.out.println("MIN_RADIX = " + Character.MIN_RADIX);
        System.out.println("Integer.toString(10, MIN_RADIX) -> "
                + Integer.toString(10, Character.MIN_RADIX));
        System.out.println("Character.digit('1', MIN_RADIX) -> "
                + Character.digit('1', Character.MIN_RADIX));
        System.out.println("Character.digit('2', MIN_RADIX) -> "
                + Character.digit('2', Character.MIN_RADIX));
        System.out.println("Character.forDigit(1, MIN_RADIX) -> "
                + Character.forDigit(1, Character.MIN_RADIX));
        System.out.println("Character.forDigit(2, MIN_RADIX) 的 int 值 -> "
                + (int) Character.forDigit(2, Character.MIN_RADIX));

        section("min-supplementary-code-point-basic");
        System.out.println("MIN_SUPPLEMENTARY_CODE_POINT = " + Character.MIN_SUPPLEMENTARY_CODE_POINT
                + " (U+" + Integer.toHexString(Character.MIN_SUPPLEMENTARY_CODE_POINT).toUpperCase() + ")");
        System.out.println("isSupplementaryCodePoint(0x10000) -> "
                + Character.isSupplementaryCodePoint(Character.MIN_SUPPLEMENTARY_CODE_POINT));
        System.out.println("isSupplementaryCodePoint(0xFFFF) -> "
                + Character.isSupplementaryCodePoint(Character.MIN_SUPPLEMENTARY_CODE_POINT - 1));
        System.out.println("isBmpCodePoint(0x10000) -> "
                + Character.isBmpCodePoint(Character.MIN_SUPPLEMENTARY_CODE_POINT));
        System.out.println("toChars(0x10000).length -> "
                + Character.toChars(Character.MIN_SUPPLEMENTARY_CODE_POINT).length);
        System.out.println("charCount(0x10000) -> "
                + Character.charCount(Character.MIN_SUPPLEMENTARY_CODE_POINT));

        section("min-surrogate-basic");
        System.out.println("MIN_SURROGATE = " + (int) Character.MIN_SURROGATE
                + " (U+" + Integer.toHexString(Character.MIN_SURROGATE).toUpperCase() + ")");
        System.out.println("MIN_SURROGATE == MIN_HIGH_SURROGATE -> "
                + (Character.MIN_SURROGATE == Character.MIN_HIGH_SURROGATE));
        System.out.println("isSurrogate(MIN_SURROGATE) -> "
                + Character.isSurrogate(Character.MIN_SURROGATE));
        System.out.println("MIN_SURROGATE == '\\uD800' -> "
                + (Character.MIN_SURROGATE == '\uD800'));
        System.out.println("前一个值 U+D7FF 是代理码元吗 -> "
                + Character.isSurrogate((char) (Character.MIN_SURROGATE - 1)));

        section("min-value-basic");
        System.out.println("MIN_VALUE = " + (int) Character.MIN_VALUE);
        System.out.println("MIN_VALUE == '\\u0000' -> " + (Character.MIN_VALUE == '\u0000'));
        System.out.println("MIN_VALUE == 0 -> " + (Character.MIN_VALUE == 0));
        System.out.println("isISOControl(MIN_VALUE) -> "
                + Character.isISOControl(Character.MIN_VALUE));

        section("modifier-letter-basic");
        char lm = '\u02B0';
        System.out.println("MODIFIER_LETTER = " + Character.MODIFIER_LETTER);
        System.out.println(String.format("U+%04X 的 getType = ", (int) lm) + Character.getType(lm));
        System.out.println("getType(U+02B0) == MODIFIER_LETTER -> "
                + (Character.getType(lm) == Character.MODIFIER_LETTER));
        System.out.println("'a' 的 getType = " + Character.getType('a')
                + "，是 Lm 吗 -> " + (Character.getType('a') == Character.MODIFIER_LETTER));

        section("modifier-symbol-basic");
        char sk = '^';
        System.out.println("MODIFIER_SYMBOL = " + Character.MODIFIER_SYMBOL);
        System.out.println(String.format("U+%04X 的 getType = ", (int) sk) + Character.getType(sk));
        System.out.println("getType('^') == MODIFIER_SYMBOL -> "
                + (Character.getType(sk) == Character.MODIFIER_SYMBOL));
        System.out.println("'a' 的 getType = " + Character.getType('a')
                + "，是 Sk 吗 -> " + (Character.getType('a') == Character.MODIFIER_SYMBOL));

        section("non-spacing-mark-basic");
        char mn = '\u0300';
        System.out.println("NON_SPACING_MARK = " + Character.NON_SPACING_MARK);
        System.out.println(String.format("U+%04X 的 getType = ", (int) mn) + Character.getType(mn));
        System.out.println("getType(U+0300) == NON_SPACING_MARK -> "
                + (Character.getType(mn) == Character.NON_SPACING_MARK));
        System.out.println("'a' 的 getType = " + Character.getType('a')
                + "，是 Mn 吗 -> " + (Character.getType('a') == Character.NON_SPACING_MARK));

        section("other-letter-basic");
        char lo = '中';
        System.out.println("OTHER_LETTER = " + Character.OTHER_LETTER);
        System.out.println(String.format("U+%04X 的 getType = ", (int) lo) + Character.getType(lo));
        System.out.println("getType('中') == OTHER_LETTER -> "
                + (Character.getType(lo) == Character.OTHER_LETTER));
        System.out.println("'A' 的 getType = " + Character.getType('A')
                + "，是 Lo 吗 -> " + (Character.getType('A') == Character.OTHER_LETTER));

        section("other-number-basic");
        char no = '\u00B2';
        System.out.println("OTHER_NUMBER = " + Character.OTHER_NUMBER);
        System.out.println(String.format("U+%04X 的 getType = ", (int) no) + Character.getType(no));
        System.out.println("getType(U+00B2) == OTHER_NUMBER -> "
                + (Character.getType(no) == Character.OTHER_NUMBER));
        System.out.println("'2' 的 getType = " + Character.getType('2')
                + "，是 No 吗 -> " + (Character.getType('2') == Character.OTHER_NUMBER));

        section("other-punctuation-basic");
        char po = '!';
        System.out.println("OTHER_PUNCTUATION = " + Character.OTHER_PUNCTUATION);
        System.out.println(String.format("U+%04X 的 getType = ", (int) po) + Character.getType(po));
        System.out.println("getType('!') == OTHER_PUNCTUATION -> "
                + (Character.getType(po) == Character.OTHER_PUNCTUATION));
        System.out.println("'(' 的 getType = " + Character.getType('(')
                + "，是 Po 吗 -> " + (Character.getType('(') == Character.OTHER_PUNCTUATION));

        section("other-symbol-basic");
        char so = '\u00A9';
        System.out.println("OTHER_SYMBOL = " + Character.OTHER_SYMBOL);
        System.out.println(String.format("U+%04X 的 getType = ", (int) so) + Character.getType(so));
        System.out.println("getType(U+00A9) == OTHER_SYMBOL -> "
                + (Character.getType(so) == Character.OTHER_SYMBOL));
        System.out.println("'+' 的 getType = " + Character.getType('+')
                + "，是 So 吗 -> " + (Character.getType('+') == Character.OTHER_SYMBOL));

        section("paragraph-separator-basic");
        char zp = '\u2029';
        System.out.println("PARAGRAPH_SEPARATOR = " + Character.PARAGRAPH_SEPARATOR);
        System.out.println(String.format("U+%04X 的 getType = ", (int) zp) + Character.getType(zp));
        System.out.println("getType(U+2029) == PARAGRAPH_SEPARATOR -> "
                + (Character.getType(zp) == Character.PARAGRAPH_SEPARATOR));
        System.out.println("'\\n' 的 getType = " + Character.getType('\n')
                + "，是 Zp 吗 -> " + (Character.getType('\n') == Character.PARAGRAPH_SEPARATOR));

        section("private-use-basic");
        char co = '\uE000';
        System.out.println("PRIVATE_USE = " + Character.PRIVATE_USE);
        System.out.println(String.format("U+%04X 的 getType = ", (int) co) + Character.getType(co));
        System.out.println("getType(U+E000) == PRIVATE_USE -> "
                + (Character.getType(co) == Character.PRIVATE_USE));
        System.out.println("'A' 的 getType = " + Character.getType('A')
                + "，是 Co 吗 -> " + (Character.getType('A') == Character.PRIVATE_USE));

        section("size-basic");
        System.out.println("Character.SIZE = " + Character.SIZE);
        System.out.println("SIZE == Short.SIZE -> " + (Character.SIZE == Short.SIZE));
        System.out.println("(1 << SIZE) - 1 == 0xFFFF -> "
                + (((1 << Character.SIZE) - 1) == 0xFFFF));
        System.out.println("SIZE / Byte.SIZE -> " + (Character.SIZE / Byte.SIZE));

        section("space-separator-basic");
        char zs = ' ';
        System.out.println("SPACE_SEPARATOR = " + Character.SPACE_SEPARATOR);
        System.out.println(String.format("U+%04X 的 getType = ", (int) zs) + Character.getType(zs));
        System.out.println("getType(' ') == SPACE_SEPARATOR -> "
                + (Character.getType(zs) == Character.SPACE_SEPARATOR));
        System.out.println("'\\t' 的 getType = " + Character.getType('\t')
                + "，是 Zs 吗 -> " + (Character.getType('\t') == Character.SPACE_SEPARATOR));

        section("start-punctuation-basic");
        char ps = '(';
        System.out.println("START_PUNCTUATION = " + Character.START_PUNCTUATION);
        System.out.println(String.format("U+%04X 的 getType = ", (int) ps) + Character.getType(ps));
        System.out.println("getType('(') == START_PUNCTUATION -> "
                + (Character.getType(ps) == Character.START_PUNCTUATION));
        System.out.println("')' 的 getType = " + Character.getType(')')
                + "，是 Ps 吗 -> " + (Character.getType(')') == Character.START_PUNCTUATION));

        section("surrogate-basic");
        char cs = '\uD800';
        System.out.println("SURROGATE = " + Character.SURROGATE);
        System.out.println(String.format("U+%04X 的 getType = ", (int) cs) + Character.getType(cs));
        System.out.println("getType('\\uD800') == SURROGATE -> "
                + (Character.getType(cs) == Character.SURROGATE));
        System.out.println("'A' 的 getType = " + Character.getType('A')
                + "，是 Cs 吗 -> " + (Character.getType('A') == Character.SURROGATE));

        section("titlecase-letter-basic");
        char lt = '\u01C5';
        System.out.println("TITLECASE_LETTER = " + Character.TITLECASE_LETTER);
        System.out.println(String.format("U+%04X 的 getType = ", (int) lt) + Character.getType(lt));
        System.out.println("getType(U+01C5) == TITLECASE_LETTER -> "
                + (Character.getType(lt) == Character.TITLECASE_LETTER));
        System.out.println("'A' 的 getType = " + Character.getType('A')
                + "，是 Lt 吗 -> " + (Character.getType('A') == Character.TITLECASE_LETTER));

        section("type-basic");
        System.out.println("Character.TYPE == char.class -> " + (Character.TYPE == char.class));
        System.out.println("Character.TYPE.getName() -> " + Character.TYPE.getName());
        System.out.println("Character.TYPE.isPrimitive() -> " + Character.TYPE.isPrimitive());
        System.out.println("Character.TYPE == Character.class -> " + (Character.TYPE == Character.class));
        System.out.println("Character.valueOf('a').getClass() == Character.class -> "
                + (Character.valueOf('a').getClass() == Character.class));
    }
}
