public class CharacterBasics {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("wrap-and-unwrap");
        Character boxed = Character.valueOf('a');
        System.out.println("Character.valueOf('a') -> " + boxed);
        System.out.println("charValue()            -> " + boxed.charValue());
        Character auto = 'b';
        System.out.println("自动装箱 'b'            -> " + auto);
        System.out.println("Character.valueOf('a') == Character.valueOf('a') -> "
                + (Character.valueOf('a') == Character.valueOf('a')));

        section("char-vs-codepoint");
        System.out.println("Character.isLetter('\\uD840')    -> " + Character.isLetter('\uD840'));
        System.out.println("Character.isLetter(0x2F81A)     -> " + Character.isLetter(0x2F81A));
        System.out.println("Character.isBmpCodePoint(0x2F81A) -> " + Character.isBmpCodePoint(0x2F81A));
        char[] pair = Character.toChars(0x1F600);
        System.out.println("Character.toChars(0x1F600) 长度    -> " + pair.length);
        System.out.println("是高代理 + 低代理               -> "
                + Character.isHighSurrogate(pair[0]) + " / " + Character.isLowSurrogate(pair[1]));
        System.out.println("Character.isSurrogatePair(pair) -> " + Character.isSurrogatePair(pair[0], pair[1]));

        section("category-and-case");
        System.out.println("isDigit('7')      -> " + Character.isDigit('7'));
        System.out.println("isLetter('中')    -> " + Character.isLetter('中'));
        System.out.println("isWhitespace(' ') -> " + Character.isWhitespace(' '));
        System.out.println("toUpperCase('a')  -> " + Character.toUpperCase('a'));
        System.out.println("toLowerCase('A')  -> " + Character.toLowerCase('A'));
        System.out.println("getType('7')      -> " + Character.getType('7')
                + "（等于 DECIMAL_DIGIT_NUMBER）");
        System.out.println("getDirectionality('A') -> " + Character.getDirectionality('A')
                + "（等于 DIRECTIONALITY_LEFT_TO_RIGHT）");
    }
}
