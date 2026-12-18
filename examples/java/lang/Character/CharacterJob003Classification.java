public class CharacterJob003Classification {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("UNASSIGNED-category");
        System.out.println("Character.UNASSIGNED -> " + Character.UNASSIGNED);
        System.out.println("getType(0x0378) == UNASSIGNED -> "
                + (Character.getType(0x0378) == Character.UNASSIGNED));
        System.out.println("getType('A') == UNASSIGNED    -> "
                + (Character.getType('A') == Character.UNASSIGNED));

        section("UPPERCASE_LETTER-category");
        System.out.println("Character.UPPERCASE_LETTER -> " + Character.UPPERCASE_LETTER);
        System.out.println("getType('A') == UPPERCASE_LETTER -> "
                + (Character.getType('A') == Character.UPPERCASE_LETTER));
        System.out.println("getType('a') == UPPERCASE_LETTER -> "
                + (Character.getType('a') == Character.UPPERCASE_LETTER));
        System.out.println("getType('中') == UPPERCASE_LETTER -> "
                + (Character.getType('中') == Character.UPPERCASE_LETTER));
        System.out.println("getType(0x1D400) == UPPERCASE_LETTER -> "
                + (Character.getType(0x1D400) == Character.UPPERCASE_LETTER));

        section("compare-basic");
        System.out.println("compare('a', 'c') -> " + Character.compare('a', 'c'));
        System.out.println("compare('c', 'a') -> " + Character.compare('c', 'a'));
        System.out.println("compare('a', 'a') -> " + Character.compare('a', 'a'));
        System.out.println("compare('A', 'a') -> " + Character.compare('A', 'a'));
        System.out.println("compare('\\uFFFF', '\\u0000') -> "
                + Character.compare('\uFFFF', '\u0000'));
        System.out.println("与 compareTo 结果一致 -> "
                + (Character.compare('A', 'z') == Character.valueOf('A').compareTo('z')));

        section("compareTo-basic");
        Character a = Character.valueOf('a');
        Character c = Character.valueOf('c');
        System.out.println("'a'.compareTo('c') -> " + a.compareTo(c));
        System.out.println("'c'.compareTo('a') -> " + c.compareTo(a));
        System.out.println("'a'.compareTo('a') -> " + a.compareTo(Character.valueOf('a')));
        System.out.println("'Z'.compareTo('a') -> "
                + Character.valueOf('Z').compareTo(Character.valueOf('a')));
        System.out.println("与 Character.compare 结果一致 -> "
                + (Character.valueOf('A').compareTo(Character.valueOf('z'))
                        == Character.compare('A', 'z')));

        section("compareTo-null");
        try {
            Character.valueOf('a').compareTo(null);
        } catch (NullPointerException ex) {
            System.out.println("compareTo(null) -> " + ex.getClass().getName());
        }

        section("digit-basic");
        System.out.println("digit('7', 10) -> " + Character.digit('7', 10));
        System.out.println("digit('7', 8)  -> " + Character.digit('7', 8));
        System.out.println("digit('8', 8)  -> " + Character.digit('8', 8));
        System.out.println("digit('a', 16) -> " + Character.digit('a', 16));
        System.out.println("digit('F', 16) -> " + Character.digit('F', 16));
        System.out.println("digit('Z', 36) -> " + Character.digit('Z', 36));
        System.out.println("digit('A', 10) -> " + Character.digit('A', 10));
        System.out.println("digit('\\u0669', 10) -> " + Character.digit('\u0669', 10));
        System.out.println("digit('\\uFF21', 16) -> " + Character.digit('\uFF21', 16));

        section("digit-radix-and-codepoint");
        System.out.println("digit('1', 1)  -> " + Character.digit('1', 1));
        System.out.println("digit('1', 37) -> " + Character.digit('1', 37));
        System.out.println("digit(0x1D7CE, 10) -> " + Character.digit(0x1D7CE, 10));
        System.out.println("digit((char) 0xD835, 10) -> " + Character.digit((char) 0xD835, 10));

        section("forDigit-basic");
        System.out.println("forDigit(7, 10)  -> " + Character.forDigit(7, 10));
        System.out.println("forDigit(10, 16) -> " + Character.forDigit(10, 16));
        System.out.println("forDigit(15, 16) -> " + Character.forDigit(15, 16));
        System.out.println("forDigit(35, 36) -> " + Character.forDigit(35, 36));
        System.out.println("digit(forDigit(10, 16), 16) -> "
                + Character.digit(Character.forDigit(10, 16), 16));

        section("forDigit-invalid");
        System.out.println("forDigit(16, 16) -> (int) " + (int) Character.forDigit(16, 16));
        System.out.println("forDigit(-1, 10) -> (int) " + (int) Character.forDigit(-1, 10));
        System.out.println("forDigit(5, 1)   -> (int) " + (int) Character.forDigit(5, 1));
        System.out.println("forDigit(0, 37)  -> (int) " + (int) Character.forDigit(0, 37));

        section("getDirectionality-basic");
        System.out.println("getDirectionality('A') == LEFT_TO_RIGHT -> "
                + (Character.getDirectionality('A') == Character.DIRECTIONALITY_LEFT_TO_RIGHT));
        System.out.println("getDirectionality('\\u05D0') == RIGHT_TO_LEFT -> "
                + (Character.getDirectionality('\u05D0') == Character.DIRECTIONALITY_RIGHT_TO_LEFT));
        System.out.println("getDirectionality('1') == EUROPEAN_NUMBER -> "
                + (Character.getDirectionality('1') == Character.DIRECTIONALITY_EUROPEAN_NUMBER));
        System.out.println("getDirectionality(' ') == WHITESPACE -> "
                + (Character.getDirectionality(' ') == Character.DIRECTIONALITY_WHITESPACE));
        System.out.println("getDirectionality('\\u0378') == UNDEFINED -> "
                + (Character.getDirectionality('\u0378') == Character.DIRECTIONALITY_UNDEFINED));
        System.out.println("getDirectionality(0x1F600) == OTHER_NEUTRALS -> "
                + (Character.getDirectionality(0x1F600) == Character.DIRECTIONALITY_OTHER_NEUTRALS));
        System.out.println("getDirectionality('\\uD83D') -> " + Character.getDirectionality('\uD83D')
                + "（char 重载只看单个代码单元）");

        section("getName-basic");
        System.out.println("getName('A')        -> " + Character.getName('A'));
        System.out.println("getName('\\u4E2D')   -> " + Character.getName('\u4E2D'));
        System.out.println("getName(0x1F600)    -> " + Character.getName(0x1F600));
        System.out.println("getName(0xE000)     -> " + Character.getName(0xE000));
        System.out.println("getName(0x0378)     -> " + Character.getName(0x0378));

        section("getName-invalid");
        try {
            Character.getName(-1);
        } catch (IllegalArgumentException ex) {
            System.out.println("getName(-1) -> " + ex.getClass().getName());
        }
        try {
            Character.getName(0x110000);
        } catch (IllegalArgumentException ex) {
            System.out.println("getName(0x110000) -> " + ex.getClass().getName());
        }

        section("getNumericValue-basic");
        System.out.println("getNumericValue('7')       -> " + Character.getNumericValue('7'));
        System.out.println("getNumericValue('A')       -> " + Character.getNumericValue('A'));
        System.out.println("getNumericValue('z')       -> " + Character.getNumericValue('z'));
        System.out.println("getNumericValue('\\u216C')  -> " + Character.getNumericValue('\u216C'));
        System.out.println("getNumericValue('\\u00BD')  -> " + Character.getNumericValue('\u00BD'));
        System.out.println("getNumericValue('!')       -> " + Character.getNumericValue('!'));
        System.out.println("getNumericValue(0x1D7CE)   -> " + Character.getNumericValue(0x1D7CE));

        section("getType-basic");
        System.out.println("getType('A') == UPPERCASE_LETTER -> "
                + (Character.getType('A') == Character.UPPERCASE_LETTER));
        System.out.println("getType('a') == LOWERCASE_LETTER -> "
                + (Character.getType('a') == Character.LOWERCASE_LETTER));
        System.out.println("getType('7') == DECIMAL_DIGIT_NUMBER -> "
                + (Character.getType('7') == Character.DECIMAL_DIGIT_NUMBER));
        System.out.println("getType('中') == OTHER_LETTER -> "
                + (Character.getType('中') == Character.OTHER_LETTER));
        System.out.println("getType(' ') == SPACE_SEPARATOR -> "
                + (Character.getType(' ') == Character.SPACE_SEPARATOR));
        System.out.println("getType('\\u0378') == UNASSIGNED -> "
                + (Character.getType('\u0378') == Character.UNASSIGNED));

        section("getType-supplementary");
        System.out.println("getType(0x1F600) == OTHER_SYMBOL -> "
                + (Character.getType(0x1F600) == Character.OTHER_SYMBOL));
        System.out.println("getType('\\uD83D') == SURROGATE -> "
                + (Character.getType('\uD83D') == Character.SURROGATE));

        section("isAlphabetic-basic");
        System.out.println("isAlphabetic('A')      -> " + Character.isAlphabetic('A'));
        System.out.println("isAlphabetic('z')      -> " + Character.isAlphabetic('z'));
        System.out.println("isAlphabetic('中')      -> " + Character.isAlphabetic('中'));
        System.out.println("isAlphabetic('\\u216B') -> " + Character.isAlphabetic('\u216B'));
        System.out.println("isAlphabetic('\\u0903') -> " + Character.isAlphabetic('\u0903'));
        System.out.println("isAlphabetic('7')      -> " + Character.isAlphabetic('7'));
        System.out.println("isAlphabetic('!')      -> " + Character.isAlphabetic('!'));
        System.out.println("isAlphabetic(0x1D400)  -> " + Character.isAlphabetic(0x1D400));

        section("equals-basic");
        Character a1 = Character.valueOf('A');
        Character a2 = Character.valueOf('A');
        System.out.println("valueOf('A').equals(valueOf('A')) -> " + a1.equals(a2));
        System.out.println("valueOf('A').equals(valueOf('a')) -> " + a1.equals(Character.valueOf('a')));
        System.out.println("valueOf('中').equals(valueOf('中')) -> "
                + Character.valueOf('中').equals(Character.valueOf('中')));
        System.out.println("equals(\"A\")（类型不同）          -> " + a1.equals("A"));
        System.out.println("equals(null)                      -> " + a1.equals(null));
        System.out.println("自反：a1.equals(a1)               -> " + a1.equals(a1));

        section("hashCode-basic");
        System.out.println("Character.valueOf('A').hashCode() -> " + Character.valueOf('A').hashCode());
        System.out.println("Character.hashCode('A')           -> " + Character.hashCode('A'));
        System.out.println("Character.hashCode('\\u4E2D')      -> " + Character.hashCode('\u4E2D'));
        System.out.println("Character.hashCode('\\uFFFF')      -> " + Character.hashCode('\uFFFF'));
        Character zh = Character.valueOf('中');
        System.out.println("实例与静态结果一致                 -> "
                + (zh.hashCode() == Character.hashCode('中')));
        System.out.println("equals 相等则 hashCode 相等        -> "
                + (Character.valueOf('A').equals(Character.valueOf('A'))
                        && Character.valueOf('A').hashCode() == Character.valueOf('A').hashCode()));
    }
}
