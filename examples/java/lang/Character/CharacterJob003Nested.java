public class CharacterJob003Nested {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("UnicodeBlock-of");
        System.out.println("UnicodeBlock.of('A') -> " + Character.UnicodeBlock.of('A'));
        System.out.println("UnicodeBlock.of('中') -> " + Character.UnicodeBlock.of('中'));
        System.out.println("UnicodeBlock.of(0x1F600) -> " + Character.UnicodeBlock.of(0x1F600));
        System.out.println("UnicodeBlock.of(0x0378) -> " + Character.UnicodeBlock.of(0x0378));
        System.out.println("UnicodeBlock.of(0x2FE0) -> " + Character.UnicodeBlock.of(0x2FE0));
        System.out.println("of('中') == CJK_UNIFIED_IDEOGRAPHS -> "
                + (Character.UnicodeBlock.of('中') == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS));
        System.out.println("toString() -> " + Character.UnicodeBlock.of('A').toString());

        section("UnicodeBlock-forName");
        System.out.println("forName(\"Basic Latin\")             -> "
                + Character.UnicodeBlock.forName("Basic Latin"));
        System.out.println("forName(\"CJK Unified Ideographs\")  -> "
                + Character.UnicodeBlock.forName("CJK Unified Ideographs"));
        System.out.println("forName(\"EMOTICONS\")               -> "
                + Character.UnicodeBlock.forName("EMOTICONS"));
        try {
            Character.UnicodeBlock.forName("NO SUCH BLOCK");
        } catch (IllegalArgumentException ex) {
            System.out.println("forName(未知名字) -> " + ex.getClass().getName());
        }
        try {
            Character.UnicodeBlock.of(-1);
        } catch (IllegalArgumentException ex) {
            System.out.println("of(-1) -> " + ex.getClass().getName());
        }

        section("UnicodeScript-of");
        System.out.println("UnicodeScript.of('A')   -> " + Character.UnicodeScript.of('A'));
        System.out.println("UnicodeScript.of('中')   -> " + Character.UnicodeScript.of('中'));
        System.out.println("UnicodeScript.of('0')   -> " + Character.UnicodeScript.of('0'));
        System.out.println("UnicodeScript.of('\\u03B1') -> " + Character.UnicodeScript.of('\u03B1'));
        System.out.println("UnicodeScript.of(0x0378) -> " + Character.UnicodeScript.of(0x0378));
        System.out.println("of('中') == HAN -> "
                + (Character.UnicodeScript.of('中') == Character.UnicodeScript.HAN));
        try {
            Character.UnicodeScript.of(-1);
        } catch (IllegalArgumentException ex) {
            System.out.println("of(-1) -> " + ex.getClass().getName());
        }

        section("UnicodeScript-forName");
        System.out.println("forName(\"Han\")  -> " + Character.UnicodeScript.forName("Han"));
        System.out.println("forName(\"Hani\") -> " + Character.UnicodeScript.forName("Hani"));
        System.out.println("forName(\"latn\") -> " + Character.UnicodeScript.forName("latn"));
        try {
            Character.UnicodeScript.forName("NoSuchScript");
        } catch (IllegalArgumentException ex) {
            System.out.println("forName(未知名字) -> " + ex.getClass().getName());
        }
        try {
            Character.UnicodeScript.forName(null);
        } catch (NullPointerException ex) {
            System.out.println("forName(null) -> " + ex.getClass().getName());
        }
    }
}
