import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.IllegalFormatConversionException;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.MissingFormatArgumentException;
import java.util.Set;
import java.util.UnknownFormatConversionException;

public class StaticFactory {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("getBytes-default");
        String s = "中文abc";
        byte[] bytes = s.getBytes();
        System.out.println("平台默认字符集 -> " + Charset.defaultCharset());
        System.out.println("s.length()     -> " + s.length());
        System.out.println("字节数         -> " + bytes.length);
        System.out.println("字节内容       -> " + Arrays.toString(bytes));

        section("getBytes-default-roundtrip");
        byte[] raw = "中文abc".getBytes();
        System.out.println("解码回来       -> " + new String(raw));
        System.out.println("用 UTF-8 解码  -> " + new String(raw, StandardCharsets.UTF_8));
        System.out.println("用 GBK 解码    -> " + new String(raw, Charset.forName("GBK")));

        section("getBytes-charset");
        String emoji = "a\uD83D\uDE04b";
        byte[] utf8 = emoji.getBytes(StandardCharsets.UTF_8);
        System.out.println("s.length()           -> " + emoji.length());
        System.out.println("UTF-8 字节数         -> " + utf8.length);
        System.out.println("UTF-8 字节           -> " + Arrays.toString(utf8));
        System.out.println("new String(...,UTF8) -> " + new String(utf8, StandardCharsets.UTF_8));

        section("getBytes-charset-compare");
        String cn = "中文";
        System.out.println("UTF-8 字节数 -> " + cn.getBytes(StandardCharsets.UTF_8).length);
        System.out.println("GBK 字节数   -> " + cn.getBytes(Charset.forName("GBK")).length);
        System.out.println("ISO-8859-1   -> " + Arrays.toString(cn.getBytes(StandardCharsets.ISO_8859_1)));
        try {
            cn.getBytes((Charset) null);
        } catch (NullPointerException e) {
            System.out.println("charset 为 null -> NullPointerException");
        }

        section("getBytes-charset-lossy");
        System.out.println("UTF-16 带 BOM   -> " + Arrays.toString("a".getBytes(StandardCharsets.UTF_16)));
        System.out.println("UTF-16LE 无 BOM -> " + Arrays.toString("a".getBytes(StandardCharsets.UTF_16LE)));
        System.out.println("ISO-8859-1 能编码「中」-> " + StandardCharsets.ISO_8859_1.newEncoder().canEncode("\u4e2d"));
        byte[] lossy = "中".getBytes(StandardCharsets.ISO_8859_1);
        System.out.println("「中」的字节    -> " + Arrays.toString(lossy));
        System.out.println("解回来         -> " + new String(lossy, StandardCharsets.ISO_8859_1));

        section("getBytes-name");
        try {
            System.out.println("UTF-8 -> " + Arrays.toString("中文abc".getBytes("UTF-8")));
            System.out.println("GBK   -> " + Arrays.toString("中文abc".getBytes("GBK")));
            "中文abc".getBytes("NOT-A-CHARSET");
        } catch (UnsupportedEncodingException e) {
            System.out.println("未知字符集名 -> UnsupportedEncodingException: " + e.getMessage());
        }

        section("getBytes-legacy");
        byte[] destination = new byte[6];
        "hello".getBytes(0, 3, destination, 1);
        System.out.println("destination            -> " + Arrays.toString(destination));
        byte[] one = new byte[2];
        "\u4e2d".getBytes(0, 1, one, 0);
        System.out.println("'中' 被截断成  -> " + Arrays.toString(one));
        try {
            "hello".getBytes(0, 3, new byte[1], 0);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("destination 太短       -> ArrayIndexOutOfBoundsException");
        }

        section("getChars-basic");
        String s3 = "中文abc";
        char[] copy = new char[s3.length()];
        s3.getChars(0, s3.length(), copy, 0);
        System.out.println("全量复制     -> " + Arrays.toString(copy));
        char[] pad = new char[5];
        Arrays.fill(pad, '_');
        s3.getChars(1, 3, pad, 2);
        System.out.println("destinationBegin=2   -> " + Arrays.toString(pad));

        section("getChars-bounds");
        String s4 = "hello";
        char[] ok = new char[5];
        try { s4.getChars(0, 3, new char[2], 0); } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("destination 太短     -> ArrayIndexOutOfBoundsException");
        }
        try { s4.getChars(-1, 3, ok, 0); } catch (StringIndexOutOfBoundsException e) {
            System.out.println("sourceBegin<0   -> StringIndexOutOfBoundsException");
        }
        try { s4.getChars(0, 99, ok, 0); } catch (StringIndexOutOfBoundsException e) {
            System.out.println("sourceEnd 越界  -> StringIndexOutOfBoundsException");
        }

        section("toCharArray-basic");
        String s5 = "中文";
        char[] arr = s5.toCharArray();
        System.out.println("toCharArray  -> " + Arrays.toString(arr) + "，长度 " + arr.length);
        arr[0] = 'X';
        System.out.println("改数组后 s   -> " + s5);
        System.out.println("改数组后 arr -> " + Arrays.toString(arr));

        section("toCharArray-copy");
        String s6 = "ab";
        System.out.println("两次调用同一数组 -> " + (s6.toCharArray() == s6.toCharArray()));
        System.out.println("空串长度         -> " + "".toCharArray().length);
        char[] viaGetChars = new char[s6.length()];
        s6.getChars(0, s6.length(), viaGetChars, 0);
        System.out.println("与 getChars 等值 -> " + Arrays.equals(viaGetChars, s6.toCharArray()));

        section("valueOf-primitive");
        System.out.println("boolean -> " + String.valueOf(true));
        System.out.println("char    -> " + String.valueOf('a'));
        System.out.println("int     -> " + String.valueOf(42));
        System.out.println("long    -> " + String.valueOf(1234567890123L));
        System.out.println("float   -> " + String.valueOf(0.1F));
        System.out.println("double  -> " + String.valueOf(1.0E20));

        section("valueOf-primitive-format");
        System.out.println("double 1e-3  -> " + String.valueOf(1e-3));
        System.out.println("double 1e7   -> " + String.valueOf(1e7));
        System.out.println("double 0.1   -> " + String.valueOf(0.1));
        System.out.println("valueOf(1) == \"1\" -> " + (String.valueOf(1) == "1"));

        section("valueOf-char-array");
        char[] data = {'j', 'a', 'v', 'a'};
        String made = String.valueOf(data);
        data[0] = 'J';
        System.out.println("valueOf(char[])       -> " + made);
        System.out.println("改数组后 made         -> " + made);
        System.out.println("改数组后 data         -> " + Arrays.toString(data));
        System.out.println("valueOf((Object) data) -> " + String.valueOf((Object) data).startsWith("[C@"));

        section("valueOf-char-array-null");
        try {
            String.valueOf((char[]) null);
        } catch (NullPointerException e) {
            System.out.println("valueOf((char[]) null) -> NullPointerException");
        }
        System.out.println("空数组                 -> [" + String.valueOf(new char[0]) + "]");

        section("valueOf-char-range");
        char[] data2 = "hello".toCharArray();
        System.out.println("offset 1, count 3 -> " + String.valueOf(data2, 1, 3));
        System.out.println("count 0           -> [" + String.valueOf(data2, 5, 0) + "]");
        System.out.println("offset 0, count 5 -> " + String.valueOf(data2, 0, 5));

        section("valueOf-char-range-bounds");
        char[] data3 = "hello".toCharArray();
        try { String.valueOf(data3, 3, 3); } catch (StringIndexOutOfBoundsException e) {
            System.out.println("offset+count>length -> StringIndexOutOfBoundsException");
        }
        try { String.valueOf(data3, -1, 2); } catch (StringIndexOutOfBoundsException e) {
            System.out.println("offset<0            -> StringIndexOutOfBoundsException");
        }
        try { String.valueOf((char[]) null, 0, 1); } catch (NullPointerException e) {
            System.out.println("data 为 null        -> NullPointerException");
        }

        section("valueOf-object");
        System.out.println("valueOf((Object) null) -> " + String.valueOf((Object) null));
        String nil = null;
        System.out.println("拼接 null -> " + ("v=" + nil));
        List<String> list = Arrays.asList("a", "b");
        System.out.println("valueOf(list) -> " + String.valueOf((Object) list));

        section("valueOf-null-overload");
        String viaNullLiteral;
        try {
            viaNullLiteral = String.valueOf(null);
        } catch (NullPointerException e) {
            viaNullLiteral = "抛了 NullPointerException";
        }
        System.out.println("String.valueOf(null)          -> " + viaNullLiteral);
        System.out.println("String.valueOf((Object) null) -> " + String.valueOf((Object) null));

        section("copyValueOf-basic");
        char[] data4 = "hello".toCharArray();
        String copied = String.copyValueOf(data4);
        data4[0] = 'Y';
        System.out.println("copyValueOf(data) -> " + copied);
        System.out.println("改数组后          -> " + copied);
        System.out.println("与 valueOf 等价   -> " + copied.equals(String.valueOf("hello".toCharArray())));

        section("copyValueOf-range");
        char[] data5 = "hello".toCharArray();
        System.out.println("copyValueOf(data,1,3) -> " + String.copyValueOf(data5, 1, 3));
        System.out.println("valueOf(data,1,3)     -> " + String.valueOf(data5, 1, 3));
        try {
            String.copyValueOf(data5, 0, 6);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("count 越界 -> StringIndexOutOfBoundsException");
        }

        section("format-basic");
        System.out.println("占位符      -> " + String.format("%s 有 %d 个苹果", "张三", 3));
        System.out.println("宽度/对齐   -> [" + String.format("%6s|%-6s|", "ab", "ab") + "]");
        System.out.println("补零/千分位 -> " + String.format("%05d %,.2f", 42, 1234567.891));
        System.out.println("十六进制    -> " + String.format("%x %X", 255, 255));
        System.out.println("%n 的字节   -> " + Arrays.toString(String.format("a%nb").getBytes()));

        section("format-errors");
        try { String.format("%d", "abc"); } catch (IllegalFormatConversionException e) {
            System.out.println("%d 收到 String -> IllegalFormatConversionException");
        }
        try { String.format("%d"); } catch (MissingFormatArgumentException e) {
            System.out.println("占位符没参数  -> MissingFormatArgumentException");
        }
        try { String.format("100%"); } catch (UnknownFormatConversionException e) {
            System.out.println("结尾单个 %    -> UnknownFormatConversionException");
        }
        System.out.println("多余参数被忽略 -> " + String.format("%s", "a", "b"));

        section("format-locale");
        double amount = 1234567.891;
        System.out.println("US      -> " + String.format(Locale.US, "%,.2f", amount));
        System.out.println("GERMANY -> " + String.format(Locale.GERMANY, "%,.2f", amount));
        Date day = new GregorianCalendar(2024, Calendar.MARCH, 5).getTime();
        System.out.println("US 月份 -> " + String.format(Locale.US, "%1$tB %1$td", day));
        System.out.println("DE 月份 -> " + String.format(Locale.GERMANY, "%1$tB %1$td", day));

        section("format-locale-null");
        System.out.println("Locale 为 null -> " + String.format((Locale) null, "%s-%s", "a", "b"));
        Locale saved = Locale.getDefault();
        Locale.setDefault(Locale.GERMANY);
        System.out.println("默认 Locale    -> " + String.format("%,.2f", 1234.5));
        System.out.println("Locale 传 null -> " + String.format((Locale) null, "%,.2f", 1234.5));
        System.out.println("Locale.ROOT    -> " + String.format(Locale.ROOT, "%,.2f", 1234.5));
        Locale.setDefault(saved);
        System.out.println("索引参数       -> " + String.format("%1$s-%1$s-%2$s", "a", "b"));

        section("join-varargs");
        System.out.println("三个元素   -> " + String.join("-", "a", "b", "c"));
        System.out.println("传数组     -> " + String.join("-", new String[]{"a", "b"}));
        System.out.println("空分隔符   -> " + String.join("", "a", "b"));
        System.out.println("含 null    -> " + String.join(",", "a", null, "b"));
        System.out.println("没有元素   -> [" + String.join(",") + "]");
        try {
            String.join(null, "a", "b");
        } catch (NullPointerException e) {
            System.out.println("分隔符 null -> NullPointerException");
        }

        section("join-iterable");
        List<String> names = Arrays.asList("a", "b", "c");
        System.out.println("List      -> " + String.join(", ", names));
        System.out.println("空集合    -> [" + String.join(", ", Collections.<String>emptyList()) + "]");
        System.out.println("含 null   -> " + String.join("|", Arrays.asList("x", null)));
        Set<String> ordered = new LinkedHashSet<>(Arrays.asList("a", "b"));
        System.out.println("Set       -> " + String.join("+", ordered));

        section("join-iterable-null");
        try {
            String.join(",", (Iterable<CharSequence>) null);
        } catch (NullPointerException e) {
            System.out.println("elements 为 null -> NullPointerException");
        }
        List<StringBuilder> builders = new ArrayList<>();
        builders.add(new StringBuilder("x"));
        builders.add(new StringBuilder("y"));
        System.out.println("元素是 StringBuilder -> " + String.join("-", builders));
    }
}
