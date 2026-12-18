import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;

/**
 * Base64 的成员示例：三种方案（Basic、URL and Filename safe、MIME）的编码器与解码器，
 * 以及嵌套类型 Encoder / Decoder 的常用操作与异常边界。
 */
public class Base64Job078 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        String text = "Hello, Base64!";
        String basic = Base64.getEncoder().encodeToString(text.getBytes(StandardCharsets.UTF_8));
        System.out.println("基本编码: " + basic);
        System.out.println("基本解码: " + new String(Base64.getDecoder().decode(basic), StandardCharsets.UTF_8));
        byte[] raw = new byte[] {(byte) 0xfb, (byte) 0xff};
        System.out.println("基本(含 + /): " + Base64.getEncoder().encodeToString(raw));
        System.out.println("URL 安全(换成 - _): " + Base64.getUrlEncoder().encodeToString(raw));
        byte[] sixtyA = new byte[60];
        Arrays.fill(sixtyA, (byte) 'A');
        System.out.println("MIME(带换行): " + Base64.getMimeEncoder().encodeToString(sixtyA).replace("\r\n", "\\r\\n"));

        section("getEncoder-basic");
        Base64.Encoder encoder = Base64.getEncoder();
        System.out.println("encodeToString(Hello) = " + encoder.encodeToString("Hello".getBytes(StandardCharsets.UTF_8)));
        byte[] encoded = encoder.encode("你好".getBytes(StandardCharsets.UTF_8));
        System.out.println("encode(byte[]) 长度 = " + encoded.length + "，内容 = " + new String(encoded, StandardCharsets.ISO_8859_1));
        byte[] sixtyB = new byte[60];
        Arrays.fill(sixtyB, (byte) 'A');
        String noBreak = encoder.encodeToString(sixtyB);
        System.out.println("长输入也不加换行: " + (noBreak.indexOf('\r') < 0 && noBreak.indexOf('\n') < 0) + "，长度 " + noBreak.length());

        section("getDecoder-basic");
        Base64.Decoder decoder = Base64.getDecoder();
        System.out.println("解码 SGVsbG8=: " + new String(decoder.decode("SGVsbG8=".getBytes(StandardCharsets.ISO_8859_1)), StandardCharsets.UTF_8));
        System.out.println("省略填充 SGVsbG8 也能解码: " + new String(decoder.decode("SGVsbG8".getBytes(StandardCharsets.ISO_8859_1)), StandardCharsets.UTF_8));
        try {
            decoder.decode("SGVsbG8!".getBytes(StandardCharsets.ISO_8859_1));
        } catch (IllegalArgumentException e) {
            System.out.println("字母表外字符抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            decoder.decode("S".getBytes(StandardCharsets.ISO_8859_1));
        } catch (IllegalArgumentException e) {
            System.out.println("只剩 1 个字符抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("getUrlEncoder-url");
        byte[] rawUrl = new byte[] {(byte) 0xfb, (byte) 0xff};
        System.out.println("URL 安全编码: " + Base64.getUrlEncoder().encodeToString(rawUrl));
        System.out.println("对照基本编码: " + Base64.getEncoder().encodeToString(rawUrl));
        String urlOut = Base64.getUrlEncoder().encodeToString(rawUrl);
        System.out.println("不含换行: " + (urlOut.indexOf('\r') < 0 && urlOut.indexOf('\n') < 0));

        section("getUrlDecoder-url");
        Base64.Decoder urlDecoder = Base64.getUrlDecoder();
        byte[] rawDecoded = urlDecoder.decode("-_8=".getBytes(StandardCharsets.ISO_8859_1));
        System.out.println("url 解码字节: " + (rawDecoded[0] & 0xff) + ", " + (rawDecoded[1] & 0xff));
        System.out.println("URL 解码 Hello: " + new String(urlDecoder.decode("SGVsbG8=".getBytes(StandardCharsets.ISO_8859_1)), StandardCharsets.UTF_8));
        try {
            urlDecoder.decode("+/8=".getBytes(StandardCharsets.ISO_8859_1));
        } catch (IllegalArgumentException e) {
            System.out.println("URL 解码器拒绝 + 和 /: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("getMimeEncoder-default");
        byte[] sixtyMime = new byte[60];
        Arrays.fill(sixtyMime, (byte) 'A');
        String mime = Base64.getMimeEncoder().encodeToString(sixtyMime);
        System.out.println("总长度: " + mime.length());
        System.out.println("含 CRLF: " + mime.contains("\r\n"));
        System.out.println("内容: [" + mime.replace("\r\n", "\\r\\n") + "]");
        String[] mimeLines = mime.split("\r\n", -1);
        System.out.println("行数: " + mimeLines.length + "，首行长度: " + mimeLines[0].length() + "，末行长度: " + mimeLines[mimeLines.length - 1].length());
        System.out.println("结尾带分隔符: " + mime.endsWith("\r\n"));

        section("getMimeEncoder-custom");
        byte[] sixtyCustom = new byte[60];
        Arrays.fill(sixtyCustom, (byte) 'A');
        String custom = Base64.getMimeEncoder(10, new byte[] {'|'}).encodeToString(sixtyCustom);
        String[] customLines = custom.split("\\|", -1);
        System.out.println("lineLength=10 向下取整到 8，行数: " + customLines.length + "，每行长度: " + customLines[0].length());
        System.out.println("自定义分隔符 |: " + custom.substring(0, 25) + "...");
        String noLines = Base64.getMimeEncoder(0, new byte[] {'\n'}).encodeToString(sixtyCustom);
        System.out.println("lineLength=0 不折行: 长度 " + noLines.length() + "，含换行 " + noLines.contains("\n"));
        try {
            Base64.getMimeEncoder(16, new byte[] {'A'});
        } catch (IllegalArgumentException e) {
            System.out.println("分隔符含字母表字符抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            Base64.getMimeEncoder(16, null);
        } catch (NullPointerException e) {
            System.out.println("分隔符为 null 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("getMimeDecoder-mime");
        String noisy = "SGVs\r\nbG8g V29y\tbGQ=";
        String fromMime = new String(Base64.getMimeDecoder().decode(noisy.getBytes(StandardCharsets.ISO_8859_1)), StandardCharsets.UTF_8);
        System.out.println("MIME 解码忽略换行/空格/制表符: " + fromMime);
        try {
            Base64.getDecoder().decode(noisy.getBytes(StandardCharsets.ISO_8859_1));
        } catch (IllegalArgumentException e) {
            System.out.println("基本解码器拒绝: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("Decoder-nested");
        Base64.Decoder basicDecoder = Base64.getDecoder();
        Base64.Decoder urlNested = Base64.getUrlDecoder();
        Base64.Decoder mimeNested = Base64.getMimeDecoder();
        System.out.println("basic 解码: " + new String(basicDecoder.decode("SGVsbG8=".getBytes(StandardCharsets.ISO_8859_1)), StandardCharsets.UTF_8));
        byte[] urlBytes = urlNested.decode("-_8=".getBytes(StandardCharsets.ISO_8859_1));
        System.out.println("url 解码字节: " + (urlBytes[0] & 0xff) + ", " + (urlBytes[1] & 0xff));
        System.out.println("mime 解码: " + new String(mimeNested.decode("SGVs\r\nbG8gV29ybGQ=".getBytes(StandardCharsets.ISO_8859_1)), StandardCharsets.UTF_8));
        System.out.println("省略填充仍可解码: " + new String(basicDecoder.decode("SGVsbG8".getBytes(StandardCharsets.ISO_8859_1)), StandardCharsets.UTF_8));
        try {
            basicDecoder.decode("SGVsbG8==".getBytes(StandardCharsets.ISO_8859_1));
        } catch (IllegalArgumentException e) {
            System.out.println("填充字符数不对抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("Encoder-nested");
        Base64.Encoder basicEncoder = Base64.getEncoder();
        byte[] hi = "Hi".getBytes(StandardCharsets.UTF_8);
        byte[] encodedHi = basicEncoder.encode(hi);
        System.out.println("encode(byte[]) 返回新数组: " + new String(encodedHi, StandardCharsets.ISO_8859_1));
        System.out.println("encodeToString: " + basicEncoder.encodeToString(hi));
        byte[] dst = new byte[8];
        int written = basicEncoder.encode(hi, dst);
        System.out.println("encode(src, dst) 返回写入字节数: " + written + "，数组其余字节为 0: " + dst[7]);
        try {
            basicEncoder.encode(hi, new byte[2]);
        } catch (IllegalArgumentException e) {
            System.out.println("dst 空间不足抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        System.out.println("withoutPadding: " + basicEncoder.withoutPadding().encodeToString(hi));
    }
}
