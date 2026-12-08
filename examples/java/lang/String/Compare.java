import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class Compare {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("eic-basic");
        System.out.println("\"Hello\".equalsIgnoreCase(\"HELLO\") -> " + "Hello".equalsIgnoreCase("HELLO"));
        System.out.println("\"Hello\".equalsIgnoreCase(\"hello!\") -> " + "Hello".equalsIgnoreCase("hello!"));
        System.out.println("\"Hello\".equalsIgnoreCase(null) -> " + "Hello".equalsIgnoreCase(null));

        section("eic-rules");
        System.out.println("长度不同：\"abc\" 与 \"ab\" -> " + "abc".equalsIgnoreCase("ab"));
        System.out.println("全角字母：\"Ａbc\" 与 \"abc\" -> " + "\uFF21bc".equalsIgnoreCase("abc"));
        System.out.println("代理对：😀 与 😁 -> " + "\uD83D\uDE00".equalsIgnoreCase("\uD83D\uDE01"));
        System.out.println("代理对：😀 与 😀 -> " + "\uD83D\uDE00".equalsIgnoreCase("\uD83D\uDE00"));

        section("eic-locale");
        Locale tr = new Locale("tr");
        System.out.println("\"I\".equalsIgnoreCase(\"i\") -> " + "I".equalsIgnoreCase("i"));
        System.out.println("土耳其语 \"I\".toLowerCase(tr) 的码点 -> U+" + Integer.toHexString("I".toLowerCase(tr).charAt(0)));
        System.out.println("\"I\".toLowerCase(tr).equals(\"i\".toLowerCase(tr)) -> " + "I".toLowerCase(tr).equals("i".toLowerCase(tr)));
        System.out.println("英文 Locale 下同样两个字符 -> " + "I".toLowerCase(Locale.ENGLISH).equals("i".toLowerCase(Locale.ENGLISH)));

        section("ct-basic");
        System.out.println("\"apple\".compareTo(\"apricot\") -> " + "apple".compareTo("apricot"));
        System.out.println("首处不同的字符：'p'(" + (int) 'p' + ") - 'r'(" + (int) 'r' + ") -> " + ('p' - 'r'));
        System.out.println("\"apple\".compareTo(\"apple\") -> " + "apple".compareTo("apple"));
        System.out.println("\"apple\".compareTo(\"Apple\") -> " + "apple".compareTo("Apple"));

        section("ct-prefix");
        System.out.println("\"app\".compareTo(\"apple\") -> " + "app".compareTo("apple"));
        System.out.println("\"apple\".compareTo(\"app\") -> " + "apple".compareTo("app"));
        System.out.println("\"\".compareTo(\"a\") -> " + "".compareTo("a"));

        section("ct-zero-equals");
        String a = "hello";
        String b = "hel" + "lo";
        System.out.println("a.compareTo(b) == 0 -> " + (a.compareTo(b) == 0));
        System.out.println("a.equals(b) -> " + a.equals(b));
        System.out.println("a.compareTo(\"Hello\") -> " + a.compareTo("Hello"));

        section("ctic-basic");
        System.out.println("\"apple\".compareToIgnoreCase(\"APRICOT\") -> " + "apple".compareToIgnoreCase("APRICOT"));
        System.out.println("\"APPLE\".compareToIgnoreCase(\"apple\") -> " + "APPLE".compareToIgnoreCase("apple"));
        System.out.println("\"a\".compareToIgnoreCase(\"B\") -> " + "a".compareToIgnoreCase("B"));

        section("ctic-vs-compareto");
        System.out.println("\"apple\".compareTo(\"Apple\") -> " + "apple".compareTo("Apple"));
        System.out.println("\"apple\".compareToIgnoreCase(\"Apple\") -> " + "apple".compareToIgnoreCase("Apple"));
        System.out.println("\"APPLE\".compareTo(\"apple\") -> " + "APPLE".compareTo("apple"));
        System.out.println("\"APPLE\".compareToIgnoreCase(\"apple\") -> " + "APPLE".compareToIgnoreCase("apple"));

        section("ctic-locale");
        Locale tr2 = new Locale("tr");
        System.out.println("\"I\".compareToIgnoreCase(\"i\") -> " + "I".compareToIgnoreCase("i"));
        System.out.println("土耳其语 \"I\".toLowerCase(tr2) 的码点 -> U+" + Integer.toHexString("I".toLowerCase(tr2).charAt(0)));
        System.out.println("\"I\".toLowerCase(tr2).compareTo(\"i\".toLowerCase(tr2)) -> " + "I".toLowerCase(tr2).compareTo("i".toLowerCase(tr2)));

        section("ce-cs-basic");
        StringBuilder sb = new StringBuilder("abc");
        System.out.println("\"abc\".contentEquals(sb) -> " + "abc".contentEquals(sb));
        sb.append("d");
        System.out.println("append(\"d\") 之后 \"abc\".contentEquals(sb) -> " + "abc".contentEquals(sb));
        System.out.println("此时 \"abcd\".contentEquals(sb) -> " + "abcd".contentEquals(sb));

        section("ce-cs-vs-equals");
        StringBuilder sb2 = new StringBuilder("abc");
        System.out.println("\"abc\".contentEquals(sb) -> " + "abc".contentEquals(sb2));
        System.out.println("\"abc\".equals(sb) -> " + "abc".equals(sb2));
        System.out.println("\"abc\".contentEquals(\"abc\") -> " + "abc".contentEquals("abc"));

        section("ce-cs-null");
        try {
            "abc".contentEquals((CharSequence) null);
        } catch (NullPointerException e) {
            System.out.println("contentEquals((CharSequence) null) -> " + e.getClass().getSimpleName());
        }
        System.out.println("\"abc\".contentEquals(\"\") -> " + "abc".contentEquals(""));
        System.out.println("\"\".contentEquals(\"\") -> " + "".contentEquals(""));

        section("ce-sb-basic");
        StringBuffer buf = new StringBuffer("abc");
        System.out.println("\"abc\".contentEquals(buf) -> " + "abc".contentEquals(buf));
        buf.append("d");
        System.out.println("append(\"d\") 之后 \"abc\" -> " + "abc".contentEquals(buf));
        System.out.println("此时 \"abcd\" -> " + "abcd".contentEquals(buf));

        section("ce-sb-sync");
        StringBuffer shared = new StringBuffer("abc");
        Thread writer = new Thread(() -> shared.append("d"));
        writer.start();
        try {
            writer.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("子线程 append 之后的 buffer -> " + shared);
        System.out.println("\"abcd\".contentEquals(buf) -> " + "abcd".contentEquals(shared));

        section("m-basic");
        System.out.println("\"abc123\".matches(\"[a-z]+\\d+\") -> " + "abc123".matches("[a-z]+\\d+"));
        System.out.println("\"abc123\".matches(\"\\d+\") -> " + "abc123".matches("\\d+"));
        System.out.println("\"hello\".matches(\"hello\") -> " + "hello".matches("hello"));

        section("m-full-vs-find");
        System.out.println("\"abc123\".matches(\"\\d+\") -> " + "abc123".matches("\\d+"));
        System.out.println("Pattern(\"\\d+\").matcher().find() -> " + Pattern.compile("\\d+").matcher("abc123").find());
        System.out.println("Pattern(\"\\d+\").matcher().matches() -> " + Pattern.compile("\\d+").matcher("abc123").matches());
        System.out.println("\"abc\".matches(\"b\") -> " + "abc".matches("b"));
        System.out.println("Pattern(\"b\").matcher().find() -> " + Pattern.compile("b").matcher("abc").find());

        section("m-syntax");
        try {
            "abc".matches("[a-");
        } catch (PatternSyntaxException e) {
            System.out.println("非法正则 -> " + e.getClass().getSimpleName());
            System.out.println("getPattern() -> " + e.getPattern());
            System.out.println("getIndex() -> " + e.getIndex());
        }

        section("rm-basic");
        String s = "Hello, World";
        System.out.println("s.regionMatches(7, \"World\", 0, 5) -> " + s.regionMatches(7, "World", 0, 5));
        System.out.println("s.regionMatches(0, \"hello\", 0, 5) -> " + s.regionMatches(0, "hello", 0, 5));
        System.out.println("s.regionMatches(1, \"ello!\", 0, 4) -> " + s.regionMatches(1, "ello!", 0, 4));

        section("rm-range");
        System.out.println("\"Hello\".regionMatches(0, \"Hello\", 0, 10) -> " + "Hello".regionMatches(0, "Hello", 0, 10));
        System.out.println("\"Hello\".regionMatches(0, \"Hi\", 0, 5) -> " + "Hello".regionMatches(0, "Hi", 0, 5));
        System.out.println("\"Hello\".regionMatches(0, \"Hello\", 0, 5) -> " + "Hello".regionMatches(0, "Hello", 0, 5));
        System.out.println("\"Hello\".regionMatches(0, \"Hello\", 0, 0) -> " + "Hello".regionMatches(0, "Hello", 0, 0));
        System.out.println("\"Hello\".regionMatches(-1, \"Hello\", 0, 2) -> " + "Hello".regionMatches(-1, "Hello", 0, 2));

        section("rm-vs-substring");
        String s2 = "Hello, World";
        System.out.println("s.regionMatches(0, \"Hello\", 0, 5) -> " + s2.regionMatches(0, "Hello", 0, 5));
        System.out.println("s.startsWith(\"Hello\") -> " + s2.startsWith("Hello"));
        System.out.println("s.regionMatches(7, \"World\", 0, 5) -> " + s2.regionMatches(7, "World", 0, 5));
        System.out.println("s.substring(7).equals(\"World\") -> " + s2.substring(7).equals("World"));

        section("rmi-basic");
        String s3 = "Hello, World";
        System.out.println("(true, 0, \"hello\", 0, 5) -> " + s3.regionMatches(true, 0, "hello", 0, 5));
        System.out.println("(0, \"hello\", 0, 5) -> " + s3.regionMatches(0, "hello", 0, 5));
        System.out.println("(true, 7, \"WORLD\", 0, 5) -> " + s3.regionMatches(true, 7, "WORLD", 0, 5));
        System.out.println("(true, 7, \"WORLD\", 0, 4) -> " + s3.regionMatches(true, 7, "WORLD", 0, 4));

        section("rmi-range");
        System.out.println("\"Hello\".regionMatches(true, 0, \"Hello\", 0, 10) -> " + "Hello".regionMatches(true, 0, "Hello", 0, 10));
        System.out.println("\"Hello\".regionMatches(true, 4, \"Hello\", 0, 5) -> " + "Hello".regionMatches(true, 4, "Hello", 0, 5));
        System.out.println("\"Hello\".regionMatches(true, 0, \"Hello\", 0, 0) -> " + "Hello".regionMatches(true, 0, "Hello", 0, 0));

        section("rmi-turkish");
        Locale tr3 = new Locale("tr");
        System.out.println("\"I\".regionMatches(true, 0, \"i\", 0, 1) -> " + "I".regionMatches(true, 0, "i", 0, 1));
        System.out.println("土耳其语 \"I\".toLowerCase(tr3) 的码点 -> U+" + Integer.toHexString("I".toLowerCase(tr3).charAt(0)));
        System.out.println("\"I\".toLowerCase(tr3).equals(\"i\".toLowerCase(tr3)) -> " + "I".toLowerCase(tr3).equals("i".toLowerCase(tr3)));

        section("intern-basic");
        String lit1 = "hello";
        String lit2 = "hello";
        String made = new String("hello");
        System.out.println("字面量 == 字面量 -> " + (lit1 == lit2));
        System.out.println("new String == 字面量 -> " + (made == lit1));
        System.out.println("made.intern() == 字面量 -> " + (made.intern() == lit1));

        section("intern-computed");
        String head = "hel";
        String runtime = head + "lo";
        String folded = "hel" + "lo";
        System.out.println("运行时拼接 == 字面量 -> " + (runtime == "hello"));
        System.out.println("编译期常量折叠 == 字面量 -> " + (folded == "hello"));
        System.out.println("runtime.intern() == 字面量 -> " + (runtime.intern() == "hello"));

        section("intern-identity");
        String x = new String("dup").intern();
        String y = new String("dup").intern();
        System.out.println("两次 intern 是同一对象 -> " + (x == y));
        System.out.println("x 就是池里的那个 -> " + (x == "dup"));
        System.out.println("new 出来的对象不在池里 -> " + (new String("dup") == "dup"));
    }
}
