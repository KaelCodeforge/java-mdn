public class CharacterJob005Case {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("isUnicodeIdentifierStart-basic");
        System.out.println("isUnicodeIdentifierStart('a')  -> " + Character.isUnicodeIdentifierStart('a'));
        System.out.println("isUnicodeIdentifierStart('中') -> " + Character.isUnicodeIdentifierStart('中'));
        System.out.println("isUnicodeIdentifierStart('_')  -> " + Character.isUnicodeIdentifierStart('_'));
        System.out.println("isUnicodeIdentifierStart('1')  -> " + Character.isUnicodeIdentifierStart('1'));
        System.out.println("isUnicodeIdentifierStart('Ⅷ')  -> " + Character.isUnicodeIdentifierStart('\u2167')
                + "（LETTER_NUMBER 可以开头）");
        System.out.println("isUnicodeIdentifierStart(0x2167)  -> " + Character.isUnicodeIdentifierStart(0x2167));
        System.out.println("isUnicodeIdentifierStart(0x1F600) -> " + Character.isUnicodeIdentifierStart(0x1F600));

        section("isUpperCase-basic");
        System.out.println("isUpperCase('A') -> " + Character.isUpperCase('A'));
        System.out.println("isUpperCase('a') -> " + Character.isUpperCase('a'));
        System.out.println("isUpperCase('É') -> " + Character.isUpperCase('\u00C9'));
        System.out.println("isUpperCase('中') -> " + Character.isUpperCase('中'));
        System.out.println("isUpperCase('1') -> " + Character.isUpperCase('1'));
        System.out.println("isUpperCase(0x00C9) -> " + Character.isUpperCase(0x00C9));
        System.out.println("isUpperCase(0x03A9) -> " + Character.isUpperCase(0x03A9) + "（希腊字母 Ω）");
        System.out.println("isUpperCase(0x1F600) -> " + Character.isUpperCase(0x1F600));

        section("toLowerCase-basic");
        System.out.println("toLowerCase('A') -> " + Character.toLowerCase('A'));
        System.out.println("toLowerCase('a') -> " + Character.toLowerCase('a'));
        System.out.println("toLowerCase('中') -> " + Character.toLowerCase('中'));
        System.out.println("toLowerCase('1') -> " + Character.toLowerCase('1'));
        System.out.println("toLowerCase(0x00C9) -> " + (char) Character.toLowerCase(0x00C9)
                + "（U+" + Integer.toHexString(Character.toLowerCase(0x00C9)).toUpperCase() + "）");
        System.out.println("toLowerCase(0x0391) -> " + (char) Character.toLowerCase(0x0391) + "（希腊字母 Α 的小写）");
        System.out.println("toLowerCase(0x1F600) -> " + Character.toLowerCase(0x1F600) + "（无映射，原样返回）");
        System.out.println("isLowerCase(toLowerCase('İ')) -> "
                + Character.isLowerCase(Character.toLowerCase('\u0130')));

        section("toString-basic");
        Character boxed = Character.valueOf('A');
        System.out.println("Character.valueOf('A').toString() -> " + boxed.toString());
        System.out.println("Character.valueOf('中').toString() -> " + Character.valueOf('中').toString());
        System.out.println("Character.toString('x') -> " + Character.toString('x'));
        String s = Character.toString('Z');
        System.out.println("toString 结果长度 -> " + s.length() + "，字符 -> " + s.charAt(0));
        Character nbsp = Character.valueOf('\u00A0');
        System.out.println("toString('\\u00A0') 长度 -> " + Character.toString('\u00A0').length()
                + "（不换行空格也原样保留） " + (Character.toString('\u00A0').charAt(0) == nbsp.charValue()));

        section("toTitleCase-basic");
        System.out.println("toTitleCase('a') -> " + Character.toTitleCase('a'));
        System.out.println("toTitleCase('A') -> " + Character.toTitleCase('A'));
        System.out.println("toTitleCase('ǆ') -> " + Character.toTitleCase('\u01C6')
                + "（U+" + Integer.toHexString(Character.toTitleCase('\u01C6')).toUpperCase() + "）");
        System.out.println("toTitleCase('ǅ') -> " + Character.toTitleCase('\u01C5')
                + "（已是标题格，原样返回）");
        System.out.println("toTitleCase('1') -> " + Character.toTitleCase('1'));
        System.out.println("toTitleCase(0x01C6) -> U+" + Integer.toHexString(Character.toTitleCase(0x01C6)).toUpperCase());
        System.out.println("toTitleCase(0x01C5) -> U+" + Integer.toHexString(Character.toTitleCase(0x01C5)).toUpperCase());
        System.out.println("toTitleCase(0x1F600) -> " + Character.toTitleCase(0x1F600));

        section("toUpperCase-basic");
        System.out.println("toUpperCase('a') -> " + Character.toUpperCase('a'));
        System.out.println("toUpperCase('A') -> " + Character.toUpperCase('A'));
        System.out.println("toUpperCase('中') -> " + Character.toUpperCase('中'));
        System.out.println("toUpperCase('1') -> " + Character.toUpperCase('1'));
        System.out.println("toUpperCase('é') -> " + Character.toUpperCase('\u00E9')
                + "（U+" + Integer.toHexString(Character.toUpperCase('\u00E9')).toUpperCase() + "）");
        System.out.println("toUpperCase(0x03B1) -> " + (char) Character.toUpperCase(0x03B1) + "（希腊字母 α 的大写）");
        System.out.println("toUpperCase(0x1F600) -> " + Character.toUpperCase(0x1F600) + "（无映射，原样返回）");

        section("valueOf-basic");
        Character a1 = Character.valueOf('a');
        Character a2 = Character.valueOf('a');
        System.out.println("valueOf('a') -> " + a1);
        System.out.println("valueOf('a') 两次是同一对象 -> " + (a1 == a2) + "（ASCII 范围内有缓存）");
        Character zh1 = Character.valueOf('中');
        Character zh2 = Character.valueOf('中');
        System.out.println("valueOf('中').equals(valueOf('中')) -> " + zh1.equals(zh2));
        System.out.println("valueOf('中').charValue() -> " + zh1.charValue());
        Character nul = Character.valueOf('\u0000');
        System.out.println("valueOf('\\u0000') == valueOf('\\u0000') -> "
                + (nul == Character.valueOf('\u0000')));
    }
}
