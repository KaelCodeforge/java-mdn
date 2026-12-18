public class CharacterCategoryChecks004 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("isDefined-basic");
        System.out.println("isDefined('a')       -> " + Character.isDefined('a'));
        System.out.println("isDefined(0x4E2D)    -> " + Character.isDefined(0x4E2D));
        System.out.println("isDefined(0x0378)    -> " + Character.isDefined(0x0378));
        System.out.println("isDefined(0x1F600)   -> " + Character.isDefined(0x1F600));
        char high = Character.toChars(0x1F600)[0];
        System.out.println("char 重载传代理项高半    -> " + Character.isDefined(high));

        section("isDigit-basic");
        System.out.println("isDigit('7')         -> " + Character.isDigit('7'));
        System.out.println("isDigit('a')         -> " + Character.isDigit('a'));
        System.out.println("isDigit('\\u0661')    -> " + Character.isDigit(0x0661));
        System.out.println("isDigit(0xFF11)      -> " + Character.isDigit(0xFF11));
        System.out.println("isDigit('²')         -> " + Character.isDigit('\u00B2'));
        int mathDigit = 0x1D7CE;
        System.out.println("isDigit(0x1D7CE)     -> " + Character.isDigit(mathDigit));
        System.out.println("char 重载传高代理项     -> " + Character.isDigit(Character.toChars(mathDigit)[0]));

        section("isHighSurrogate-basic");
        char[] emoji = Character.toChars(0x1F600);
        System.out.println("emoji 高半 isHighSurrogate -> " + Character.isHighSurrogate(emoji[0]));
        System.out.println("emoji 低半 isHighSurrogate -> " + Character.isHighSurrogate(emoji[1]));
        System.out.println("isHighSurrogate('a') -> " + Character.isHighSurrogate('a'));
        System.out.println("isHighSurrogate(0xD800) -> " + Character.isHighSurrogate((char) 0xD800));
        System.out.println("isHighSurrogate(0xDBFF) -> " + Character.isHighSurrogate((char) 0xDBFF));
        System.out.println("isHighSurrogate(0xDC00) -> " + Character.isHighSurrogate((char) 0xDC00));

        section("isLowSurrogate-basic");
        System.out.println("emoji 低半 isLowSurrogate -> " + Character.isLowSurrogate(emoji[1]));
        System.out.println("emoji 高半 isLowSurrogate -> " + Character.isLowSurrogate(emoji[0]));
        System.out.println("isLowSurrogate('a')  -> " + Character.isLowSurrogate('a'));
        System.out.println("isLowSurrogate(0xDBFF) -> " + Character.isLowSurrogate((char) 0xDBFF));
        System.out.println("isLowSurrogate(0xDC00) -> " + Character.isLowSurrogate((char) 0xDC00));
        System.out.println("isLowSurrogate(0xDFFF) -> " + Character.isLowSurrogate((char) 0xDFFF));

        section("isSurrogate-basic");
        System.out.println("isSurrogate(0xD800)  -> " + Character.isSurrogate((char) 0xD800));
        System.out.println("isSurrogate(0xDBFF)  -> " + Character.isSurrogate((char) 0xDBFF));
        System.out.println("isSurrogate(0xDC00)  -> " + Character.isSurrogate((char) 0xDC00));
        System.out.println("isSurrogate(0xDFFF)  -> " + Character.isSurrogate((char) 0xDFFF));
        System.out.println("isSurrogate(0xE000)  -> " + Character.isSurrogate((char) 0xE000));
        System.out.println("isSurrogate('a')     -> " + Character.isSurrogate('a'));

        section("isSurrogatePair-basic");
        System.out.println("emoji 对            -> " + Character.isSurrogatePair(emoji[0], emoji[1]));
        System.out.println("顺序颠倒            -> " + Character.isSurrogatePair(emoji[1], emoji[0]));
        System.out.println("高代理 + 'a'        -> " + Character.isSurrogatePair((char) 0xD800, 'a'));
        System.out.println("'a' + 低代理        -> " + Character.isSurrogatePair('a', (char) 0xDC00));
        System.out.println("'a' + 'b'           -> " + Character.isSurrogatePair('a', 'b'));

        section("isSupplementaryCodePoint-basic");
        System.out.println("isSupplementaryCodePoint(0xFFFF)  -> " + Character.isSupplementaryCodePoint(0xFFFF));
        System.out.println("isSupplementaryCodePoint(0x10000) -> " + Character.isSupplementaryCodePoint(0x10000));
        System.out.println("isSupplementaryCodePoint(0x1F600) -> " + Character.isSupplementaryCodePoint(0x1F600));
        System.out.println("isSupplementaryCodePoint(0x10FFFF) -> " + Character.isSupplementaryCodePoint(0x10FFFF));
        System.out.println("isSupplementaryCodePoint(0x110000) -> " + Character.isSupplementaryCodePoint(0x110000));
        System.out.println("isSupplementaryCodePoint(-1)      -> " + Character.isSupplementaryCodePoint(-1));

        section("isISOControl-basic");
        System.out.println("isISOControl('\\t')   -> " + Character.isISOControl('\t'));
        System.out.println("isISOControl((char)0x1F) -> " + Character.isISOControl((char) 0x1F));
        System.out.println("isISOControl((char)0x7F) -> " + Character.isISOControl((char) 0x7F));
        System.out.println("isISOControl((char)0x9F) -> " + Character.isISOControl((char) 0x9F));
        System.out.println("isISOControl((char)0xA0) -> " + Character.isISOControl((char) 0xA0));
        System.out.println("isISOControl(' ')     -> " + Character.isISOControl(' '));
        System.out.println("isISOControl(0x9F)    -> " + Character.isISOControl(0x9F));
        System.out.println("isISOControl(0x100)   -> " + Character.isISOControl(0x100));

        section("isIdeographic-basic");
        System.out.println("isIdeographic('中')  -> " + Character.isIdeographic('中'));
        System.out.println("isIdeographic('A')   -> " + Character.isIdeographic('A'));
        System.out.println("isIdeographic('あ')  -> " + Character.isIdeographic('あ'));
        System.out.println("isIdeographic(0x3007) -> " + Character.isIdeographic(0x3007));
        System.out.println("isIdeographic(0x20000) -> " + Character.isIdeographic(0x20000));
        System.out.println("isIdeographic(0x1F600) -> " + Character.isIdeographic(0x1F600));

        section("isLowerCase-basic");
        System.out.println("isLowerCase('a')     -> " + Character.isLowerCase('a'));
        System.out.println("isLowerCase('A')     -> " + Character.isLowerCase('A'));
        System.out.println("isLowerCase('中')    -> " + Character.isLowerCase('中'));
        System.out.println("isLowerCase('1')     -> " + Character.isLowerCase('1'));
        System.out.println("isLowerCase(0x00DF)  -> " + Character.isLowerCase(0x00DF));
        System.out.println("isLowerCase(0x10428) -> " + Character.isLowerCase(0x10428));

        section("isTitleCase-basic");
        System.out.println("isTitleCase('A')     -> " + Character.isTitleCase('A'));
        System.out.println("isTitleCase('a')     -> " + Character.isTitleCase('a'));
        System.out.println("isTitleCase(0x01C5)  -> " + Character.isTitleCase(0x01C5));
        System.out.println("isTitleCase((char)0x01C5) -> " + Character.isTitleCase((char) 0x01C5));
        System.out.println("isTitleCase(0x01C4)  -> " + Character.isTitleCase(0x01C4));
        System.out.println("isTitleCase(0x01C6)  -> " + Character.isTitleCase(0x01C6));

        section("isMirrored-basic");
        System.out.println("isMirrored('(')      -> " + Character.isMirrored('('));
        System.out.println("isMirrored(')')      -> " + Character.isMirrored(')'));
        System.out.println("isMirrored('A')      -> " + Character.isMirrored('A'));
        System.out.println("isMirrored(0x2329)   -> " + Character.isMirrored(0x2329));
        System.out.println("isMirrored(0x2202)   -> " + Character.isMirrored(0x2202));
        System.out.println("isMirrored((char)0x2329) -> " + Character.isMirrored((char) 0x2329));

        section("isSpace-basic");
        System.out.println("isSpace(' ')         -> " + Character.isSpace(' '));
        System.out.println("isSpace('\\t')       -> " + Character.isSpace('\t'));
        System.out.println("isSpace('\\n')       -> " + Character.isSpace('\n'));
        System.out.println("isSpace('\\f')       -> " + Character.isSpace('\f'));
        System.out.println("isSpace('\\r')       -> " + Character.isSpace('\r'));
        System.out.println("isSpace((char)0x0B)  -> " + Character.isSpace((char) 0x0B));
        System.out.println("isSpace((char)0xA0)  -> " + Character.isSpace((char) 0xA0));
        System.out.println("isSpace('a')         -> " + Character.isSpace('a'));

        section("isSpaceChar-basic");
        System.out.println("isSpaceChar(' ')     -> " + Character.isSpaceChar(' '));
        System.out.println("isSpaceChar((char)0xA0) -> " + Character.isSpaceChar((char) 0xA0));
        System.out.println("isSpaceChar('\\t')   -> " + Character.isSpaceChar('\t'));
        System.out.println("isSpaceChar(0x2028)  -> " + Character.isSpaceChar(0x2028));
        System.out.println("isSpaceChar(0x2029)  -> " + Character.isSpaceChar(0x2029));
        System.out.println("isSpaceChar(0x3000)  -> " + Character.isSpaceChar(0x3000));
        System.out.println("isSpaceChar('a')     -> " + Character.isSpaceChar('a'));
    }
}
