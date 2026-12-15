// @require-jdk 21
import java.lang.invoke.MethodHandles;
import java.util.Arrays;
import java.util.IllegalFormatConversionException;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class NewTextApi {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("lines-basic");
        String s = "a\nb\r\nc\rd";
        System.out.println("原串 length = " + s.length());
        System.out.println("行数 = " + s.lines().count());
        System.out.println("各行 = " + s.lines().map(line -> "[" + line + "]").collect(Collectors.joining("")));
        System.out.println("首行 = " + s.lines().findFirst().orElse(""));

        section("lines-vs-split");
        String tail = "a\n";
        System.out.println("lines()      -> " + Arrays.toString(tail.lines().toArray()));
        System.out.println("split(\"\\\\R\") -> " + Arrays.toString(tail.split("\\R")));
        String u2028 = "a\u2028b";
        System.out.println("U+2028 时 lines() 行数     -> " + u2028.lines().count());
        System.out.println("U+2028 时 split(\"\\\\R\") 段数 -> " + u2028.split("\\R").length);

        section("lines-edge");
        System.out.println("\"\" 的行数     -> " + "".lines().count());
        System.out.println("\"\\n\" 的行数   -> " + "\n".lines().count());
        System.out.println("\"a\\n\\n\" 拆出  -> " + "a\n\n".lines().map(l -> "\"" + l + "\"").collect(Collectors.joining(", ")));
        Stream<String> once = "x\ny\nz".lines();
        System.out.println("先算 count -> " + once.count());
        String reuse;
        try {
            reuse = once.findFirst().orElse("");
        } catch (IllegalStateException e) {
            reuse = "IllegalStateException";
        }
        System.out.println("同一个流再用一次 -> " + reuse);

        section("repeat-basic");
        System.out.println("\"ab\".repeat(3) -> " + "ab".repeat(3));
        System.out.println("\"ab\".repeat(0) -> [" + "ab".repeat(0) + "] 长度 " + "ab".repeat(0).length());
        System.out.println("\"\".repeat(5)   -> [" + "".repeat(5) + "] 长度 " + "".repeat(5).length());
        System.out.println("\"ab\".repeat(1) -> " + "ab".repeat(1));
        System.out.println("repeat(2) 的 length -> " + "ab".repeat(2).length());

        section("repeat-negative");
        String boom;
        try {
            boom = "ab".repeat(-1);
        } catch (IllegalArgumentException e) {
            boom = e.getClass().getSimpleName() + ": " + e.getMessage();
        }
        System.out.println("repeat(-1) -> " + boom);
        System.out.println("只有 0 才是空串 -> [" + "ab".repeat(0) + "]");

        section("indent-positive");
        String block = "Hello\n  World\n\n  Last";
        System.out.println("原串      -> " + block.replace(" ", "·").replace("\n", "\\n"));
        System.out.println("indent(2) -> " + block.indent(2).replace(" ", "·").replace("\n", "\\n"));
        System.out.println("长度 " + block.length() + " -> " + block.indent(2).length());
        System.out.println("末尾补了换行 -> " + block.indent(2).endsWith("\n"));

        section("indent-negative");
        String block2 = "Hello\n  World\n    Last";
        System.out.println("indent(-1) -> " + block2.indent(-1).replace(" ", "·").replace("\n", "\\n"));
        System.out.println("indent(-2) -> " + block2.indent(-2).replace(" ", "·").replace("\n", "\\n"));
        System.out.println("indent(-9) -> " + block2.indent(-9).replace(" ", "·").replace("\n", "\\n"));
        String tabbed = "\t\tabc";
        System.out.println("tab 只算 1 个 -> [" + tabbed.indent(-1).replace("\t", "\\t").replace("\n", "\\n") + "]");

        section("indent-zero");
        String mixed = "a\r\nb\rc";
        System.out.println("indent(0) -> " + mixed.indent(0).replace("\r", "\\r").replace("\n", "\\n"));
        String lead = "  x";
        System.out.println("前导空格保留 -> [" + lead.indent(0).replace(" ", "·").replace("\n", "\\n") + "]");
        System.out.println("空字符串长度 -> " + "".indent(2).length());
        System.out.println("空行也补空格 -> [" + "a\n\nb".indent(1).replace(" ", "·").replace("\n", "\\n") + "]");

        section("stripIndent-basic");
        String ragged = "    Hello\n      World\n    !";
        System.out.println("原串          -> " + ragged.replace(" ", "·").replace("\n", "\\n"));
        System.out.println("stripIndent() -> " + ragged.stripIndent().replace(" ", "·").replace("\n", "\\n"));
        String uneven = "   a\n b";
        System.out.println("缩进不齐取最小 -> [" + uneven.stripIndent().replace(" ", "·").replace("\n", "\\n") + "]");

        section("stripIndent-trailing-newline");
        String withNl = "    Hello\n    World\n";
        System.out.println("以 \\n 结尾   -> " + withNl.stripIndent().replace(" ", "·").replace("\n", "\\n"));
        String noNl = "    Hello\n    World";
        System.out.println("不以 \\n 结尾 -> " + noNl.stripIndent().replace(" ", "·").replace("\n", "\\n"));
        System.out.println("两者结果不同 -> " + withNl.stripIndent().equals(noNl.stripIndent()));

        section("stripIndent-vs-indent");
        String padded = "   a   \n   b";
        System.out.println("stripIndent() -> [" + padded.stripIndent().replace(" ", "·").replace("\n", "\\n") + "]");
        System.out.println("indent(-3)    -> [" + padded.indent(-3).replace(" ", "·").replace("\n", "\\n") + "]");
        System.out.println("长度 " + padded.stripIndent().length() + " vs " + padded.indent(-3).length());
        System.out.println("内容相等吗 -> " + padded.stripIndent().equals(padded.indent(-3)));

        section("translateEscapes-basic");
        String[] raws = {"\\n", "\\t", "\\'", "\\\"", "\\\\", "\\b", "\\f", "\\r", "\\s"};
        StringBuilder points = new StringBuilder();
        for (String raw : raws) {
            points.append(raw).append('=').append((int) raw.translateEscapes().charAt(0)).append(' ');
        }
        System.out.println("九个转义各自长度 1，码点 " + points.toString().trim());
        String text = "第 1 行\\n第 2 行".translateEscapes();
        System.out.println("含真实换行 -> " + text.contains("\n") + "，行数 " + text.lines().count());

        section("translateEscapes-octal");
        System.out.println("\\101\\102 -> " + "\\101\\102".translateEscapes());
        String ctl = "\\0\\1\\7".translateEscapes();
        System.out.println("\\0\\1\\7 长度 " + ctl.length() + "，码点 " + (int) ctl.charAt(0) + "/" + (int) ctl.charAt(1) + "/" + (int) ctl.charAt(2));
        String over = "\\400".translateEscapes();
        System.out.println("\\400 长度 " + over.length() + "，码点 " + (int) over.charAt(0) + "/" + (int) over.charAt(1));

        section("translateEscapes-invalid");
        String q;
        try {
            q = "\\q".translateEscapes();
        } catch (IllegalArgumentException e) {
            q = e.getClass().getSimpleName() + ": " + e.getMessage();
        }
        System.out.println("\\q -> " + q);
        try {
            q = "\\u0041".translateEscapes();
        } catch (IllegalArgumentException e) {
            q = e.getClass().getSimpleName() + ": " + e.getMessage();
        }
        System.out.println("\\u0041 -> " + q);

        section("formatted-basic");
        String tpl = "%s 有 %d 个";
        System.out.println(tpl.formatted("abc", 3));
        System.out.println("%-6s| 左对齐".formatted("abc"));
        System.out.println("%05.2f 也能用 -> " + "%05.2f".formatted(3.14159));
        System.out.println("没有占位符也能调".formatted());

        section("formatted-vs-format");
        String template = "%s-%d";
        System.out.println("formatted -> " + template.formatted("x", 7));
        System.out.println("format    -> " + String.format(template, "x", 7));
        System.out.println("两者相等  -> " + template.formatted("x", 7).equals(String.format(template, "x", 7)));
        try {
            "%d".formatted("x");
        } catch (IllegalFormatConversionException e) {
            System.out.println("%d 收到 String -> IllegalFormatConversionException");
        }

        section("transform-basic");
        String raw = "  hi  ";
        System.out.println("transform(String::strip) -> [" + raw.transform(String::strip) + "]");
        System.out.println("链式加后缀               -> " + raw.transform(String::strip).transform(s2 -> s2 + "!"));
        try {
            raw.transform(null);
        } catch (NullPointerException e) {
            System.out.println("函数为 null -> NullPointerException");
        }

        section("transform-generic");
        Integer len = "hello".transform(String::length);
        System.out.println("String::length -> " + len + "，类型 " + len.getClass().getSimpleName());
        String upper = "abc".transform(s2 -> s2.toUpperCase() + s2.length());
        System.out.println("lambda 结果    -> " + upper);
        System.out.println("直接调用       -> " + "abc".toUpperCase() + 3);

        section("describeConstable-basic");
        String literal = "abc";
        System.out.println("describeConstable() -> " + literal.describeConstable());
        System.out.println("isPresent()         -> " + literal.describeConstable().isPresent());
        System.out.println("里面就是同一个对象  -> " + (literal.describeConstable().get() == literal));
        System.out.println("空串也一样          -> " + "".describeConstable());

        section("resolveConstantDesc-basic");
        MethodHandles.Lookup lookup = MethodHandles.lookup();
        String target = "abc";
        String resolved = target.resolveConstantDesc(lookup);
        System.out.println("resolveConstantDesc() -> " + resolved);
        System.out.println("就是它自己            -> " + (resolved == target));
        System.out.println("lookup 传 null 也行   -> " + (target.resolveConstantDesc(null) == target));
        System.out.println("实现了 ConstantDesc   -> " + (target instanceof java.lang.constant.ConstantDesc));

        section("indexOf-int-range");
        String hay = "abcabc";
        System.out.println("indexOf('b', 2, 5) -> " + hay.indexOf('b', 2, 5));
        System.out.println("indexOf('a', 1, 6) -> " + hay.indexOf('a', 1, 6));
        System.out.println("indexOf('c', 0, 2) -> " + hay.indexOf('c', 0, 2) + "，右边界不参与匹配");
        System.out.println("indexOf('c', 0, 3) -> " + hay.indexOf('c', 0, 3));
        System.out.println("indexOf('z', 0, 6) -> " + hay.indexOf('z', 0, 6));
        System.out.println("空区间 3..3        -> " + hay.indexOf('a', 3, 3));
        String emoji = "a\uD83D\uDE00b";
        System.out.println("代理对 [0,2) 与 [0,3) -> " + emoji.indexOf(0x1F600, 0, 2) + " / " + emoji.indexOf(0x1F600, 0, 3));

        section("indexOf-int-range-bounds");
        try {
            "abcabc".indexOf('a', -1, 3);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("beginIndex < 0 -> " + e.getMessage());
        }
        try {
            "abcabc".indexOf('a', 0, 7);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("endIndex 超长  -> " + e.getMessage());
        }

        section("indexOf-String-range");
        String hay3 = "abcabc";
        System.out.println("indexOf(\"abc\", 1, 6) -> " + hay3.indexOf("abc", 1, 6));
        System.out.println("indexOf(\"abc\", 1, 5) -> " + hay3.indexOf("abc", 1, 5) + "，整个子串得放得下");
        System.out.println("indexOf(\"ca\", 0, 3)  -> " + hay3.indexOf("ca", 0, 3));
        System.out.println("indexOf(\"ca\", 0, 4)  -> " + hay3.indexOf("ca", 0, 4));
        System.out.println("空子串                -> " + hay3.indexOf("", 2, 3) + " 和 " + hay3.indexOf("", 6, 6));

        section("indexOf-String-range-bounds");
        String hay4 = "abcabc";
        try {
            hay4.indexOf("a", 0, 7);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("endIndex 超长 -> " + e.getMessage());
        }
        try {
            hay4.indexOf((String) null, 0, 3);
        } catch (NullPointerException e) {
            System.out.println("string 为 null   -> NullPointerException");
        }
        System.out.println("只圈最后一个字符 -> " + hay4.indexOf("c", 5, 6));

        section("splitWithDelimiters-basic");
        String csv = "a,b,c";
        String[] parts = csv.splitWithDelimiters(",", 0);
        StringBuilder shown = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            shown.append(i % 2 == 0 ? "片段[" : "分隔符[").append(parts[i]).append("] ");
        }
        System.out.println("长度 " + parts.length + " 的数组：" + shown.toString().trim());

        section("splitWithDelimiters-limit");
        String[] limit2 = "a,b,c".splitWithDelimiters(",", 2);
        System.out.println("limit=2 -> " + Arrays.stream(limit2).map(x -> "\"" + x + "\"").collect(Collectors.joining(", ")));
        String[] limit1 = "a,b,c".splitWithDelimiters(",", 1);
        System.out.println("limit=1 -> " + Arrays.toString(limit1) + "，长度 " + limit1.length);
        System.out.println("split(2) -> " + Arrays.toString("a,b,c".split(",", 2)));

        section("splitWithDelimiters-edge");
        System.out.println("没有匹配 -> " + Arrays.toString("abc".splitWithDelimiters(",", 0)));
        System.out.println("空串     -> " + Arrays.toString("".splitWithDelimiters(",", 0)));
        String[] words = "a1b22c".splitWithDelimiters("[0-9]+", 0);
        System.out.println("变长分隔 -> " + Arrays.stream(words).map(x -> "\"" + x + "\"").collect(Collectors.joining(", ")));
        String[] trim0 = "a,b,,".splitWithDelimiters(",", 0);
        System.out.println("尾部空片段 limit=0  -> 长度 " + trim0.length + "，末位 \"" + trim0[trim0.length - 1] + "\"");
        System.out.println("尾部空片段 limit=-1 -> 长度 " + "a,b,,".splitWithDelimiters(",", -1).length);
        try {
            "a,b".splitWithDelimiters("[", 0);
        } catch (java.util.regex.PatternSyntaxException e) {
            System.out.println("正则非法 -> PatternSyntaxException");
        }
    }
}
