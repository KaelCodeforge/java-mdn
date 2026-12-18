public class CharacterFieldBidiExamples {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("directionality-right-to-left-arabic-basic");
        char al = '\u0627';
        System.out.println("DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC = "
                + Character.DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC);
        System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) al)
                + Character.getDirectionality(al));
        System.out.println("getDirectionality(AL) == DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC -> "
                + (Character.getDirectionality(al) == Character.DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC));
        System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
                + "，是 AL -> "
                + (Character.getDirectionality('A') == Character.DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC));

        section("directionality-right-to-left-embedding-basic");
        char rle = '\u202B';
        System.out.println("DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING = "
                + Character.DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING);
        System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) rle)
                + Character.getDirectionality(rle));
        System.out.println("getDirectionality(RLE) == DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING -> "
                + (Character.getDirectionality(rle) == Character.DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING));
        System.out.println("U+202A 的 getDirectionality = " + Character.getDirectionality('\u202A')
                + "，是 RLE -> "
                + (Character.getDirectionality('\u202A') == Character.DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING));

        section("directionality-right-to-left-override-basic");
        char rlo = '\u202E';
        System.out.println("DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE = "
                + Character.DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE);
        System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) rlo)
                + Character.getDirectionality(rlo));
        System.out.println("getDirectionality(RLO) == DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE -> "
                + (Character.getDirectionality(rlo) == Character.DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE));
        System.out.println("U+202D 的 getDirectionality = " + Character.getDirectionality('\u202D')
                + "，是 RLO -> "
                + (Character.getDirectionality('\u202D') == Character.DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE));
        System.out.println("U+202C 是弹出格式符 PDF，其方向类别 = " + Character.getDirectionality('\u202C'));

        section("directionality-segment-separator-basic");
        char s = '\t';
        System.out.println("DIRECTIONALITY_SEGMENT_SEPARATOR = "
                + Character.DIRECTIONALITY_SEGMENT_SEPARATOR);
        System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) s)
                + Character.getDirectionality(s));
        System.out.println("getDirectionality('\\t') == DIRECTIONALITY_SEGMENT_SEPARATOR -> "
                + (Character.getDirectionality(s) == Character.DIRECTIONALITY_SEGMENT_SEPARATOR));
        System.out.println("' ' 的 getDirectionality = " + Character.getDirectionality(' ')
                + "，是 S -> "
                + (Character.getDirectionality(' ') == Character.DIRECTIONALITY_SEGMENT_SEPARATOR));

        section("directionality-undefined-basic");
        char undef = '\uFFFF';
        System.out.println("DIRECTIONALITY_UNDEFINED = " + Character.DIRECTIONALITY_UNDEFINED);
        System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) undef)
                + Character.getDirectionality(undef));
        System.out.println("getDirectionality(U+FFFF) == DIRECTIONALITY_UNDEFINED -> "
                + (Character.getDirectionality(undef) == Character.DIRECTIONALITY_UNDEFINED));
        System.out.println("getDirectionality(U+10FFFF) = " + Character.getDirectionality(0x10FFFF));
        System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
                + "，是 UNDEFINED -> "
                + (Character.getDirectionality('A') == Character.DIRECTIONALITY_UNDEFINED));

        section("directionality-whitespace-basic");
        char ws = ' ';
        System.out.println("DIRECTIONALITY_WHITESPACE = " + Character.DIRECTIONALITY_WHITESPACE);
        System.out.println("' ' 的 getDirectionality = " + Character.getDirectionality(ws));
        System.out.println("getDirectionality(' ') == DIRECTIONALITY_WHITESPACE -> "
                + (Character.getDirectionality(ws) == Character.DIRECTIONALITY_WHITESPACE));
        System.out.println("'\\u00A0' 的 getDirectionality = " + Character.getDirectionality('\u00A0')
                + "，是 WS -> "
                + (Character.getDirectionality('\u00A0') == Character.DIRECTIONALITY_WHITESPACE));
        System.out.println("'\\t' 的 getDirectionality = " + Character.getDirectionality('\t')
                + "，是 WS -> "
                + (Character.getDirectionality('\t') == Character.DIRECTIONALITY_WHITESPACE));
    }
}
