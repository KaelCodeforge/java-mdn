public class CharacterConstructorBasics {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("character-constructor-basic");
        Character c = new Character('A');
        System.out.println("new Character('A') -> " + c);
        System.out.println("charValue()         -> " + c.charValue());
        System.out.println("toString()          -> " + c.toString());
        System.out.println("equals(Character.valueOf('A')) -> " + c.equals(Character.valueOf('A')));

        section("character-constructor-identity");
        Character a = new Character('A');
        Character b = new Character('A');
        System.out.println("new Character('A') == new Character('A') -> " + (a == b));
        System.out.println("a.equals(b) -> " + a.equals(b));
        System.out.println("new Character('A') == Character.valueOf('A') -> "
                + (a == Character.valueOf('A')));
        System.out.println("Character.valueOf('A') == Character.valueOf('A') -> "
                + (Character.valueOf('A') == Character.valueOf('A')));

        section("character-constructor-charvalue");
        Character digit = new Character('7');
        char raw = digit.charValue();
        System.out.println("charValue() -> " + raw);
        System.out.println("Character.getNumericValue(raw) -> " + Character.getNumericValue(raw));
        System.out.println("Character.digit(raw, 10) -> " + Character.digit(raw, 10));
    }
}
