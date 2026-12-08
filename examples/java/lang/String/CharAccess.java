public class CharAccess {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("length-basic");
        String ascii = "hello";
        String han = "中文";
        String empty = "";
        System.out.println("\"hello\".length() -> " + ascii.length());
        System.out.println("\"中文\".length()  -> " + han.length());
        System.out.println("\"\".length()      -> " + empty.length());

        section("length-surrogate");
        String emojiOnly = "\uD83D\uDE00";
        String rare = "\uD842\uDFB7野家";
        System.out.println("emoji = " + emojiOnly + "，length() -> " + emojiOnly.length());
        System.out.println("rare  = " + rare + "，length() -> " + rare.length() + "（肉眼 3 个字符）");
        System.out.println("emoji.codePointCount(0, 2) -> " + emojiOnly.codePointCount(0, emojiOnly.length()));
        System.out.println("rare.codePointCount(0, 4)  -> " + rare.codePointCount(0, rare.length()));

        section("isEmpty-basic");
        String e = "";
        String space = " ";
        String zero = "0";
        System.out.println("\"\".isEmpty()  -> " + e.isEmpty());
        System.out.println("\" \".isEmpty() -> " + space.isEmpty());
        System.out.println("\"0\".isEmpty() -> " + zero.isEmpty());
        System.out.println("\"\".length() == 0 -> " + (e.length() == 0) + "（两者等价）");

        section("isEmpty-blank");
        String blank = " \t\n";
        System.out.println("空白串.isEmpty()   -> " + blank.isEmpty());
        System.out.println("空白串.length()    -> " + blank.length());
        System.out.println("trim().isEmpty()   -> " + blank.trim().isEmpty());
        System.out.println("空白串.equals(\"\")  -> " + blank.equals("") + "（也不是空串）");

        section("charAt-basic");
        String s = "hello";
        String zh = "中文";
        System.out.println("s.charAt(0)   -> " + s.charAt(0));
        System.out.println("s.charAt(4)   -> " + s.charAt(4) + "（最后一个，下标 length() - 1）");
        System.out.println("zh.charAt(1)  -> " + zh.charAt(1) + "，int 值 -> " + (int) zh.charAt(1));

        section("charAt-surrogate");
        String surro = "\uD83D\uDE00";
        char hi = surro.charAt(0);
        char lo = surro.charAt(1);
        System.out.println("surro.length() -> " + surro.length());
        System.out.println("charAt(0) -> " + (int) hi + " (U+" + Integer.toHexString(hi).toUpperCase() + ")，高代理");
        System.out.println("charAt(1) -> " + (int) lo + " (U+" + Integer.toHexString(lo).toUpperCase() + ")，低代理");
        System.out.println("两个 char 拼回来 -> " + new String(new char[] {hi, lo}));

        section("charAt-out-of-bounds");
        String str = "hello";
        try {
            str.charAt(-1);
        } catch (StringIndexOutOfBoundsException ex) {
            System.out.println("charAt(-1)        -> " + ex.getClass().getName());
            System.out.println("是 IndexOutOfBoundsException 子类 -> " + (ex instanceof IndexOutOfBoundsException));
        }
        try {
            str.charAt(str.length());
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("charAt(length())  -> " + ex.getClass().getName());
        }

        section("hash-basic");
        System.out.println("\"\".hashCode()      -> " + "".hashCode());
        System.out.println("\"a\".hashCode()     -> " + "a".hashCode());
        System.out.println("\"abc\".hashCode()   -> " + "abc".hashCode());
        System.out.println("\"hello\".hashCode() -> " + "hello".hashCode());
        int manual = ('a' * 31 + 'b') * 31 + 'c';
        System.out.println("按公式手算 \"abc\"  -> " + manual);

        section("hash-contract");
        String a = "hello";
        String b = "hel" + "lo";
        String c = "Hello";
        System.out.println("a.equals(b)  -> " + a.equals(b));
        System.out.println("a.hashCode() -> " + a.hashCode());
        System.out.println("b.hashCode() -> " + b.hashCode());
        System.out.println("c.hashCode() -> " + c.hashCode() + "（大小写不同，哈希也不同）");

        section("hash-31");
        System.out.println("\"Aa\".hashCode()   -> " + "Aa".hashCode());
        System.out.println("\"BB\".hashCode()   -> " + "BB".hashCode());
        System.out.println("内容不同、哈希相同 -> " + "Aa".equals("BB") + " / " + ("Aa".hashCode() == "BB".hashCode()));
        int times32 = "Aa".hashCode() << 5;
        System.out.println("h << 5 再减 h     -> " + (times32 - "Aa".hashCode()) + "（即 h * 31）");

        section("toString-identity");
        String t = "hi";
        String u = new String("hi");
        System.out.println("t.toString() == t -> " + (t.toString() == t));
        System.out.println("u.toString() == u -> " + (u.toString() == u));
        System.out.println("t.toString() == u -> " + (t.toString() == u) + "（内容相同，不是同一个对象）");
        System.out.println("t.toString().equals(u) -> " + t.toString().equals(u));

        section("toString-usage");
        String v = "hello";
        Object asObject = v;
        System.out.println("asObject.toString() == v -> " + (asObject.toString() == v));
        System.out.println("asObject.toString()      -> " + asObject.toString());
        System.out.println("v.toString().length()    -> " + v.toString().length());

        section("cp-at-basic");
        String abc = "abc";
        String chinese = "中文";
        int cpA = abc.codePointAt(0);
        int cpZhong = chinese.codePointAt(0);
        System.out.println("abc.codePointAt(0)  -> " + cpA + " (U+" + Integer.toHexString(cpA).toUpperCase() + ")");
        System.out.println("中文.codePointAt(0) -> " + cpZhong + " (U+" + Integer.toHexString(cpZhong).toUpperCase() + ")");
        System.out.println("中文.charAt(0)      -> " + chinese.charAt(0) + "（BMP 内，char 值就是码点）");

        section("cp-at-surrogate");
        String cpEmoji = "\uD83D\uDE00";
        int first = cpEmoji.codePointAt(0);
        int second = cpEmoji.codePointAt(1);
        System.out.println("emoji = " + cpEmoji + "，length() -> " + cpEmoji.length());
        System.out.println("codePointAt(0) -> " + first + " (U+" + Integer.toHexString(first).toUpperCase() + ")，完整码点");
        System.out.println("codePointAt(1) -> " + second + " (U+" + Integer.toHexString(second).toUpperCase() + ")，只剩低代理");
        System.out.println("与 charAt(1) 相同 -> " + ((int) cpEmoji.charAt(1) == second));

        section("cp-at-oob");
        String hello = "hello";
        System.out.println("length() -> " + hello.length() + "，codePointAt(length() - 1) -> " + hello.codePointAt(hello.length() - 1));
        try {
            hello.codePointAt(hello.length());
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("codePointAt(length())     -> " + ex.getClass().getName());
        }
        try {
            hello.codePointAt(-1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("codePointAt(-1)           -> " + ex.getClass().getName());
        }

        section("cp-before-basic");
        String word = "abc";
        System.out.println("word.codePointBefore(1) -> " + word.codePointBefore(1) + "（下标 1 之前是 'a'）");
        System.out.println("word.codePointBefore(3) -> " + word.codePointBefore(3) + "（下标 3 之前是 'c'）");
        try {
            word.codePointBefore(0);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("codePointBefore(0)      -> " + ex.getClass().getName());
        }

        section("cp-before-surrogate");
        String pair = "a\uD83D\uDE00";
        int before3 = pair.codePointBefore(3);
        int before2 = pair.codePointBefore(2);
        System.out.println("pair = " + pair + "，length() -> " + pair.length());
        System.out.println("codePointBefore(3) -> " + before3 + " (U+" + Integer.toHexString(before3).toUpperCase() + ")，完整 emoji");
        System.out.println("codePointBefore(2) -> " + before2 + " (U+" + Integer.toHexString(before2).toUpperCase() + ")，只有高代理");
        System.out.println("codePointBefore(1) -> " + pair.codePointBefore(1) + "（'a'）");

        section("cp-count-basic");
        String onlyAscii = "hello";
        String onlyEmoji = "\uD83D\uDE00";
        String mixed = "a" + onlyEmoji + "b";
        System.out.println("hello -> length " + onlyAscii.length() + "，codePointCount " + onlyAscii.codePointCount(0, onlyAscii.length()));
        System.out.println("emoji -> length " + onlyEmoji.length() + "，codePointCount " + onlyEmoji.codePointCount(0, onlyEmoji.length()));
        System.out.println("a😀b  -> length " + mixed.length() + "，codePointCount " + mixed.codePointCount(0, mixed.length()));

        section("cp-count-range");
        String range = "a\uD83D\uDE00b";
        System.out.println("length() -> " + range.length() + "，codePointCount(0, 4) -> " + range.codePointCount(0, range.length()));
        System.out.println("codePointCount(1, 3) -> " + range.codePointCount(1, 3) + "（只数中间的 emoji）");
        System.out.println("codePointCount(1, 2) -> " + range.codePointCount(1, 2) + "（只覆盖高代理的一半）");
        System.out.println("codePointCount(2, 3) -> " + range.codePointCount(2, 3) + "（只覆盖低代理的一半）");
        System.out.println("codePointCount(2, 2) -> " + range.codePointCount(2, 2) + "（空区间）");
        try {
            range.codePointCount(2, 1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("codePointCount(2, 1) -> " + ex.getClass().getName());
        }

        section("offset-basic");
        String plain = "abc";
        System.out.println("plain.offsetByCodePoints(0, 2)  -> " + plain.offsetByCodePoints(0, 2));
        System.out.println("plain.offsetByCodePoints(0, 3)  -> " + plain.offsetByCodePoints(0, 3) + "（等于 length()）");
        System.out.println("plain.offsetByCodePoints(2, -1) -> " + plain.offsetByCodePoints(2, -1));
        System.out.println("plain.offsetByCodePoints(0, 0)  -> " + plain.offsetByCodePoints(0, 0));

        section("offset-surrogate");
        String s2 = "a\uD83D\uDE00b";
        System.out.println("s = " + s2 + "，length() -> " + s2.length() + "，codePointCount -> " + s2.codePointCount(0, s2.length()));
        System.out.println("offsetByCodePoints(0, 1) -> " + s2.offsetByCodePoints(0, 1) + "（'a' 之后）");
        System.out.println("offsetByCodePoints(0, 2) -> " + s2.offsetByCodePoints(0, 2) + "（emoji 之后，整个代理对跳过去了）");
        System.out.println("offsetByCodePoints(0, 3) -> " + s2.offsetByCodePoints(0, 3) + "（末尾）");
        System.out.println("charAt(offsetByCodePoints(0, 2)) -> " + s2.charAt(s2.offsetByCodePoints(0, 2)));

        section("offset-oob");
        String tail = "a\uD83D\uDE00";
        try {
            tail.offsetByCodePoints(0, 3);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("offsetByCodePoints(0, 3)  -> " + ex.getClass().getName());
        }
        try {
            tail.offsetByCodePoints(0, -1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("offsetByCodePoints(0, -1) -> " + ex.getClass().getName());
        }

        section("chars-basic");
        System.out.println("\"abc\".chars()  -> " + java.util.Arrays.toString("abc".chars().toArray()));
        System.out.println("\"abc\".chars().count() -> " + "abc".chars().count());
        System.out.println("\"中文\".chars() -> " + java.util.Arrays.toString("中文".chars().toArray()));
        System.out.println("\"\".chars().count()    -> " + "".chars().count());
        System.out.println("boxed().collect() -> " + "abc".chars().boxed().collect(java.util.stream.Collectors.toList()));

        section("chars-vs-codepoints");
        String mixed2 = "a\uD83D\uDE00";
        System.out.println("mixed.length() -> " + mixed2.length());
        System.out.println("chars()      -> " + java.util.Arrays.toString(mixed2.chars().toArray()));
        System.out.println("codePoints() -> " + java.util.Arrays.toString(mixed2.codePoints().toArray()));
        System.out.println("chars() 给出 55357（高代理），codePoints() 才给出 128512");

        section("code-points-basic");
        String cpSource = "a\uD83D\uDE00中";
        System.out.println("cpSource = " + cpSource + "，length() -> " + cpSource.length());
        System.out.println("codePoints().count() -> " + cpSource.codePoints().count());
        System.out.println("BMP 之外的码点个数   -> " + cpSource.codePoints().filter(cp -> cp > 0xFFFF).count());
        cpSource.codePoints().mapToObj(cp -> "U+" + Integer.toHexString(cp).toUpperCase()).forEach(cp -> System.out.println("码点 " + cp));

        section("code-points-back-to-string");
        String pair2 = "\uD83D\uDE00\uD842\uDFB7";
        int[] cps = pair2.codePoints().toArray();
        String rebuilt = new String(cps, 0, cps.length);
        System.out.println("pair.length() -> " + pair2.length() + "，码点数 -> " + cps.length);
        System.out.println("码点 -> " + java.util.Arrays.toString(cps));
        System.out.println("按码点重建 -> " + rebuilt + "，与原文 equals -> " + rebuilt.equals(pair2));
    }
}
