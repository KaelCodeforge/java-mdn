/**
 * String 的构造器与 CASE_INSENSITIVE_ORDER 字段示例。
 *
 * 每个 section 都会被单独抽出来展示，所以每段自己声明变量、不依赖上一段；
 * 因为所有小节共处一个方法，变量名带上小节痕迹避免重名。
 * 字符集一律写全限定名（java.nio.charset.StandardCharsets.UTF_8 等），
 * 这样抽出来的代码片段可以独立编译。
 */
public class Constructors {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    @SuppressWarnings("deprecation")
    public static void main(String[] args) throws Exception {
        section("no-arg");
        String empty = new String();
        System.out.println("length()   = " + empty.length());
        System.out.println("isEmpty()  = " + empty.isEmpty());
        System.out.println("empty == \"\" -> " + (empty == ""));
        System.out.println("hashCode() = " + empty.hashCode());

        section("copy-from-string");
        String literal = "hello";
        String copy = new String(literal);
        System.out.println("copy.equals(literal)     -> " + copy.equals(literal));
        System.out.println("copy == literal          -> " + (copy == literal));
        System.out.println("copy.intern() == literal -> " + (copy.intern() == literal));

        section("from-stringbuffer");
        StringBuffer buffer = new StringBuffer("abc");
        String fromBuffer = new String(buffer);
        buffer.append("def");
        System.out.println("构造时的内容   = " + fromBuffer);
        System.out.println("之后 buffer   = " + buffer);
        System.out.println("字符串没跟着变 = " + "abc".equals(fromBuffer));

        section("from-stringbuilder");
        StringBuilder builder = new StringBuilder("xyz");
        String fromBuilder = new String(builder);
        builder.reverse();
        System.out.println("fromBuilder      = " + fromBuilder);
        System.out.println("builder 反转之后 = " + builder);
        System.out.println("两者已经分家     = " + !fromBuilder.contentEquals(builder));

        section("default-charset");
        System.out.println("默认字符集 = " + java.nio.charset.Charset.defaultCharset());
        byte[] asciiBytes = { 'H', 'i' };
        System.out.println("new String({H,i}) = " + new String(asciiBytes) + "，字节数 " + asciiBytes.length);
        byte[] chineseBytes = "中文".getBytes();
        System.out.println("默认字符集往返 -> " + new String(chineseBytes) + "，字节数 " + chineseBytes.length);

        section("charset-object");
        byte[] utf8Bytes = "中文".getBytes(java.nio.charset.StandardCharsets.UTF_8);
        System.out.println("UTF-8 字节数 = " + utf8Bytes.length);
        String decodedByCharset = new String(utf8Bytes, java.nio.charset.StandardCharsets.UTF_8);
        System.out.println("按 UTF-8 解码 = " + decodedByCharset + "，length() = " + decodedByCharset.length());
        String asLatin1 = new String(utf8Bytes, java.nio.charset.StandardCharsets.ISO_8859_1);
        System.out.println("按 ISO-8859-1 解码 length() = " + asLatin1.length());

        section("charset-name");
        byte[] utf8NameBytes = "中文".getBytes(java.nio.charset.StandardCharsets.UTF_8);
        try {
            String decodedByName = new String(utf8NameBytes, "UTF-8");
            System.out.println("new String(bytes, \"UTF-8\") = " + decodedByName + "，length() = " + decodedByName.length());
            System.out.println("别名 \"utf8\" 也能认 = " + new String(utf8NameBytes, "utf8"));
        } catch (java.io.UnsupportedEncodingException e) {
            System.out.println("字符集名字不被支持：" + e.getMessage());
        }

        section("unsupported-name");
        byte[] oneByte = { 65 };
        try {
            new String(oneByte, "NO-SUCH-CHARSET");
        } catch (java.io.UnsupportedEncodingException e) {
            System.out.println("未知的字符集名字 -> " + e.getClass().getSimpleName());
        }
        try {
            new String(oneByte, (String) null);
        } catch (NullPointerException e) {
            System.out.println("名字传 null      -> " + e.getClass().getSimpleName());
        }

        section("hibyte-2arg");
        byte[] asciiHibyte = { 'A', (byte) 0xFF };
        String hibyteZero = new String(asciiHibyte, 0);
        String hibyteOne = new String(asciiHibyte, 1);
        System.out.println(String.format("hibyte = 0 -> U+%04X U+%04X",
                (int) hibyteZero.charAt(0), (int) hibyteZero.charAt(1)));
        System.out.println(String.format("hibyte = 1 -> U+%04X U+%04X",
                (int) hibyteOne.charAt(0), (int) hibyteOne.charAt(1)));

        section("byte-offset-length");
        byte[] helloBytes = { 'H', 'e', 'l', 'l', 'o' };
        System.out.println("new String(bytes, 1, 3)           = " + new String(helloBytes, 1, 3));
        System.out.println("new String(bytes, 1, 4)           = " + new String(helloBytes, 1, 4));
        System.out.println("new String(bytes).substring(1, 4) = " + new String(helloBytes).substring(1, 4));

        section("byte-range-error");
        byte[] helloBytesErr = { 'H', 'e', 'l', 'l', 'o' };
        try {
            new String(helloBytesErr, 3, 3);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("offset + length 超出数组 -> " + e.getClass().getSimpleName());
        }

        section("byte-offset-length-charset");
        byte[] cnBytes = "中文测试".getBytes(java.nio.charset.StandardCharsets.UTF_8);
        System.out.println("new String(bytes, 0, 3, UTF_8) = "
                + new String(cnBytes, 0, 3, java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("new String(bytes, 3, 3, UTF_8) = "
                + new String(cnBytes, 3, 3, java.nio.charset.StandardCharsets.UTF_8));
        System.out.println(String.format("切在第 4 个字节处，第 2 个字符变成 U+%04X",
                (int) new String(cnBytes, 0, 4, java.nio.charset.StandardCharsets.UTF_8).charAt(1)));

        section("byte-offset-length-name");
        byte[] gbkBytes = "中文测试".getBytes(java.nio.charset.Charset.forName("GBK"));
        System.out.println("GBK 字节数 = " + gbkBytes.length);
        try {
            System.out.println("new String(gbk, 2, 2, \"GBK\") = " + new String(gbkBytes, 2, 2, "GBK"));
        } catch (java.io.UnsupportedEncodingException e) {
            System.out.println("字符集名字不被支持：" + e.getMessage());
        }

        section("hibyte-4arg");
        byte[] asciiHibyte4 = { 'A', 'B', (byte) 0xFF };
        String picked = new String(asciiHibyte4, 1, 1, 2);
        System.out.println(String.format("hibyte = 1, offset = 1, count = 2 -> U+%04X U+%04X",
                (int) picked.charAt(0), (int) picked.charAt(1)));
        System.out.println("length() = " + picked.length());
        try {
            new String(asciiHibyte4, 0, 1, 3);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("count 超出数组 -> " + e.getClass().getSimpleName());
        }

        section("char-array");
        char[] charsJava = { 'J', 'a', 'v', 'a' };
        String fromChars = new String(charsJava);
        charsJava[0] = 'X';
        System.out.println("fromChars      = " + fromChars);
        System.out.println("改数组之后     = " + new String(charsJava));
        System.out.println("字符串没被影响 = " + "Java".equals(fromChars));

        section("char-offset-count");
        char[] charsHello = { 'h', 'e', 'l', 'l', 'o' };
        System.out.println("new String(chars, 2, 3) = " + new String(charsHello, 2, 3));
        System.out.println("new String(chars).substring(2, 3) = " + new String(charsHello).substring(2, 3));

        section("char-range-error");
        char[] charsHelloErr = { 'h', 'e', 'l', 'l', 'o' };
        try {
            new String(charsHelloErr, 4, 3);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("offset + count 超出数组 -> " + e.getClass().getSimpleName());
        }

        section("code-points");
        int[] codePoints = { 0x20BB7, 0x4E2D };
        String fromCodePoints = new String(codePoints, 0, codePoints.length);
        System.out.println("new String({U+20BB7, U+4E2D}, 0, 2) = " + fromCodePoints);
        System.out.println("length() = " + fromCodePoints.length()
                + "，codePointCount() = " + fromCodePoints.codePointCount(0, fromCodePoints.length()));
        System.out.println("new String(codePoints, 1, 1) = " + new String(codePoints, 1, 1));

        section("invalid-code-point");
        try {
            new String(new int[] { 0x110000 }, 0, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("0x110000 不是合法码点 -> " + e.getClass().getSimpleName());
        }
        try {
            new String(new int[] { 65, 66 }, 1, 2);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("offset + count 超出数组 -> " + e.getClass().getSimpleName());
        }

        section("sort-ignore-case");
        String[] words = { "banana", "Apple", "cherry", "apple" };
        java.util.Arrays.sort(words, String.CASE_INSENSITIVE_ORDER);
        System.out.println(java.util.Arrays.toString(words));
        System.out.println("compare(apple, APPLE) = " + String.CASE_INSENSITIVE_ORDER.compare("apple", "APPLE"));

        section("tree-map");
        java.util.TreeMap<String, Integer> map = new java.util.TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        map.put("apple", 1);
        map.put("APPLE", 2);
        map.put("Banana", 3);
        System.out.println("size = " + map.size());
        System.out.println("内容 = " + map);

        section("collator-vs-ci");
        java.text.Collator collator = java.text.Collator.getInstance(java.util.Locale.ENGLISH);
        collator.setStrength(java.text.Collator.PRIMARY);
        System.out.println("Collator(PRIMARY) compare(a, á)        = " + collator.compare("a", "\u00E1") + "（视为相等）");
        System.out.println("CASE_INSENSITIVE_ORDER compare(a, á)   = "
                + Integer.signum(String.CASE_INSENSITIVE_ORDER.compare("a", "\u00E1"))
                + "（只保证符号：a 排在前）");
    }
}
