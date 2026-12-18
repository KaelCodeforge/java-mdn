public class CharacterConstants {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("bytes-basic");
        System.out.println("Character.BYTES   = " + Character.BYTES);
        System.out.println("Character.SIZE    = " + Character.SIZE);
        System.out.println("SIZE / Byte.SIZE  = " + (Character.SIZE / Byte.SIZE));
        System.out.println("BYTES == 2        -> " + (Character.BYTES == 2));

        section("combining-spacing-mark-basic");
        char mcs = '\u0903';
        System.out.println("COMBINING_SPACING_MARK = " + Character.COMBINING_SPACING_MARK);
        System.out.println(String.format("U+%04X 的 getType = ", (int) mcs) + Character.getType(mcs));
        System.out.println("getType(ch) == COMBINING_SPACING_MARK -> "
                + (Character.getType(mcs) == Character.COMBINING_SPACING_MARK));
        System.out.println("'A' 的 getType = " + Character.getType('A')
                + "，是 Mc -> " + (Character.getType('A') == Character.COMBINING_SPACING_MARK));

        section("connector-punctuation-basic");
        char pc = '_';
        System.out.println("CONNECTOR_PUNCTUATION = " + Character.CONNECTOR_PUNCTUATION);
        System.out.println("'_' 的 getType = " + Character.getType(pc));
        System.out.println("getType('_') == CONNECTOR_PUNCTUATION -> "
                + (Character.getType(pc) == Character.CONNECTOR_PUNCTUATION));
        System.out.println("'-' 的 getType = " + Character.getType('-')
                + "，是 Pc -> " + (Character.getType('-') == Character.CONNECTOR_PUNCTUATION));

        section("control-basic");
        char cc = '\n';
        System.out.println("CONTROL = " + Character.CONTROL);
        System.out.println(String.format("U+%04X 的 getType = ", (int) cc) + Character.getType(cc));
        System.out.println("getType('\\n') == CONTROL -> " + (Character.getType(cc) == Character.CONTROL));
        System.out.println("'A' 的 getType = " + Character.getType('A')
                + "，是 Cc -> " + (Character.getType('A') == Character.CONTROL));

        section("currency-symbol-basic");
        char sc = '$';
        System.out.println("CURRENCY_SYMBOL = " + Character.CURRENCY_SYMBOL);
        System.out.println("'$' 的 getType = " + Character.getType(sc));
        System.out.println("getType('$') == CURRENCY_SYMBOL -> "
                + (Character.getType(sc) == Character.CURRENCY_SYMBOL));
        System.out.println("'#' 的 getType = " + Character.getType('#')
                + "，是 Sc -> " + (Character.getType('#') == Character.CURRENCY_SYMBOL));

        section("dash-punctuation-basic");
        char pd = '-';
        System.out.println("DASH_PUNCTUATION = " + Character.DASH_PUNCTUATION);
        System.out.println("'-' 的 getType = " + Character.getType(pd));
        System.out.println("getType('-') == DASH_PUNCTUATION -> "
                + (Character.getType(pd) == Character.DASH_PUNCTUATION));
        System.out.println("'_' 的 getType = " + Character.getType('_')
                + "，是 Pd -> " + (Character.getType('_') == Character.DASH_PUNCTUATION));

        section("decimal-digit-number-basic");
        char nd = '7';
        System.out.println("DECIMAL_DIGIT_NUMBER = " + Character.DECIMAL_DIGIT_NUMBER);
        System.out.println("'7' 的 getType = " + Character.getType(nd));
        System.out.println("getType('7') == DECIMAL_DIGIT_NUMBER -> "
                + (Character.getType(nd) == Character.DECIMAL_DIGIT_NUMBER));
        System.out.println("'A' 的 getType = " + Character.getType('A')
                + "，是 Nd -> " + (Character.getType('A') == Character.DECIMAL_DIGIT_NUMBER));

        section("directionality-arabic-number-basic");
        char an = '\u0660';
        System.out.println("DIRECTIONALITY_ARABIC_NUMBER = " + Character.DIRECTIONALITY_ARABIC_NUMBER);
        System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) an)
                + Character.getDirectionality(an));
        System.out.println("getDirectionality(AN) == DIRECTIONALITY_ARABIC_NUMBER -> "
                + (Character.getDirectionality(an) == Character.DIRECTIONALITY_ARABIC_NUMBER));
        System.out.println("'0' 的 getDirectionality = " + Character.getDirectionality('0')
                + "，是 AN -> " + (Character.getDirectionality('0') == Character.DIRECTIONALITY_ARABIC_NUMBER));

        section("directionality-boundary-neutral-basic");
        char bn = '\u00AD';
        System.out.println("DIRECTIONALITY_BOUNDARY_NEUTRAL = " + Character.DIRECTIONALITY_BOUNDARY_NEUTRAL);
        System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) bn)
                + Character.getDirectionality(bn));
        System.out.println("getDirectionality(BN) == DIRECTIONALITY_BOUNDARY_NEUTRAL -> "
                + (Character.getDirectionality(bn) == Character.DIRECTIONALITY_BOUNDARY_NEUTRAL));
        System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
                + "，是 BN -> " + (Character.getDirectionality('A') == Character.DIRECTIONALITY_BOUNDARY_NEUTRAL));

        section("directionality-common-number-separator-basic");
        char cs = ',';
        System.out.println("DIRECTIONALITY_COMMON_NUMBER_SEPARATOR = "
                + Character.DIRECTIONALITY_COMMON_NUMBER_SEPARATOR);
        System.out.println("',' 的 getDirectionality = " + Character.getDirectionality(cs));
        System.out.println("getDirectionality(',') == DIRECTIONALITY_COMMON_NUMBER_SEPARATOR -> "
                + (Character.getDirectionality(cs) == Character.DIRECTIONALITY_COMMON_NUMBER_SEPARATOR));
        System.out.println("'0' 的 getDirectionality = " + Character.getDirectionality('0')
                + "，是 CS -> "
                + (Character.getDirectionality('0') == Character.DIRECTIONALITY_COMMON_NUMBER_SEPARATOR));

        section("directionality-european-number-basic");
        char en = '0';
        System.out.println("DIRECTIONALITY_EUROPEAN_NUMBER = " + Character.DIRECTIONALITY_EUROPEAN_NUMBER);
        System.out.println("'0' 的 getDirectionality = " + Character.getDirectionality(en));
        System.out.println("getDirectionality('0') == DIRECTIONALITY_EUROPEAN_NUMBER -> "
                + (Character.getDirectionality(en) == Character.DIRECTIONALITY_EUROPEAN_NUMBER));
        System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
                + "，是 EN -> " + (Character.getDirectionality('A') == Character.DIRECTIONALITY_EUROPEAN_NUMBER));

        section("directionality-european-number-separator-basic");
        char es = '+';
        System.out.println("DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR = "
                + Character.DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR);
        System.out.println("'+' 的 getDirectionality = " + Character.getDirectionality(es));
        System.out.println("getDirectionality('+') == DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR -> "
                + (Character.getDirectionality(es) == Character.DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR));
        System.out.println("'0' 的 getDirectionality = " + Character.getDirectionality('0')
                + "，是 ES -> "
                + (Character.getDirectionality('0') == Character.DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR));

        section("directionality-european-number-terminator-basic");
        char et = '#';
        System.out.println("DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR = "
                + Character.DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR);
        System.out.println("'#' 的 getDirectionality = " + Character.getDirectionality(et));
        System.out.println("getDirectionality('#') == DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR -> "
                + (Character.getDirectionality(et) == Character.DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR));
        System.out.println("'0' 的 getDirectionality = " + Character.getDirectionality('0')
                + "，是 ET -> "
                + (Character.getDirectionality('0') == Character.DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR));

        section("directionality-left-to-right-basic");
        char l = 'A';
        System.out.println("DIRECTIONALITY_LEFT_TO_RIGHT = " + Character.DIRECTIONALITY_LEFT_TO_RIGHT);
        System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality(l));
        System.out.println("getDirectionality('A') == DIRECTIONALITY_LEFT_TO_RIGHT -> "
                + (Character.getDirectionality(l) == Character.DIRECTIONALITY_LEFT_TO_RIGHT));
        System.out.println("'0' 的 getDirectionality = " + Character.getDirectionality('0')
                + "，是 L -> " + (Character.getDirectionality('0') == Character.DIRECTIONALITY_LEFT_TO_RIGHT));

        section("directionality-left-to-right-embedding-basic");
        char lre = '\u202A';
        System.out.println("DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING = "
                + Character.DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING);
        System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) lre)
                + Character.getDirectionality(lre));
        System.out.println("getDirectionality(LRE) == DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING -> "
                + (Character.getDirectionality(lre) == Character.DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING));
        System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
                + "，是 LRE -> "
                + (Character.getDirectionality('A') == Character.DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING));

        section("directionality-left-to-right-override-basic");
        char lro = '\u202D';
        System.out.println("DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE = "
                + Character.DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE);
        System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) lro)
                + Character.getDirectionality(lro));
        System.out.println("getDirectionality(LRO) == DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE -> "
                + (Character.getDirectionality(lro) == Character.DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE));
        System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
                + "，是 LRO -> "
                + (Character.getDirectionality('A') == Character.DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE));

        section("directionality-nonspacing-mark-basic");
        char nsm = '\u0300';
        System.out.println("DIRECTIONALITY_NONSPACING_MARK = " + Character.DIRECTIONALITY_NONSPACING_MARK);
        System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) nsm)
                + Character.getDirectionality(nsm));
        System.out.println("getDirectionality(NSM) == DIRECTIONALITY_NONSPACING_MARK -> "
                + (Character.getDirectionality(nsm) == Character.DIRECTIONALITY_NONSPACING_MARK));
        System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
                + "，是 NSM -> "
                + (Character.getDirectionality('A') == Character.DIRECTIONALITY_NONSPACING_MARK));

        section("directionality-other-neutrals-basic");
        char on = '!';
        System.out.println("DIRECTIONALITY_OTHER_NEUTRALS = " + Character.DIRECTIONALITY_OTHER_NEUTRALS);
        System.out.println("'!' 的 getDirectionality = " + Character.getDirectionality(on));
        System.out.println("getDirectionality('!') == DIRECTIONALITY_OTHER_NEUTRALS -> "
                + (Character.getDirectionality(on) == Character.DIRECTIONALITY_OTHER_NEUTRALS));
        System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
                + "，是 ON -> " + (Character.getDirectionality('A') == Character.DIRECTIONALITY_OTHER_NEUTRALS));

        section("directionality-paragraph-separator-basic");
        char b = '\n';
        System.out.println("DIRECTIONALITY_PARAGRAPH_SEPARATOR = "
                + Character.DIRECTIONALITY_PARAGRAPH_SEPARATOR);
        System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) b)
                + Character.getDirectionality(b));
        System.out.println("getDirectionality('\\n') == DIRECTIONALITY_PARAGRAPH_SEPARATOR -> "
                + (Character.getDirectionality(b) == Character.DIRECTIONALITY_PARAGRAPH_SEPARATOR));
        System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
                + "，是 B -> "
                + (Character.getDirectionality('A') == Character.DIRECTIONALITY_PARAGRAPH_SEPARATOR));

        section("directionality-pop-directional-format-basic");
        char pdf = '\u202C';
        System.out.println("DIRECTIONALITY_POP_DIRECTIONAL_FORMAT = "
                + Character.DIRECTIONALITY_POP_DIRECTIONAL_FORMAT);
        System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) pdf)
                + Character.getDirectionality(pdf));
        System.out.println("getDirectionality(PDF) == DIRECTIONALITY_POP_DIRECTIONAL_FORMAT -> "
                + (Character.getDirectionality(pdf) == Character.DIRECTIONALITY_POP_DIRECTIONAL_FORMAT));
        System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
                + "，是 PDF -> "
                + (Character.getDirectionality('A') == Character.DIRECTIONALITY_POP_DIRECTIONAL_FORMAT));

        section("directionality-right-to-left-basic");
        char r = '\u05D0';
        System.out.println("DIRECTIONALITY_RIGHT_TO_LEFT = " + Character.DIRECTIONALITY_RIGHT_TO_LEFT);
        System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) r)
                + Character.getDirectionality(r));
        System.out.println("getDirectionality(R) == DIRECTIONALITY_RIGHT_TO_LEFT -> "
                + (Character.getDirectionality(r) == Character.DIRECTIONALITY_RIGHT_TO_LEFT));
        System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
                + "，是 R -> " + (Character.getDirectionality('A') == Character.DIRECTIONALITY_RIGHT_TO_LEFT));
    }
}
