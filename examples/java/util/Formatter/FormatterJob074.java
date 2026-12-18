import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Formatter;
import java.util.FormatterClosedException;
import java.util.IllegalFormatException;
import java.util.Locale;

public class FormatterJob074 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class TrackingSink implements Appendable, Flushable, Closeable {
        final StringBuilder content = new StringBuilder();
        int flushes;
        boolean closed;

        public Appendable append(CharSequence csq) {
            content.append(csq);
            return this;
        }

        public Appendable append(CharSequence csq, int start, int end) {
            content.append(csq, start, end);
            return this;
        }

        public Appendable append(char c) {
            content.append(c);
            return this;
        }

        public void flush() {
            flushes++;
        }

        public void close() {
            closed = true;
        }
    }

    static class FailingAppendable implements Appendable {
        int attempts;

        public Appendable append(CharSequence csq) throws IOException {
            attempts++;
            throw new IOException("目标连接已断开");
        }

        public Appendable append(CharSequence csq, int start, int end) throws IOException {
            attempts++;
            throw new IOException("目标连接已断开");
        }

        public Appendable append(char c) throws IOException {
            attempts++;
            throw new IOException("目标连接已断开");
        }
    }

    static File emptyTempPath() throws IOException {
        File file = File.createTempFile("FormatterJob074", ".txt");
        file.delete();
        return file;
    }

    static String readUtf8(File file) throws IOException {
        FileInputStream in = new FileInputStream(file);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buffer = new byte[256];
        int n;
        while ((n = in.read(buffer)) != -1) {
            out.write(buffer, 0, n);
        }
        in.close();
        return new String(out.toByteArray(), "UTF-8");
    }

    public static void main(String[] args) throws Exception {
        section("Formatter-overview");
        StringBuilder sb = new StringBuilder();
        Formatter formatter = new Formatter(sb, Locale.US);
        formatter.format("%4$2s %3$2s %2$2s %1$2s", "a", "b", "c", "d");
        System.out.println("重排参数 -> [" + sb + "]");
        formatter.format(" e = %+10.4f", Math.E);
        System.out.println("数值宽度与带符号 -> [" + sb + "]");
        formatter.format(Locale.FRANCE, " e = %+10.4f", Math.E);
        System.out.println("指定法国区域 -> [" + sb + "]");
        formatter.format(" 金额 $ %(,.2f", -6217.58);
        System.out.println("括号负数与分组 -> [" + sb + "]");

        section("Formatter-class-doc-example");
        StringBuilder out = new StringBuilder();
        Formatter fmt = new Formatter(out, Locale.US);
        fmt.format("占比 %s：%.1f%%", "完成", 87.5);
        System.out.println("百分号转义 -> [" + out + "]");
        out.setLength(0);
        fmt.format("%2$s 排在 %1$s 前面，复用：%<s", "甲", "乙");
        System.out.println("显式索引与 < 复用 -> [" + out + "]");

        section("BigDecimalLayoutForm-basic");
        System.out.println("values() -> " + java.util.Arrays.toString(
                Formatter.BigDecimalLayoutForm.values()));
        System.out.println("valueOf(\"SCIENTIFIC\") -> "
                + Formatter.BigDecimalLayoutForm.valueOf("SCIENTIFIC"));
        System.out.println("ordinal -> SCIENTIFIC="
                + Formatter.BigDecimalLayoutForm.SCIENTIFIC.ordinal()
                + ", DECIMAL_FLOAT=" + Formatter.BigDecimalLayoutForm.DECIMAL_FLOAT.ordinal());
        StringBuilder decimalSb = new StringBuilder();
        Formatter decimalFmt = new Formatter(decimalSb, Locale.US);
        java.math.BigDecimal value = new java.math.BigDecimal("1234.5");
        decimalFmt.format("%e | %f", value, value);
        System.out.println("科学计数法 | 小数形式 -> [" + decimalSb + "]");

        section("constructors-appendable");
        Formatter defaultFmt = new Formatter();
        System.out.println("无参构造的 out 是 StringBuilder -> "
                + (defaultFmt.out() instanceof StringBuilder));
        System.out.println("无参构造使用默认 FORMAT 区域 -> "
                + defaultFmt.locale().equals(Locale.getDefault(Locale.Category.FORMAT)));

        StringBuilder target = new StringBuilder();
        Formatter appendableFmt = new Formatter(target);
        appendableFmt.format("值=%s", "42");
        System.out.println("Appendable 构造写入目标 -> [" + target + "]");
        System.out.println("out() 返回同一个目标 -> " + (appendableFmt.out() == target));

        Formatter nullAppendableFmt = new Formatter((Appendable) null);
        System.out.println("Appendable 传 null 时内部新建 StringBuilder -> "
                + (nullAppendableFmt.out() instanceof StringBuilder));

        StringBuilder localized = new StringBuilder();
        Formatter localeFmt = new Formatter(localized, Locale.US);
        localeFmt.format("%,d", 1234567);
        System.out.println("Appendable+Locale -> [" + localized + "]");

        Formatter nullLocaleFmt = new Formatter(new StringBuilder(), (Locale) null);
        System.out.println("Locale 传 null 表示不做本地化 -> locale() = " + nullLocaleFmt.locale());

        Formatter localeOnlyFmt = new Formatter(Locale.US);
        System.out.println("Locale 构造的 out 是 StringBuilder -> "
                + (localeOnlyFmt.out() instanceof StringBuilder));
        localeOnlyFmt.format("%,.1f", 1234.5);
        System.out.println("Locale 构造输出 -> [" + localeOnlyFmt + "]");

        section("constructors-file-string");
        String path1 = emptyTempPath().getPath();
        Formatter strFmt = new Formatter(path1);
        strFmt.format("plain=%s", "ok");
        strFmt.close();
        File file1 = new File(path1);
        System.out.println("String 文件名（默认字符集） -> [" + readUtf8(file1) + "]");
        file1.delete();

        String path2 = emptyTempPath().getPath();
        Formatter strCharsetFmt = new Formatter(path2, "UTF-8");
        strCharsetFmt.format("中文=%s", "好");
        strCharsetFmt.close();
        File file2 = new File(path2);
        System.out.println("String 文件名+字符集 -> [" + readUtf8(file2) + "]");
        file2.delete();

        String path3 = emptyTempPath().getPath();
        Formatter strAllFmt = new Formatter(path3, "UTF-8", Locale.US);
        strAllFmt.format("中文=%s，千分位=%,d", "好", 12345);
        strAllFmt.close();
        File file3 = new File(path3);
        System.out.println("String 文件名+字符集+Locale -> [" + readUtf8(file3) + "]");
        file3.delete();

        section("constructors-file-object");
        File file4 = emptyTempPath();
        Formatter fileFmt = new Formatter(file4);
        fileFmt.format("plain=%s", "ok");
        fileFmt.close();
        System.out.println("File（默认字符集） -> [" + readUtf8(file4) + "]");
        file4.delete();

        File file5 = emptyTempPath();
        Formatter fileCharsetFmt = new Formatter(file5, "UTF-8");
        fileCharsetFmt.format("中文=%s", "好");
        fileCharsetFmt.close();
        System.out.println("File+字符集 -> [" + readUtf8(file5) + "]");
        file5.delete();

        File file6 = emptyTempPath();
        Formatter fileAllFmt = new Formatter(file6, "UTF-8", Locale.US);
        fileAllFmt.format("中文=%s，十六进制=%x", "好", 255);
        fileAllFmt.close();
        System.out.println("File+字符集+Locale -> [" + readUtf8(file6) + "]");
        file6.delete();

        section("constructors-stream");
        ByteArrayOutputStream out1 = new ByteArrayOutputStream();
        Formatter osFmt = new Formatter(out1);
        osFmt.format("plain=%s", "ok");
        osFmt.close();
        System.out.println("OutputStream -> [" + new String(out1.toByteArray(), "UTF-8") + "]");

        ByteArrayOutputStream out2 = new ByteArrayOutputStream();
        Formatter osCharsetFmt = new Formatter(out2, "UTF-8");
        osCharsetFmt.format("中文=%s", "好");
        osCharsetFmt.close();
        System.out.println("OutputStream+字符集 -> ["
                + new String(out2.toByteArray(), "UTF-8") + "]");

        ByteArrayOutputStream out3 = new ByteArrayOutputStream();
        Formatter osLocaleFmt = new Formatter(out3, "UTF-8", Locale.US);
        osLocaleFmt.format("%,d", 12345);
        osLocaleFmt.close();
        System.out.println("OutputStream+字符集+Locale -> ["
                + new String(out3.toByteArray(), "UTF-8") + "]");

        ByteArrayOutputStream out4 = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(out4, true, "UTF-8");
        Formatter psFmt = new Formatter(printStream);
        psFmt.format("print=%s", "ok");
        psFmt.flush();
        System.out.println("PrintStream -> [" + new String(out4.toByteArray(), "UTF-8") + "]");

        section("constructors-errors");
        File notDirectory = File.createTempFile("FormatterJob074", ".tmp");
        try {
            new Formatter(new File(notDirectory, "child.txt"));
        } catch (FileNotFoundException e) {
            System.out.println("父路径不是目录 -> " + e.getClass().getSimpleName());
        }
        notDirectory.delete();
        try {
            new Formatter(new ByteArrayOutputStream(), "NO-SUCH-074");
        } catch (UnsupportedEncodingException e) {
            System.out.println("不支持的字符集 -> " + e.getClass().getSimpleName());
        }
        try {
            new Formatter((PrintStream) null);
        } catch (NullPointerException e) {
            System.out.println("PrintStream 传 null -> " + e.getClass().getSimpleName());
        }

        section("close-basic");
        TrackingSink sink = new TrackingSink();
        Formatter closeFmt = new Formatter(sink, Locale.US);
        closeFmt.format("v=%d", 3);
        closeFmt.close();
        System.out.println("关闭前写入的内容 -> [" + sink.content + "]");
        System.out.println("实现了 Closeable 的目标被关闭 -> " + sink.closed);
        closeFmt.close();
        System.out.println("重复 close 不抛异常 -> 完成");
        try {
            closeFmt.format("x");
        } catch (FormatterClosedException e) {
            System.out.println("关闭后 format -> " + e.getClass().getSimpleName());
        }
        try {
            closeFmt.out();
        } catch (FormatterClosedException e) {
            System.out.println("关闭后 out -> " + e.getClass().getSimpleName());
        }
        System.out.println("关闭后 ioException() 仍可调用 -> " + closeFmt.ioException());

        section("flush-basic");
        TrackingSink flushSink = new TrackingSink();
        Formatter flushFmt = new Formatter(flushSink, Locale.US);
        flushFmt.format("v=%d", 5);
        flushFmt.flush();
        System.out.println("写入 -> [" + flushSink.content + "]，目标 flush 调用次数 -> "
                + flushSink.flushes);
        System.out.println("写入后尚未关闭 -> " + !flushSink.closed);

        StringBuilder plainSb = new StringBuilder();
        Formatter plainFmt = new Formatter(plainSb, Locale.US);
        plainFmt.format("v=%d", 6);
        plainFmt.flush();
        System.out.println("目标不是 Flushable 时 flush 静默返回 -> [" + plainSb + "]");

        flushFmt.close();
        try {
            flushFmt.flush();
        } catch (FormatterClosedException e) {
            System.out.println("关闭后 flush -> " + e.getClass().getSimpleName());
        }

        section("ioException-basic");
        StringBuilder normalSb = new StringBuilder();
        Formatter normalFmt = new Formatter(normalSb, Locale.US);
        normalFmt.format("ok=%d", 1);
        System.out.println("StringBuilder 目标的 ioException() -> " + normalFmt.ioException());

        FailingAppendable failing = new FailingAppendable();
        Formatter brokenFmt = new Formatter(failing, Locale.US);
        brokenFmt.format("lost=%d", 2);
        IOException last = brokenFmt.ioException();
        System.out.println("目标抛过 IOException -> " + (last != null));
        System.out.println("最后记录的异常消息 -> " + last.getMessage());
        System.out.println("尝试 append 次数 -> " + (failing.attempts > 0));

        StringBuilder closedSb = new StringBuilder();
        Formatter closedFmt = new Formatter(closedSb, Locale.US);
        closedFmt.close();
        System.out.println("关闭后 ioException() 仍返回 " + closedFmt.ioException());

        section("locale-basic");
        StringBuilder localeSb = new StringBuilder();
        Formatter usFmt = new Formatter(localeSb, Locale.US);
        System.out.println("构造时指定的区域 -> " + usFmt.locale());
        usFmt.format(Locale.FRANCE, "%.1f", 1234.5);
        System.out.println("format(Locale) 输出 -> [" + localeSb + "]");
        System.out.println("format(Locale) 不改变构造时的区域 -> " + usFmt.locale());
        Formatter noLocaleFmt = new Formatter(new StringBuilder(), (Locale) null);
        System.out.println("传 null 构造 -> " + noLocaleFmt.locale());
        usFmt.close();
        try {
            usFmt.locale();
        } catch (FormatterClosedException e) {
            System.out.println("关闭后 locale -> " + e.getClass().getSimpleName());
        }

        section("out-basic");
        StringBuilder outSb = new StringBuilder();
        Formatter outFmt = new Formatter(outSb, Locale.US);
        System.out.println("out() 返回构造时传入的同一个对象 -> " + (outFmt.out() == outSb));
        outFmt.format("a=%d", 1);
        System.out.println("通过 out() 看到的内容 -> [" + outFmt.out() + "]");
        outFmt.close();
        try {
            outFmt.out();
        } catch (FormatterClosedException e) {
            System.out.println("关闭后 out -> " + e.getClass().getSimpleName());
        }

        section("toString-basic");
        StringBuilder toStringSb = new StringBuilder();
        Formatter toStringFmt = new Formatter(toStringSb, Locale.US);
        toStringFmt.format("%s=%d", "count", 7);
        toStringFmt.format(" / %s=%d", "total", 10);
        String rendered = toStringFmt.toString();
        System.out.println("toString() -> " + rendered);
        System.out.println("等价于 out().toString() -> " + rendered.equals(toStringSb.toString()));
        StringBuilder closedTarget = new StringBuilder();
        Formatter closedToStringFmt = new Formatter(closedTarget, Locale.US);
        closedToStringFmt.close();
        try {
            closedToStringFmt.toString();
        } catch (FormatterClosedException e) {
            System.out.println("关闭后 toString -> " + e.getClass().getSimpleName());
        }

        section("format-basic");
        StringBuilder formatSb = new StringBuilder();
        Formatter formatFmt = new Formatter(formatSb, Locale.US);
        Formatter returned = formatFmt.format("%s=%d", "n", 42);
        System.out.println("输出 -> [" + formatSb + "]");
        System.out.println("返回自身 -> " + (returned == formatFmt));
        formatFmt.format(" 多余参数被忽略: %d", 1, 2, 3);
        System.out.println("多余参数 -> [" + formatSb + "]");

        section("format-locale");
        StringBuilder localeOut = new StringBuilder();
        Formatter localeFormatFmt = new Formatter(localeOut, Locale.US);
        localeFormatFmt.format(Locale.GERMANY, "小数=%.1f", 3.5);
        System.out.println("指定区域输出 -> [" + localeOut + "]");
        System.out.println("构造时的 locale() 保持不变 -> " + localeFormatFmt.locale());
        localeFormatFmt.format(Locale.US, " | 千分位=%,d", 1234567);
        System.out.println("切换区域继续格式化 -> [" + localeOut + "]");

        section("format-flags-width");
        StringBuilder flagsOut = new StringBuilder();
        Formatter flagsFmt = new Formatter(flagsOut, Locale.US);
        flagsFmt.format("|%5d|%-5d|%05d|%,d|", 42, 42, 42, 1234567);
        System.out.println("宽度与标志 -> [" + flagsOut + "]");
        flagsOut.setLength(0);
        flagsFmt.format("|%.3f|%8.2f|%,(.2f|", 2.71828, 3.1, -1234.5);
        System.out.println("精度与负数括号 -> [" + flagsOut + "]");

        section("format-errors");
        Formatter errorFmt = new Formatter(new StringBuilder(), Locale.US);
        try {
            errorFmt.format("%d", "不是数字");
        } catch (IllegalFormatException e) {
            System.out.println("类型不匹配 -> " + e.getClass().getSimpleName());
        }
        try {
            errorFmt.format("%d %d", 1);
        } catch (IllegalFormatException e) {
            System.out.println("参数不足 -> " + e.getClass().getSimpleName());
        }
        try {
            errorFmt.format("%q", 1);
        } catch (IllegalFormatException e) {
            System.out.println("未知转换符 -> " + e.getClass().getSimpleName());
        }
        errorFmt.close();
        try {
            errorFmt.format("x");
        } catch (FormatterClosedException e) {
            System.out.println("关闭后 format -> " + e.getClass().getSimpleName());
        }
    }
}
