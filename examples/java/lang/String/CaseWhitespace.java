// @require-jdk 11
// 本组包含 Java 11 的 stripLeading/stripTrailing/isBlank，整体按 JDK 11+ 编译运行
public class CaseWhitespace {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        java.util.Locale.setDefault(java.util.Locale.ROOT);

        // ---------- trim ----------
        section("trim-basic");
        String s = "  Hello  ";
        System.out.println("trim -> [" + s.trim() + "] 长度 " + s.trim().length());
        System.out.println("\\t\\n 也算：[\\tHi\\n] trim -> [" + "\tHi\n".trim() + "]");
        System.out.println("控制字符 \\u0001\\u001F 也被 trim 删掉：" + ("\u0001\u001FX\u001F".trim().equals("X")));

        section("trim-range");
        String full = "\u3000X\u3000";
        String nbsp = "\u00A0X\u00A0";
        System.out.println("全角空格 U+3000：trim 后长度 " + full.trim().length() + "（没删）");
        System.out.println("不换行空格 U+00A0：trim 后长度 " + nbsp.trim().length() + "（没删）");
        System.out.println("同串 strip 后长度：" + full.strip().length() + " / " + nbsp.strip().length() + "（都删了）");

        section("trim-identity");
        String clean = "abc";
        System.out.println("无可删时返回原对象：" + (clean.trim() == clean));
        String all = "   ";
        String r = all.trim();
        System.out.println("全空白 trim 后 isEmpty()：" + r.isEmpty() + "，equals(\"\")：" + r.equals(""));

        // ---------- stripLeading ----------
        section("strip-leading-basic");
        String m = "  mid  dle  ";
        System.out.println("原串           -> [" + m + "] 长度 " + m.length());
        System.out.println("stripLeading   -> [" + m.stripLeading() + "] 长度 " + m.stripLeading().length());
        System.out.println("中间与尾随空白原样保留");

        section("strip-leading-identity");
        String noLead = "abc  ";
        System.out.println("无前导空白：stripLeading() == 原串 -> " + (noLead.stripLeading() == noLead));
        String lead = "  abc";
        System.out.println("只有前导空白时 stripLeading().equals(strip()) -> " + lead.stripLeading().equals(lead.strip())
                + "，但 == 是 " + (lead.stripLeading() == lead.strip()) + "（各建新串）");
        String clean2 = "abc";
        System.out.println("首尾都干净：stripLeading() == strip() == 原串 -> "
                + (clean2.stripLeading() == clean2 && clean2.strip() == clean2));

        section("strip-leading-range");
        System.out.println("\\u3000abc：stripLeading 长度 " + "\u3000abc".stripLeading().length());
        System.out.println("\\u00A0abc：stripLeading 长度 " + "\u00A0abc".stripLeading().length());

        // ---------- stripTrailing ----------
        section("strip-trailing-basic");
        String m2 = "  mid  dle  ";
        System.out.println("原串           -> [" + m2 + "] 长度 " + m2.length());
        System.out.println("stripTrailing  -> [" + m2.stripTrailing() + "] 长度 " + m2.stripTrailing().length());
        System.out.println("前导与中间空白原样保留");

        section("strip-trailing-identity");
        String noTrail = "  abc";
        System.out.println("无尾随空白：stripTrailing() == 原串 -> " + (noTrail.stripTrailing() == noTrail));
        String tail = "abc  ";
        System.out.println("只有尾随空白时 stripTrailing().equals(strip()) -> " + tail.stripTrailing().equals(tail.strip())
                + "，但 == 是 " + (tail.stripTrailing() == tail.strip()) + "（各建新串）");

        section("strip-trailing-range");
        System.out.println("abc\\u3000：stripTrailing 长度 " + "abc\u3000".stripTrailing().length());
        System.out.println("abc\\u00A0：stripTrailing 长度 " + "abc\u00A0".stripTrailing().length());

        // ---------- isBlank ----------
        section("isblank-vs-empty");
        String spaces = "  ";
        System.out.println("\"  \".isBlank() -> " + spaces.isBlank() + "，isEmpty() -> " + spaces.isEmpty());
        String empty = "";
        System.out.println("\"\".isBlank() -> " + empty.isBlank() + "，isEmpty() -> " + empty.isEmpty());
        String text = " a ";
        System.out.println("\" a \".isBlank() -> " + text.isBlank());

        section("isblank-range");
        System.out.println("\"\\u3000\".isBlank() -> " + "\u3000".isBlank());
        System.out.println("\"\\u00A0\".isBlank() -> " + "\u00A0".isBlank() + "（NBSP 不算空白）");
        System.out.println("混合 \" \\t\\n \".isBlank() -> " + " \t\n ".isBlank());

        section("isblank-null");
        try {
            String nul = null;
            System.out.println("null.isBlank() -> " + nul.isBlank());
        } catch (NullPointerException e) {
            System.out.println("null.isBlank() -> NullPointerException");
        }

        // ---------- toLowerCase ----------
        section("lower-basic");
        System.out.println("\"Hello World\".toLowerCase() -> " + "Hello World".toLowerCase());
        System.out.println("无变化时返回原对象 -> " + ("abc123".toLowerCase() == "abc123"));

        section("lower-turkish");
        java.util.Locale tr = new java.util.Locale("tr", "TR");
        System.out.println("\"I\".toLowerCase()          -> " + "I".toLowerCase());
        System.out.println("\"I\".toLowerCase(Locale.ROOT) -> " + "I".toLowerCase(java.util.Locale.ROOT));
        java.util.Locale old = java.util.Locale.getDefault();
        java.util.Locale.setDefault(tr);
        System.out.println("默认 Locale 为 tr 时 \"I\".toLowerCase() -> " + "I".toLowerCase()
                + "（\\u0131，无点 ı）");
        System.out.println("此时 \"I\".toLowerCase(Locale.ROOT) -> " + "I".toLowerCase(java.util.Locale.ROOT));
        java.util.Locale.setDefault(old);

        section("lower-greek");
        String sigmas = "\u03A3\u03A3";
        String lower = sigmas.toLowerCase();
        System.out.println("\"ΣΣ\".toLowerCase() -> 第一个 \\u" + Integer.toHexString(lower.charAt(0))
                + "（σ），第二个 \\u" + Integer.toHexString(lower.charAt(1)) + "（ς，词尾形）");
        String word = "\u039F\u03A3 \u0391\u03A3"; // ΟΣ ΑΣ
        System.out.println("\"ΟΣ ΑΣ\".toLowerCase() -> " + word.toLowerCase());

        // ---------- toLowerCase(Locale) ----------
        section("lower-locale-root");
        String key = "ID";
        System.out.println("\"ID\".toLowerCase(tr)    -> [" + key.toLowerCase(tr) + "] 不等于 \"id\"："
                + !key.toLowerCase(tr).equals("id"));
        System.out.println("\"ID\".toLowerCase(Locale.ROOT) -> [" + key.toLowerCase(java.util.Locale.ROOT) + "]");

        section("lower-locale-length");
        String dotted = "\u0130"; // İ
        String dl = dotted.toLowerCase(java.util.Locale.ROOT);
        System.out.println("'İ' lower(ROOT) 长度 " + dotted.length() + " -> " + dl.length()
                + "：一个 char 变两个（i + 结合上加点）");

        section("lower-locale-choice");
        java.util.Locale trTag = java.util.Locale.forLanguageTag("tr-TR");
        String boxedI = "I";
        System.out.println("\"I\".toLowerCase(ROOT)  -> " + boxedI.toLowerCase(java.util.Locale.ROOT));
        System.out.println("\"I\".toLowerCase(US)    -> " + boxedI.toLowerCase(java.util.Locale.US));
        System.out.println("\"I\".toLowerCase(tr-TR) -> U+"
                + Integer.toHexString(boxedI.toLowerCase(trTag).charAt(0)) + "（不是 i）");
        try {
            boxedI.toLowerCase((java.util.Locale) null);
        } catch (NullPointerException e) {
            System.out.println("locale 传 null -> " + e.getClass().getSimpleName());
        }

        section("lower-locale-tr-dotted-i");
        String capDottedI = "\u0130"; // İ
        String rootLower = capDottedI.toLowerCase(java.util.Locale.ROOT);
        String trLower = capDottedI.toLowerCase(java.util.Locale.forLanguageTag("tr-TR"));
        System.out.println("'İ'.toLowerCase(ROOT)  -> 长度 " + rootLower.length() + "，码点 U+"
                + Integer.toHexString(rootLower.charAt(0)) + " U+" + Integer.toHexString(rootLower.charAt(1)));
        System.out.println("'İ'.toLowerCase(tr-TR) -> 长度 " + trLower.length() + "，码点 U+"
                + Integer.toHexString(trLower.charAt(0)));

        // ---------- toUpperCase ----------
        section("upper-basic");
        System.out.println("\"Hello World\".toUpperCase() -> " + "Hello World".toUpperCase());
        System.out.println("无变化时返回原对象 -> " + ("ABC123".toUpperCase() == "ABC123"));

        section("upper-turkish");
        java.util.Locale tr3 = new java.util.Locale("tr", "TR");
        System.out.println("\"i\".toUpperCase()          -> " + "i".toUpperCase());
        System.out.println("\"i\".toUpperCase(Locale.ROOT) -> " + "i".toUpperCase(java.util.Locale.ROOT));
        System.out.println("\"i\".toUpperCase(tr)         -> " + "i".toUpperCase(tr3)
                + "（\\u0130，带点 İ）");
        java.util.Locale old3 = java.util.Locale.getDefault();
        java.util.Locale.setDefault(tr3);
        System.out.println("默认 Locale 为 tr 时 \"i\".toUpperCase() -> " + "i".toUpperCase()
                + "，toUpperCase(Locale.ROOT) -> " + "i".toUpperCase(java.util.Locale.ROOT));
        java.util.Locale.setDefault(old3);

        // ---------- toUpperCase(Locale) ----------
        section("upper-locale-ssharp");
        String str = "Stra\u00DFe";
        String up = str.toUpperCase(java.util.Locale.ROOT);
        System.out.println("\"Straße\".toUpperCase(ROOT) -> [" + up + "] 长度 " + str.length()
                + " -> " + up.length() + "（ß 变 SS，变长）");

        section("upper-locale-turkish");
        java.util.Locale tr4 = new java.util.Locale("tr", "TR");
        System.out.println("\"id\".toUpperCase(tr)    -> [" + "id".toUpperCase(tr4) + "]（不等于 \"ID\"："
                + !"id".toUpperCase(tr4).equals("ID") + ")");
        System.out.println("\"id\".toUpperCase(ROOT) -> [" + "id".toUpperCase(java.util.Locale.ROOT) + "]");

        section("upper-locale-choice");
        java.util.Locale trTagUpper = java.util.Locale.forLanguageTag("tr-TR");
        String smallI = "i";
        System.out.println("\"i\".toUpperCase(ROOT)  -> " + smallI.toUpperCase(java.util.Locale.ROOT));
        System.out.println("\"i\".toUpperCase(US)    -> " + smallI.toUpperCase(java.util.Locale.US));
        System.out.println("\"i\".toUpperCase(tr-TR) -> U+"
                + Integer.toHexString(smallI.toUpperCase(trTagUpper).charAt(0)) + "（不是 I）");
        try {
            smallI.toUpperCase((java.util.Locale) null);
        } catch (NullPointerException e) {
            System.out.println("locale 传 null -> " + e.getClass().getSimpleName());
        }
    }
}
