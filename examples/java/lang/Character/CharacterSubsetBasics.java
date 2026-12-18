public class CharacterSubsetBasics {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("subset-basic");
        Character.Subset latin = Character.UnicodeBlock.BASIC_LATIN;
        System.out.println("latin.toString() -> " + latin);
        System.out.println("latin.equals(BASIC_LATIN) -> "
                + latin.equals(Character.UnicodeBlock.BASIC_LATIN));
        System.out.println("latin.equals(GREEK) -> " + latin.equals(Character.UnicodeBlock.GREEK));
        System.out.println("latin.hashCode() == BASIC_LATIN.hashCode() -> "
                + (latin.hashCode() == Character.UnicodeBlock.BASIC_LATIN.hashCode()));

        section("subset-unicode-block");
        System.out.println("UnicodeBlock.of('A') -> " + Character.UnicodeBlock.of('A'));
        System.out.println("UnicodeBlock.of('中') -> " + Character.UnicodeBlock.of('中'));
        System.out.println("BASIC_LATIN instanceof Subset -> "
                + (Character.UnicodeBlock.BASIC_LATIN instanceof Character.Subset));
        System.out.println("Subset.class.getName() -> " + Character.Subset.class.getName());
    }
}
