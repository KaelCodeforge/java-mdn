public class CharacterFieldCategoryExamples {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("enclosing-mark-basic");
        char me = '\u20DD';
        System.out.println("ENCLOSING_MARK = " + Character.ENCLOSING_MARK);
        System.out.println(String.format("U+%04X 的 getType = ", (int) me) + Character.getType(me));
        System.out.println("getType(U+20DD) == ENCLOSING_MARK -> "
                + (Character.getType(me) == Character.ENCLOSING_MARK));
        System.out.println("'A' 的 getType = " + Character.getType('A')
                + "，是 Me -> " + (Character.getType('A') == Character.ENCLOSING_MARK));

        section("end-punctuation-basic");
        char pe = ')';
        System.out.println("END_PUNCTUATION = " + Character.END_PUNCTUATION);
        System.out.println("')' 的 getType = " + Character.getType(pe));
        System.out.println("getType(')') == END_PUNCTUATION -> "
                + (Character.getType(pe) == Character.END_PUNCTUATION));
        System.out.println("']' 的 getType = " + Character.getType(']')
                + "，是 Pe -> " + (Character.getType(']') == Character.END_PUNCTUATION));
        System.out.println("'(' 的 getType = " + Character.getType('(')
                + "，是 Pe -> " + (Character.getType('(') == Character.END_PUNCTUATION));

        section("final-quote-punctuation-basic");
        char pf = '\u00BB';
        System.out.println("FINAL_QUOTE_PUNCTUATION = " + Character.FINAL_QUOTE_PUNCTUATION);
        System.out.println(String.format("U+%04X 的 getType = ", (int) pf) + Character.getType(pf));
        System.out.println("getType(U+00BB) == FINAL_QUOTE_PUNCTUATION -> "
                + (Character.getType(pf) == Character.FINAL_QUOTE_PUNCTUATION));
        System.out.println("'\"' 的 getType = " + Character.getType('"')
                + "，是 Pf -> " + (Character.getType('"') == Character.FINAL_QUOTE_PUNCTUATION));

        section("format-basic");
        char cf = '\u200B';
        System.out.println("FORMAT = " + Character.FORMAT);
        System.out.println(String.format("U+%04X 的 getType = ", (int) cf) + Character.getType(cf));
        System.out.println("getType(U+200B) == FORMAT -> "
                + (Character.getType(cf) == Character.FORMAT));
        System.out.println("' ' 的 getType = " + Character.getType(' ')
                + "，是 Cf -> " + (Character.getType(' ') == Character.FORMAT));

        section("initial-quote-punctuation-basic");
        char pi = '\u00AB';
        System.out.println("INITIAL_QUOTE_PUNCTUATION = " + Character.INITIAL_QUOTE_PUNCTUATION);
        System.out.println(String.format("U+%04X 的 getType = ", (int) pi) + Character.getType(pi));
        System.out.println("getType(U+00AB) == INITIAL_QUOTE_PUNCTUATION -> "
                + (Character.getType(pi) == Character.INITIAL_QUOTE_PUNCTUATION));
        System.out.println("U+00BB 的 getType = " + Character.getType('\u00BB')
                + "，是 Pi -> " + (Character.getType('\u00BB') == Character.INITIAL_QUOTE_PUNCTUATION));

        section("letter-number-basic");
        char nl = '\u2160';
        System.out.println("LETTER_NUMBER = " + Character.LETTER_NUMBER);
        System.out.println(String.format("U+%04X 的 getType = ", (int) nl) + Character.getType(nl));
        System.out.println("getType(U+2160) == LETTER_NUMBER -> "
                + (Character.getType(nl) == Character.LETTER_NUMBER));
        System.out.println("'1' 的 getType = " + Character.getType('1')
                + "，是 Nl -> " + (Character.getType('1') == Character.LETTER_NUMBER));

        section("line-separator-basic");
        char zl = '\u2028';
        System.out.println("LINE_SEPARATOR = " + Character.LINE_SEPARATOR);
        System.out.println(String.format("U+%04X 的 getType = ", (int) zl) + Character.getType(zl));
        System.out.println("getType(U+2028) == LINE_SEPARATOR -> "
                + (Character.getType(zl) == Character.LINE_SEPARATOR));
        System.out.println("'\\n' 的 getType = " + Character.getType('\n')
                + "，是 Zl -> " + (Character.getType('\n') == Character.LINE_SEPARATOR));

        section("lowercase-letter-basic");
        char ll = 'a';
        System.out.println("LOWERCASE_LETTER = " + Character.LOWERCASE_LETTER);
        System.out.println("'a' 的 getType = " + Character.getType(ll));
        System.out.println("getType('a') == LOWERCASE_LETTER -> "
                + (Character.getType(ll) == Character.LOWERCASE_LETTER));
        System.out.println("isLowerCase('a') -> " + Character.isLowerCase(ll));
        System.out.println("isLowerCase('A') -> " + Character.isLowerCase('A'));

        section("math-symbol-basic");
        char sm = '+';
        System.out.println("MATH_SYMBOL = " + Character.MATH_SYMBOL);
        System.out.println("'+' 的 getType = " + Character.getType(sm));
        System.out.println("getType('+') == MATH_SYMBOL -> "
                + (Character.getType(sm) == Character.MATH_SYMBOL));
        System.out.println("'-' 的 getType = " + Character.getType('-')
                + "，是 Sm -> " + (Character.getType('-') == Character.MATH_SYMBOL));
    }
}
