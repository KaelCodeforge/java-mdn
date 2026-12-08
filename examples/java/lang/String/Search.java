public class Search {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("contains-basic");
        String s = "hello world";
        System.out.println("s.contains(\"world\")  -> " + s.contains("world"));
        System.out.println("s.contains(\"World\")  -> " + s.contains("World"));
        System.out.println("s.contains(\"\")       -> " + s.contains(""));
        System.out.println("s.contains(\"hello world!\") -> " + s.contains("hello world!"));
        System.out.println("s.contains(new StringBuilder(\"lo w\")) -> " + s.contains(new StringBuilder("lo w")));
        System.out.println("等价写法 s.indexOf(\"world\") >= 0 -> " + (s.indexOf("world") >= 0));

        section("contains-null");
        String s2 = "hello";
        try {
            s2.contains(null);
        } catch (NullPointerException e) {
            System.out.println("s2.contains(null) -> NullPointerException");
        }
        System.out.println("s2.contains(\"\")  -> " + s2.contains(""));

        section("startsWith-basic");
        String url = "https://example.com/docs";
        System.out.println("url.startsWith(\"https://\") -> " + url.startsWith("https://"));
        System.out.println("url.startsWith(\"http://\")  -> " + url.startsWith("http://"));
        System.out.println("url.startsWith(url)        -> " + url.startsWith(url));
        System.out.println("url.startsWith(\"\")        -> " + url.startsWith(""));
        System.out.println("\"docs\".startsWith(url)     -> " + "docs".startsWith(url));
        try {
            url.startsWith(null);
        } catch (NullPointerException e) {
            System.out.println("url.startsWith(null)       -> NullPointerException");
        }

        section("startsWith-toffset");
        String s3 = "hello world";
        System.out.println("s3.substring(6)              -> [" + s3.substring(6) + "]");
        System.out.println("s3.startsWith(\"world\", 6)   -> " + s3.startsWith("world", 6));
        System.out.println("s3.startsWith(\"wor\", 6)     -> " + s3.startsWith("wor", 6));
        System.out.println("s3.startsWith(\"hello\", 0)   -> " + s3.startsWith("hello", 0));
        System.out.println("s3.startsWith(\"world\", 5)   -> " + s3.startsWith("world", 5));
        System.out.println("s3.startsWith(\"world\", 7)   -> " + s3.startsWith("world", 7));

        section("startsWith-toffset-edge");
        String s4 = "abc";
        System.out.println("abc.startsWith(\"ab\", -1)   -> " + s4.startsWith("ab", -1));
        System.out.println("abc.startsWith(\"abc\", 1)   -> " + s4.startsWith("abc", 1));
        System.out.println("abc.startsWith(\"\", 3)      -> " + s4.startsWith("", 3));
        System.out.println("abc.startsWith(\"\", 4)      -> " + s4.startsWith("", 4));
        System.out.println("abc.startsWith(\"abc\", 100) -> " + s4.startsWith("abc", 100));

        section("endsWith-basic");
        String file = "report.final.pdf";
        System.out.println("file.endsWith(\".pdf\")   -> " + file.endsWith(".pdf"));
        System.out.println("file.endsWith(\".docx\")  -> " + file.endsWith(".docx"));
        System.out.println("file.endsWith(\"report\") -> " + file.endsWith("report"));
        System.out.println("file.endsWith(\"\")       -> " + file.endsWith(""));
        System.out.println("file.endsWith(file)     -> " + file.endsWith(file));

        section("endsWith-vs-startswith");
        String s5 = "hello world";
        String suffix = "world";
        int offset = s5.length() - suffix.length();
        System.out.println("s5.endsWith(\"world\")            -> " + s5.endsWith(suffix));
        System.out.println("s5.startsWith(\"world\", " + offset + ")        -> " + s5.startsWith(suffix, offset));
        System.out.println("s5.startsWith(\"world\")          -> " + s5.startsWith(suffix));
        System.out.println("\"abc\".endsWith(\"abcd\")         -> " + "abc".endsWith("abcd"));
        System.out.println("\"abc\".startsWith(\"abcd\")       -> " + "abc".startsWith("abcd"));

        section("indexOf-char");
        String s6 = "banana";
        System.out.println("banana.indexOf('a') -> " + s6.indexOf('a'));
        System.out.println("banana.indexOf('n') -> " + s6.indexOf('n'));
        System.out.println("banana.indexOf('z') -> " + s6.indexOf('z'));
        System.out.println("banana.indexOf('A') -> " + s6.indexOf('A'));
        System.out.println("banana.indexOf(-1)  -> " + s6.indexOf(-1));
        System.out.println("\"\".indexOf('a')     -> " + "".indexOf('a'));

        section("indexOf-supplementary");
        String s7 = "a\uD83D\uDE00b";
        System.out.println("s7 由 a + 代理对(U+1F600) + b 组成，length() -> " + s7.length());
        System.out.println("s7.indexOf(0x1F600) -> " + s7.indexOf(0x1F600));
        System.out.println("s7.indexOf(0xD83D)  -> " + s7.indexOf(0xD83D));
        System.out.println("s7.indexOf(0xDE00)  -> " + s7.indexOf(0xDE00));
        System.out.println("s7.indexOf(0x1F600, 2) -> " + s7.indexOf(0x1F600, 2));
        System.out.println("s7.indexOf(0xDE00, 2)  -> " + s7.indexOf(0xDE00, 2));

        section("indexOf-char-from");
        String s8 = "banana";
        System.out.println("banana.indexOf('a', 0)  -> " + s8.indexOf('a', 0));
        System.out.println("banana.indexOf('a', 2)  -> " + s8.indexOf('a', 2));
        System.out.println("banana.indexOf('a', 5)  -> " + s8.indexOf('a', 5));
        System.out.println("banana.indexOf('a', 6)  -> " + s8.indexOf('a', 6));
        System.out.println("banana.indexOf('a', -3) -> " + s8.indexOf('a', -3));
        System.out.println("banana.indexOf('a', 99) -> " + s8.indexOf('a', 99));

        section("indexOf-char-from-supplementary");
        String s9 = "a\uD83D\uDE00b";
        System.out.println("s9.length() -> " + s9.length());
        System.out.println("s9.indexOf(0x1F600, 0) -> " + s9.indexOf(0x1F600, 0));
        System.out.println("s9.indexOf(0x1F600, 1) -> " + s9.indexOf(0x1F600, 1));
        System.out.println("s9.indexOf(0x1F600, 2) -> " + s9.indexOf(0x1F600, 2));
        System.out.println("s9.indexOf(0xDE00, 2)  -> " + s9.indexOf(0xDE00, 2));

        section("indexOf-string");
        String log = "GET /index.html 200 OK";
        System.out.println("log.indexOf(\"/index\")     -> " + log.indexOf("/index"));
        System.out.println("log.indexOf(\"POST\")       -> " + log.indexOf("POST"));
        System.out.println("log.indexOf(\"OK\")         -> " + log.indexOf("OK"));
        System.out.println("log.indexOf(\"\")           -> " + log.indexOf(""));
        System.out.println("log.indexOf(log + log)   -> " + log.indexOf(log + log));
        System.out.println("\"\u4f60\u597d\u4e16\u754c\".indexOf(\"\u4e16\u754c\") -> " + "你好世界".indexOf("世界"));

        section("indexOf-no-regex");
        String price = "price: $42.5";
        System.out.println("price.indexOf(\"$\")    -> " + price.indexOf("$"));
        System.out.println("price.indexOf(正则 \"\\d+\") -> " + price.indexOf("\\d+"));
        System.out.println("price.indexOf(\"42.5\")  -> " + price.indexOf("42.5"));
        System.out.println("\"axb\".indexOf(\"a.b\") -> " + "axb".indexOf("a.b"));
        System.out.println("\"axb\".matches(\"a.b\") -> " + "axb".matches("a.b"));

        section("indexOf-string-from");
        String s10 = "ababab";
        System.out.println("ababab.indexOf(\"ab\", 0)  -> " + s10.indexOf("ab", 0));
        System.out.println("ababab.indexOf(\"ab\", 1)  -> " + s10.indexOf("ab", 1));
        System.out.println("ababab.indexOf(\"ab\", 3)  -> " + s10.indexOf("ab", 3));
        System.out.println("ababab.indexOf(\"ab\", 4)  -> " + s10.indexOf("ab", 4));
        System.out.println("ababab.indexOf(\"ab\", 6)  -> " + s10.indexOf("ab", 6));
        System.out.println("ababab.indexOf(\"ab\", -2) -> " + s10.indexOf("ab", -2));

        section("indexOf-string-from-empty");
        String s11 = "abc";
        System.out.println("abc.indexOf(\"\", 0)   -> " + s11.indexOf("", 0));
        System.out.println("abc.indexOf(\"\", 2)   -> " + s11.indexOf("", 2));
        System.out.println("abc.indexOf(\"\", 3)   -> " + s11.indexOf("", 3));
        System.out.println("abc.indexOf(\"\", 10)  -> " + s11.indexOf("", 10));
        System.out.println("abc.indexOf(\"\", -4)  -> " + s11.indexOf("", -4));
        System.out.println("abc.indexOf(\"c\", 10) -> " + s11.indexOf("c", 10));

        section("lastIndexOf-char");
        String s12 = "banana";
        System.out.println("banana.indexOf('a')     -> " + s12.indexOf('a'));
        System.out.println("banana.lastIndexOf('a') -> " + s12.lastIndexOf('a'));
        System.out.println("banana.lastIndexOf('n') -> " + s12.lastIndexOf('n'));
        System.out.println("banana.lastIndexOf('z') -> " + s12.lastIndexOf('z'));
        System.out.println("\"\".lastIndexOf('a')     -> " + "".lastIndexOf('a'));

        section("lastIndexOf-char-from");
        String s13 = "banana";
        System.out.println("banana.lastIndexOf('a', 5)  -> " + s13.lastIndexOf('a', 5));
        System.out.println("banana.lastIndexOf('a', 4)  -> " + s13.lastIndexOf('a', 4));
        System.out.println("banana.lastIndexOf('a', 1)  -> " + s13.lastIndexOf('a', 1));
        System.out.println("banana.lastIndexOf('a', 0)  -> " + s13.lastIndexOf('a', 0));
        System.out.println("banana.lastIndexOf('a', -1) -> " + s13.lastIndexOf('a', -1));

        section("lastIndexOf-char-from-edge");
        String s14 = "banana";
        System.out.println("banana.lastIndexOf('a', 99) -> " + s14.lastIndexOf('a', 99));
        System.out.println("banana.lastIndexOf('a', 6)  -> " + s14.lastIndexOf('a', 6));
        System.out.println("banana.lastIndexOf('b', 0)  -> " + s14.lastIndexOf('b', 0));
        String s15 = "a\uD83D\uDE00b";
        System.out.println("s15.length() -> " + s15.length());
        System.out.println("s15.lastIndexOf(0x1F600)    -> " + s15.lastIndexOf(0x1F600));
        System.out.println("s15.lastIndexOf(0x1F600, 0) -> " + s15.lastIndexOf(0x1F600, 0));
        System.out.println("s15.lastIndexOf(0x1F600, 2) -> " + s15.lastIndexOf(0x1F600, 2));

        section("lastIndexOf-string");
        String path = "/usr/local/bin/java";
        System.out.println("path.indexOf(\"/\")        -> " + path.indexOf("/"));
        System.out.println("path.lastIndexOf(\"/\")    -> " + path.lastIndexOf("/"));
        System.out.println("path.lastIndexOf(\"java\") -> " + path.lastIndexOf("java"));
        System.out.println("path.lastIndexOf(\"bin\")  -> " + path.lastIndexOf("bin"));
        System.out.println("path.lastIndexOf(\".\")    -> " + path.lastIndexOf("."));
        System.out.println("path.lastIndexOf(\"java\") + 4 == path.length() -> " + (path.lastIndexOf("java") + 4 == path.length()));

        section("lastIndexOf-empty");
        String s16 = "abc";
        System.out.println("abc.lastIndexOf(\"\")     -> " + s16.lastIndexOf(""));
        System.out.println("abc.lastIndexOf(\"\", 0)  -> " + s16.lastIndexOf("", 0));
        System.out.println("abc.lastIndexOf(\"\", 1)  -> " + s16.lastIndexOf("", 1));
        System.out.println("abc.lastIndexOf(\"\", 99) -> " + s16.lastIndexOf("", 99));
        System.out.println("abc.lastIndexOf(\"\", -1) -> " + s16.lastIndexOf("", -1));

        section("lastIndexOf-string-from");
        String s17 = "ababab";
        System.out.println("ababab.lastIndexOf(\"ab\")    -> " + s17.lastIndexOf("ab"));
        System.out.println("ababab.lastIndexOf(\"ab\", 4) -> " + s17.lastIndexOf("ab", 4));
        System.out.println("ababab.lastIndexOf(\"ab\", 3) -> " + s17.lastIndexOf("ab", 3));
        System.out.println("ababab.lastIndexOf(\"ab\", 2) -> " + s17.lastIndexOf("ab", 2));
        System.out.println("ababab.lastIndexOf(\"ab\", 1) -> " + s17.lastIndexOf("ab", 1));
        System.out.println("ababab.lastIndexOf(\"ab\", 0) -> " + s17.lastIndexOf("ab", 0));

        section("lastIndexOf-string-from-edge");
        String s18 = "ababab";
        System.out.println("ababab.lastIndexOf(\"ba\", 1)  -> " + s18.lastIndexOf("ba", 1));
        System.out.println("ababab.indexOf(\"ba\", 1)      -> " + s18.indexOf("ba", 1));
        System.out.println("ababab.lastIndexOf(\"ab\", 99) -> " + s18.lastIndexOf("ab", 99));
        System.out.println("ababab.lastIndexOf(\"ab\", -1) -> " + s18.lastIndexOf("ab", -1));
        System.out.println("ababab.lastIndexOf(\"abc\")     -> " + s18.lastIndexOf("abc"));
        System.out.println("ababab.lastIndexOf(\"\", 3)     -> " + s18.lastIndexOf("", 3));
    }
}
