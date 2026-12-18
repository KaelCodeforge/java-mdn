public class CharacterIdentifierChecks004 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("isIdentifierIgnorable-basic");
        System.out.println("isIdentifierIgnorable((char)0x0000) -> " + Character.isIdentifierIgnorable((char) 0x0000));
        System.out.println("isIdentifierIgnorable('\\t')         -> " + Character.isIdentifierIgnorable('\t'));
        System.out.println("isIdentifierIgnorable((char)0x000E) -> " + Character.isIdentifierIgnorable((char) 0x000E));
        System.out.println("isIdentifierIgnorable((char)0x001B) -> " + Character.isIdentifierIgnorable((char) 0x001B));
        System.out.println("isIdentifierIgnorable((char)0x001C) -> " + Character.isIdentifierIgnorable((char) 0x001C));
        System.out.println("isIdentifierIgnorable((char)0x007F) -> " + Character.isIdentifierIgnorable((char) 0x007F));
        System.out.println("isIdentifierIgnorable((char)0x009F) -> " + Character.isIdentifierIgnorable((char) 0x009F));
        System.out.println("isIdentifierIgnorable(0x200E)       -> " + Character.isIdentifierIgnorable(0x200E));
        System.out.println("isIdentifierIgnorable('a')          -> " + Character.isIdentifierIgnorable('a'));

        section("isJavaIdentifierPart-basic");
        System.out.println("isJavaIdentifierPart('a')     -> " + Character.isJavaIdentifierPart('a'));
        System.out.println("isJavaIdentifierPart('1')     -> " + Character.isJavaIdentifierPart('1'));
        System.out.println("isJavaIdentifierPart('_')     -> " + Character.isJavaIdentifierPart('_'));
        System.out.println("isJavaIdentifierPart('$')     -> " + Character.isJavaIdentifierPart('$'));
        System.out.println("isJavaIdentifierPart('中')    -> " + Character.isJavaIdentifierPart('中'));
        System.out.println("isJavaIdentifierPart((char)0x0000) -> " + Character.isJavaIdentifierPart((char) 0x0000));
        System.out.println("isJavaIdentifierPart(' ')     -> " + Character.isJavaIdentifierPart(' '));
        System.out.println("isJavaIdentifierPart('-')     -> " + Character.isJavaIdentifierPart('-'));
        System.out.println("isJavaIdentifierPart(0x0301)  -> " + Character.isJavaIdentifierPart(0x0301));

        section("isJavaIdentifierStart-basic");
        System.out.println("isJavaIdentifierStart('a')    -> " + Character.isJavaIdentifierStart('a'));
        System.out.println("isJavaIdentifierStart('_')    -> " + Character.isJavaIdentifierStart('_'));
        System.out.println("isJavaIdentifierStart('$')    -> " + Character.isJavaIdentifierStart('$'));
        System.out.println("isJavaIdentifierStart('中')   -> " + Character.isJavaIdentifierStart('中'));
        System.out.println("isJavaIdentifierStart(0x216B) -> " + Character.isJavaIdentifierStart(0x216B));
        System.out.println("isJavaIdentifierStart(0x10400) -> " + Character.isJavaIdentifierStart(0x10400));
        System.out.println("isJavaIdentifierStart('1')    -> " + Character.isJavaIdentifierStart('1'));
        System.out.println("isJavaIdentifierStart(' ')    -> " + Character.isJavaIdentifierStart(' '));
        System.out.println("isJavaIdentifierStart(0x0301) -> " + Character.isJavaIdentifierStart(0x0301));

        section("isJavaLetter-basic");
        System.out.println("isJavaLetter('a')    -> " + Character.isJavaLetter('a'));
        System.out.println("isJavaLetter('$')    -> " + Character.isJavaLetter('$'));
        System.out.println("isJavaLetter('_')    -> " + Character.isJavaLetter('_'));
        System.out.println("isJavaLetter('1')    -> " + Character.isJavaLetter('1'));
        System.out.println("isJavaLetter(' ')    -> " + Character.isJavaLetter(' '));

        section("isJavaLetterOrDigit-basic");
        System.out.println("isJavaLetterOrDigit('a')  -> " + Character.isJavaLetterOrDigit('a'));
        System.out.println("isJavaLetterOrDigit('1')  -> " + Character.isJavaLetterOrDigit('1'));
        System.out.println("isJavaLetterOrDigit('_')  -> " + Character.isJavaLetterOrDigit('_'));
        System.out.println("isJavaLetterOrDigit('$')  -> " + Character.isJavaLetterOrDigit('$'));
        System.out.println("isJavaLetterOrDigit('-')  -> " + Character.isJavaLetterOrDigit('-'));
        System.out.println("isJavaLetterOrDigit(' ')  -> " + Character.isJavaLetterOrDigit(' '));

        section("isLetter-basic");
        System.out.println("isLetter('a')       -> " + Character.isLetter('a'));
        System.out.println("isLetter('Z')       -> " + Character.isLetter('Z'));
        System.out.println("isLetter('中')      -> " + Character.isLetter('中'));
        System.out.println("isLetter('1')       -> " + Character.isLetter('1'));
        System.out.println("isLetter('_')       -> " + Character.isLetter('_'));
        System.out.println("isLetter(0x10400)   -> " + Character.isLetter(0x10400));
        System.out.println("isLetter(0x216B)    -> " + Character.isLetter(0x216B));
        System.out.println("isLetter(0x0301)    -> " + Character.isLetter(0x0301));

        section("isLetterOrDigit-basic");
        System.out.println("isLetterOrDigit('a')     -> " + Character.isLetterOrDigit('a'));
        System.out.println("isLetterOrDigit('7')     -> " + Character.isLetterOrDigit('7'));
        System.out.println("isLetterOrDigit('中')    -> " + Character.isLetterOrDigit('中'));
        System.out.println("isLetterOrDigit('_')     -> " + Character.isLetterOrDigit('_'));
        System.out.println("isLetterOrDigit(' ')     -> " + Character.isLetterOrDigit(' '));
        System.out.println("isLetterOrDigit(0xFF11)  -> " + Character.isLetterOrDigit(0xFF11));
        System.out.println("isLetterOrDigit(0x216B)  -> " + Character.isLetterOrDigit(0x216B));

        section("isUnicodeIdentifierPart-basic");
        System.out.println("isUnicodeIdentifierPart('a')     -> " + Character.isUnicodeIdentifierPart('a'));
        System.out.println("isUnicodeIdentifierPart('1')     -> " + Character.isUnicodeIdentifierPart('1'));
        System.out.println("isUnicodeIdentifierPart('_')     -> " + Character.isUnicodeIdentifierPart('_'));
        System.out.println("isUnicodeIdentifierPart('中')    -> " + Character.isUnicodeIdentifierPart('中'));
        System.out.println("isUnicodeIdentifierPart((char)0x0000) -> " + Character.isUnicodeIdentifierPart((char) 0x0000));
        System.out.println("isUnicodeIdentifierPart('$')     -> " + Character.isUnicodeIdentifierPart('$'));
        System.out.println("isUnicodeIdentifierPart('-')     -> " + Character.isUnicodeIdentifierPart('-'));
        System.out.println("isUnicodeIdentifierPart(0x0301)  -> " + Character.isUnicodeIdentifierPart(0x0301));
        System.out.println("isUnicodeIdentifierPart(0x10428) -> " + Character.isUnicodeIdentifierPart(0x10428));
    }
}
