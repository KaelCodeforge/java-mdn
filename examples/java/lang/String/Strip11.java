// @require-jdk 11
public class Strip11 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("strip");
        String s = "\u3000\u2003 Hello \u2003\u3000";
        System.out.println("strip  -> [" + s.strip() + "] 长度 " + s.strip().length());
        System.out.println("leading-> [" + s.stripLeading() + "]");
        System.out.println("trailing->[" + s.stripTrailing() + "]");

        section("edge");
        String all = "\u3000 \t\n";
        System.out.println("全空白：strip 后长度 = " + all.strip().length() + "，isEmpty = " + all.strip().isEmpty());

        String tidy = "Hello";
        System.out.println("无可去空白：返回同一对象 = " + (tidy.strip() == tidy));

        String nbsp = "\u00A0Hello\u00A0";
        System.out.println("不换行空格 U+00A0：length " + nbsp.length() + " -> " + nbsp.strip().length());

        String full = "\u3000Hello\u3000";
        System.out.println("全角空格 U+3000：length " + full.length() + " -> " + full.strip().length());
    }
}
