public class StringBasics {
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("literal-and-new");
        String s1 = "hello";
        String s2 = new String("hello");
        System.out.println("字面量      : " + s1);
        System.out.println("new String  : " + s2);
        System.out.println("s1 == s2    : " + (s1 == s2));
        System.out.println("s1.equals(s2): " + s1.equals(s2));
        System.out.println("s2.intern() == s1: " + (s2.intern() == s1));

        section("immutable");
        String a = "abc";
        String b = a.concat("def");
        a.replace('a', 'z');
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("a.replace 的返回值 = " + a.replace('a', 'z'));
        System.out.println("调用之后 a 还是 = " + a);

        section("pool");
        String x = "java";
        String y = "ja" + "va";
        String z = "ja";
        String w = z + "va";
        System.out.println("y == x（编译期常量折叠）: " + (y == x));
        System.out.println("w == x（运行时拼接）    : " + (w == x));
        System.out.println("w.intern() == x         : " + (w.intern() == x));

        section("unicode-length");
        String emoji = "\uD83D\uDE04";
        System.out.println("emoji = " + emoji);
        System.out.println("length()（代码单元）    = " + emoji.length());
        System.out.println("codePointCount（代码点） = " + emoji.codePointCount(0, emoji.length()));
        String rare = "\uD842\uDFB7野家";
        System.out.println("rare = " + rare + "，length() = " + rare.length());
        rare.codePoints().forEach(cp -> System.out.println("  代码点 U+" + Integer.toHexString(cp).toUpperCase()));

        section("compare");
        String m = "apple";
        String n = "banana";
        System.out.println("compareTo(banana)      = " + m.compareTo(n));
        System.out.println("equals(banana)         = " + m.equals(n));
        System.out.println("equalsIgnoreCase(APPLE) = " + m.equalsIgnoreCase("APPLE"));
    }
}
