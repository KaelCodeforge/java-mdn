import java.util.Arrays;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class SliceReplace {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("substring-basic");
        String s = "hello";
        System.out.println("s.substring(2)      -> " + s.substring(2));
        System.out.println("s.substring(5)      -> [" + s.substring(5) + "] 长度 " + s.substring(5).length());
        System.out.println("s.substring(0) == s -> " + (s.substring(0) == s));
        System.out.println("s                  -> " + s);

        section("substring-bounds");
        String t = "hello";
        try {
            t.substring(6);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("substring(6)  -> " + e.getClass().getSimpleName());
        }
        try {
            t.substring(-1);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("substring(-1) -> " + e.getClass().getSimpleName());
        }
        System.out.println("\"\".substring(0) -> 长度 " + "".substring(0).length());

        section("substring-equivalent");
        String z = "hello";
        String tailByOneArg = z.substring(2);
        String tailByTwoArgs = z.substring(2, z.length());
        System.out.println("substring(2)           -> " + tailByOneArg);
        System.out.println("substring(2, length()) -> " + tailByTwoArgs);
        System.out.println("内容相同 -> " + tailByOneArg.equals(tailByTwoArgs));
        System.out.println("但是两个对象 -> " + (tailByOneArg == tailByTwoArgs));
        System.out.println("空区间 [2, 2) -> [" + z.substring(2, 2) + "]");

        section("substring2-basic");
        String u = "hello";
        System.out.println("u.substring(1, 3) -> " + u.substring(1, 3) + "（含 1 不含 3）");
        System.out.println("u.charAt(1) + u.charAt(2) -> " + u.charAt(1) + u.charAt(2));
        System.out.println("u.substring(2, 2) -> [" + u.substring(2, 2) + "]");
        System.out.println("u.substring(0, 5) == u -> " + (u.substring(0, 5) == u));

        section("substring2-bounds");
        String v = "hello";
        try {
            v.substring(2, 1);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("substring(2, 1) -> " + e.getClass().getSimpleName());
        }
        try {
            v.substring(1, 6);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("substring(1, 6) -> " + e.getClass().getSimpleName());
        }

        section("substring2-surrogate");
        String emoji = "A\uD83D\uDE00B";
        System.out.println("emoji.length() -> " + emoji.length());
        System.out.println("substring(1, 3).length() -> " + emoji.substring(1, 3).length());
        System.out.println("substring(1, 2).length() -> " + emoji.substring(1, 2).length());
        System.out.println("substring(1, 2) 落单的码元 -> " + (int) emoji.substring(1, 2).charAt(0));

        section("subsequence-basic");
        String w = "hello";
        CharSequence cs = w.subSequence(1, 3);
        System.out.println("cs -> " + cs);
        System.out.println("cs.getClass().getName() -> " + cs.getClass().getName());
        System.out.println("cs.equals(w.substring(1, 3)) -> " + cs.equals(w.substring(1, 3)));
        System.out.println("w.subSequence(0, 5) == w -> " + (w.subSequence(0, 5) == w));

        section("subsequence-bounds");
        String y = "hello";
        CharSequence sub = y.subSequence(1, 3);
        System.out.println("sub.length() -> " + sub.length());
        System.out.println("sub.charAt(0) -> " + sub.charAt(0));
        try {
            y.subSequence(1, 9);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("subSequence(1, 9) -> " + e.getClass().getSimpleName());
        }

        section("concat-basic");
        String a = "ab";
        String b = "cd";
        System.out.println("a.concat(b) -> " + a.concat(b));
        System.out.println("a.concat(b) == (a + b) -> " + (a.concat(b) == (a + b)));
        System.out.println("a.concat(b).equals(a + b) -> " + a.concat(b).equals(a + b));
        System.out.println("a.concat(\"\") == a -> " + (a.concat("") == a));
        System.out.println("a -> " + a + "（原字符串不变）");

        section("concat-null");
        String p = "ab";
        try {
            p.concat(null);
        } catch (NullPointerException e) {
            System.out.println("p.concat(null) -> NullPointerException");
        }
        System.out.println("p + null -> " + (p + null));
        System.out.println("p.concat(new StringBuilder(\"cd\").toString()) -> " + p.concat(new StringBuilder("cd").toString()));

        section("replace-char-basic");
        String banana = "banana";
        System.out.println("banana.replace('a', 'o')       -> " + banana.replace('a', 'o'));
        System.out.println("banana.replace(\"a\", \"o\")       -> " + banana.replace("a", "o"));
        System.out.println("\"v1.2.3\".replace('.', '-')   -> " + "v1.2.3".replace('.', '-'));
        System.out.println("banana                         -> " + banana);

        section("replace-char-same");
        String h = "hello";
        System.out.println("h.replace('x', 'y') == h -> " + (h.replace('x', 'y') == h));
        System.out.println("h.replace('l', 'l') == h -> " + (h.replace('l', 'l') == h));
        System.out.println("\"Hello\".replace('h', 'H') -> " + "Hello".replace('h', 'H') + "（区分大小写）");
        System.out.println("\"a+b\".replace('+', '-')   -> " + "a+b".replace('+', '-'));

        section("replace-char-surrogate");
        String smile = "A\uD83D\uDE00B";
        String half = smile.replace('\uD83D', 'X');
        System.out.println("smile.length() -> " + smile.length() + "（emoji 占两个 char）");
        System.out.println("换掉高位 \\uD83D 之后，length() -> " + half.length() + "，第 2 个码元 -> " + half.charAt(1));
        System.out.println("另一半成了孤立码元 -> " + (int) half.charAt(2));
        System.out.println("整段删掉要改用字符串版 -> [" + smile.replace("\uD83D\uDE00", "") + "]");

        section("replace-seq-literal");
        String path = "a.b.c";
        System.out.println("path.replace(\".\", \"-\")      -> " + path.replace(".", "-"));
        System.out.println("path.replace(\"\\\\.\", \"-\")    -> " + path.replace("\\.", "-"));
        System.out.println("path.replaceAll(\"\\\\.\", \"-\") -> " + path.replaceAll("\\.", "-"));
        System.out.println("\"a+b\".replace(\"+\", \"-\")    -> " + "a+b".replace("+", "-"));

        section("replace-seq-dollar");
        System.out.println("\"a.b\".replace(\".\", \"$\")    -> " + "a.b".replace(".", "$"));
        System.out.println("\"a1b\".replace(\"1\", \"$1\")   -> " + "a1b".replace("1", "$1"));
        System.out.println("\"a.b\".replace(\".\", \"\\\\\")   -> [" + "a.b".replace(".", "\\") + "]");
        System.out.println("\"a1b\".replaceAll(\"(1)\", \"[$1]\") -> " + "a1b".replaceAll("(1)", "[$1]"));

        section("replace-seq-empty");
        System.out.println("\"abc\".replace(\"\", \"-\")  -> " + "abc".replace("", "-"));
        System.out.println("\"aaa\".replace(\"aa\", \"b\") -> " + "aaa".replace("aa", "b"));
        String nomatch = new String("hello");
        System.out.println("无匹配时返回同一对象 -> " + (nomatch.replace("zz", "y") == nomatch));

        section("replace-all-escape");
        String dot = "a.b.c";
        System.out.println("dot.replaceAll(\".\", \"-\")   -> " + dot.replaceAll(".", "-"));
        System.out.println("dot.replaceAll(\"\\\\.\", \"-\") -> " + dot.replaceAll("\\.", "-"));
        System.out.println("\"a1b22c\".replaceAll(\"\\\\d+\", \"#\") -> " + "a1b22c".replaceAll("\\d+", "#"));

        section("replace-all-groups");
        String date = "2024-05-06";
        System.out.println("$3/$2/$1 -> " + date.replaceAll("(\\d{4})-(\\d{2})-(\\d{2})", "$3/$2/$1"));
        System.out.println("\\1      -> [" + date.replaceAll("(\\d{4})-(\\d{2})-(\\d{2})", "\\1") + "]");
        System.out.println("\"a1b\".replaceAll(\"\\\\d\", \"\\\\$\") -> [" + "a1b".replaceAll("\\d", "\\$") + "]");

        section("replace-all-empty");
        System.out.println("\"abc\".replaceAll(\"x*\", \"-\")   -> " + "abc".replaceAll("x*", "-"));
        System.out.println("\"a  b\".replaceAll(\"\\\\s+\", \"_\") -> " + "a  b".replaceAll("\\s+", "_"));
        try {
            "a(b".replaceAll("(", "x");
        } catch (PatternSyntaxException e) {
            System.out.println("坏正则 \"(\" -> " + e.getClass().getSimpleName());
        }
        try {
            "abc".replaceAll("b", "$");
        } catch (IllegalArgumentException e) {
            System.out.println("替换串 \"$\" -> " + e.getMessage());
        }

        section("replace-first-basic");
        System.out.println("\"a1b2c3\".replaceFirst(\"\\\\d\", \"#\") -> " + "a1b2c3".replaceFirst("\\d", "#"));
        System.out.println("\"aaa\".replaceFirst(\"a\", \"b\") -> " + "aaa".replaceFirst("a", "b"));
        System.out.println("\"a.b.c\".replaceFirst(\"\\\\.\", \"-\") -> " + "a.b.c".replaceFirst("\\.", "-"));
        System.out.println("同参数 replaceAll -> " + "a.b.c".replaceAll("\\.", "-"));

        section("replace-first-empty");
        System.out.println("插入开头 -> [" + "hello".replaceFirst("^", "#") + "]");
        System.out.println("空匹配 replaceFirst -> [" + "abc".replaceFirst("x*", "-") + "]");
        System.out.println("空匹配 replaceAll   -> [" + "abc".replaceAll("x*", "-") + "]");
        try {
            "abc".replaceFirst("(a)", "$2");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("引用不存在的组 -> " + e.getClass().getSimpleName());
        }

        section("split-basic");
        String csv = "a,b,,";
        System.out.println("csv.split(\",\") 长度 -> " + csv.split(",").length);
        System.out.println("csv.split(\",\") 内容 -> " + Arrays.toString(csv.split(",")));
        System.out.println("\",a,b\".split(\",\") -> " + Arrays.toString(",a,b".split(",")));
        System.out.println("\"\".split(\",\") -> 长度 " + "".split(",").length + "，唯一元素是空串");

        section("split-traps");
        System.out.println("\"a.b.c\".split(\".\") 长度 -> " + "a.b.c".split(".").length);
        System.out.println("\"a.b.c\".split(\"\\\\.\") -> " + Arrays.toString("a.b.c".split("\\.")));
        System.out.println("\"a|b|c\".split(\"|\") -> " + Arrays.toString("a|b|c".split("|")));
        System.out.println("\"a|b|c\".split(\"\\\\|\") -> " + Arrays.toString("a|b|c".split("\\|")));
        System.out.println("Pattern.quote(\".\") -> " + Arrays.toString("a.b.c".split(Pattern.quote("."))));

        section("split-limit-positive");
        String s2 = "a,b,c,d";
        System.out.println("limit 1 -> " + Arrays.toString(s2.split(",", 1)));
        System.out.println("limit 2 -> " + Arrays.toString(s2.split(",", 2)));
        System.out.println("limit 3 -> " + Arrays.toString(s2.split(",", 3)));
        System.out.println("limit 9 -> " + Arrays.toString(s2.split(",", 9)));

        section("split-limit-zero-negative");
        String s3 = "a,b,,";
        System.out.println("limit  0 -> " + Arrays.toString(s3.split(",", 0)));
        System.out.println("limit -1 -> " + Arrays.toString(s3.split(",", -1)));
        System.out.println("limit -5 -> " + Arrays.toString(s3.split(",", -5)));
        System.out.println("默认参数 -> " + Arrays.toString(s3.split(",")));

        section("split-limit-empty-parts");
        System.out.println("\",\".split(\",\", -1) 长度 -> " + ",".split(",", -1).length);
        System.out.println("\",\".split(\",\") 长度 -> " + ",".split(",").length);
        System.out.println("\"\".split(\",\", -1) 长度 -> " + "".split(",", -1).length);
        System.out.println("\"a b \".split(\" \", -1) -> " + Arrays.toString("a b ".split(" ", -1)));
    }
}
