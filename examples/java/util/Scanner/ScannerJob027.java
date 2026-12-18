import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.CharBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;

// Scanner 成员示例：构造、关闭、分隔符、忽略分隔符查找、各种 hasNext/next 与状态查询
public class ScannerJob027 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class CountingStringReader extends StringReader {
        int closes;

        CountingStringReader(String text) {
            super(text);
        }

        @Override
        public void close() {
            closes++;
            super.close();
        }
    }

    static class FailingReadable implements Readable {
        @Override
        public int read(CharBuffer buffer) throws IOException {
            throw new IOException("模拟读取失败");
        }
    }

    public static void main(String[] args) throws Exception {
        section("class-basic");
        Scanner sc = new Scanner("1 fish 2 fish red fish blue fish").useDelimiter("\\s*fish\\s*");
        System.out.println(sc.nextInt());
        System.out.println(sc.nextInt());
        System.out.println(sc.next());
        System.out.println(sc.next());
        sc.close();

        section("class-find");
        Scanner finder = new Scanner("1 fish 2 fish red fish blue fish");
        finder.findInLine("(\\d+) fish (\\d+) fish (\\w+) fish (\\w+)");
        MatchResult found = finder.match();
        System.out.println(found.group(1));
        System.out.println(found.group(2));
        System.out.println(found.group(3));
        System.out.println(found.group(4));
        finder.close();

        section("class-file-loop");
        Scanner numbers = new Scanner("10 20 30");
        long total = 0;
        while (numbers.hasNextLong()) {
            total += numbers.nextLong();
        }
        System.out.println("文件式循环求和: " + total);
        numbers.close();

        section("constructors-string");
        Scanner fromString = new Scanner("10 apple 2.5");
        System.out.println("nextInt: " + fromString.nextInt());
        System.out.println("next: " + fromString.next());
        System.out.println("nextDouble: " + fromString.nextDouble());
        fromString.close();

        section("constructors-stream");
        InputStream in = new ByteArrayInputStream("hello 42".getBytes(StandardCharsets.UTF_8));
        Scanner fromStream = new Scanner(in);
        System.out.println("InputStream: " + fromStream.next() + " / " + fromStream.nextInt());
        fromStream.close();
        InputStream chinese = new ByteArrayInputStream("中文".getBytes("UTF-8"));
        Scanner fromStreamCharset = new Scanner(chinese, "UTF-8");
        System.out.println("InputStream+UTF-8: " + fromStreamCharset.next());
        fromStreamCharset.close();

        section("constructors-readable");
        Scanner fromReader = new Scanner(new StringReader("readable 7"));
        System.out.println("Readable: " + fromReader.next() + " / " + fromReader.nextInt());
        fromReader.close();
        ReadableByteChannel channel = Channels.newChannel(new ByteArrayInputStream("channel 8".getBytes(StandardCharsets.UTF_8)));
        Scanner fromChannel = new Scanner(channel);
        System.out.println("ReadableByteChannel: " + fromChannel.next() + " / " + fromChannel.nextInt());
        fromChannel.close();
        ReadableByteChannel chineseChannel = Channels.newChannel(new ByteArrayInputStream("数据".getBytes("UTF-8")));
        Scanner fromChannelCharset = new Scanner(chineseChannel, "UTF-8");
        System.out.println("ReadableByteChannel+UTF-8: " + fromChannelCharset.next());
        fromChannelCharset.close();

        section("constructors-file");
        Path file = Files.createTempFile("scanner-job027-", ".txt");
        try {
            Files.write(file, "file 7".getBytes(StandardCharsets.UTF_8));
            Scanner fromFile = new Scanner(file.toFile());
            System.out.println("File: " + fromFile.next() + " / " + fromFile.nextInt());
            fromFile.close();
            Files.write(file, "中文 8".getBytes("UTF-8"));
            Scanner fromFileCharset = new Scanner(file.toFile(), "UTF-8");
            System.out.println("File+UTF-8: " + fromFileCharset.next() + " / " + fromFileCharset.nextInt());
            fromFileCharset.close();
            Files.write(file, "path 9".getBytes(StandardCharsets.UTF_8));
            Scanner fromPath = new Scanner(file);
            System.out.println("Path: " + fromPath.next() + " / " + fromPath.nextInt());
            fromPath.close();
            Files.write(file, "路径 10".getBytes("UTF-8"));
            Scanner fromPathCharset = new Scanner(file, "UTF-8");
            System.out.println("Path+UTF-8: " + fromPathCharset.next() + " / " + fromPathCharset.nextInt());
            fromPathCharset.close();
        } finally {
            Files.deleteIfExists(file);
        }

        section("constructors-exceptions");
        Path missing = Files.createTempFile("scanner-job027-missing-", ".txt");
        Files.delete(missing);
        try {
            new Scanner(missing.toFile());
        } catch (FileNotFoundException e) {
            System.out.println("不存在的 File: " + e.getClass().getSimpleName());
        }
        try {
            new Scanner(missing);
        } catch (IOException e) {
            System.out.println("不存在的 Path: 抛出 IOException");
        }
        try {
            new Scanner(new ByteArrayInputStream("x".getBytes(StandardCharsets.UTF_8)), "NoSuchCharsetXYZ");
        } catch (IllegalArgumentException e) {
            System.out.println("未知字符集: " + e.getClass().getSimpleName());
        }
        try {
            new Scanner((String) null);
        } catch (NullPointerException e) {
            System.out.println("source 为 null: " + e.getClass().getSimpleName());
        }

        section("close-basic");
        CountingStringReader reader = new CountingStringReader("a b");
        Scanner closable = new Scanner(reader);
        System.out.println("关闭前 next: " + closable.next());
        closable.close();
        System.out.println("底层 close 次数: " + reader.closes);
        closable.close();
        System.out.println("再次 close 后底层次数: " + reader.closes);
        try {
            closable.hasNext();
        } catch (IllegalStateException e) {
            System.out.println("关闭后 hasNext: " + e.getClass().getSimpleName());
        }
        try {
            closable.next();
        } catch (IllegalStateException e) {
            System.out.println("关闭后 next: " + e.getClass().getSimpleName());
        }

        section("delimiter-basic");
        Scanner delim = new Scanner("a,b,c");
        System.out.println("默认分隔符: " + delim.delimiter().pattern());
        delim.useDelimiter(",");
        System.out.println("修改后: " + delim.delimiter().pattern());
        System.out.println("分隔后的 token: " + delim.next() + " / " + delim.next() + " / " + delim.next());
        delim.close();

        section("findInLine-basic");
        Scanner inline = new Scanner("id=42;name=alice;rest\nnext line");
        System.out.println("找 id: " + inline.findInLine("id=(\\d+)"));
        System.out.println("继续找 name: " + inline.findInLine("name=(\\w+)"));
        System.out.println("找不到: " + inline.findInLine("missing"));
        System.out.println("位置未前进，next(): [" + inline.next() + "]");
        Scanner multiline = new Scanner("first\nsecond");
        System.out.println("当前行没有 second: " + multiline.findInLine("second"));
        System.out.println("不前进，nextLine(): " + multiline.nextLine());
        System.out.println("下一行再找: " + multiline.findInLine("second"));

        section("findInLine-closed");
        Scanner closedInline = new Scanner("abc");
        closedInline.close();
        try {
            closedInline.findInLine("a");
        } catch (IllegalStateException e) {
            System.out.println("关闭后 findInLine: " + e.getClass().getSimpleName());
        }

        section("findWithinHorizon-basic");
        Scanner horizon = new Scanner("abc 123 def 456");
        System.out.println("horizon=10: " + horizon.findWithinHorizon("\\d+", 10));
        System.out.println("horizon=0 不限: " + horizon.findWithinHorizon("\\d+", 0));
        System.out.println("到底后: " + horizon.findWithinHorizon("\\d+", 0));
        Scanner clipped = new Scanner("abc 123");
        System.out.println("horizon=5 被截断: " + clipped.findWithinHorizon("\\d+", 5));
        System.out.println("horizon=4 够不着: " + new Scanner("abc 123").findWithinHorizon("\\d+", 4));

        section("findWithinHorizon-exceptions");
        try {
            new Scanner("abc").findWithinHorizon("a", -1);
        } catch (IllegalArgumentException e) {
            System.out.println("horizon 为负: " + e.getClass().getSimpleName());
        }
        Scanner closedHorizon = new Scanner("abc");
        closedHorizon.close();
        try {
            closedHorizon.findWithinHorizon("a", 0);
        } catch (IllegalStateException e) {
            System.out.println("关闭后: " + e.getClass().getSimpleName());
        }

        section("hasNext-basic");
        Scanner has = new Scanner("one two");
        System.out.println("hasNext: " + has.hasNext());
        System.out.println("再调仍不前进: " + has.hasNext());
        System.out.println("next: " + has.next());
        System.out.println("hasNext: " + has.hasNext());
        System.out.println("next: " + has.next());
        System.out.println("结束 hasNext: " + has.hasNext());

        section("hasNext-pattern");
        Scanner pattern = new Scanner("abc 123");
        System.out.println("hasNext(\"[a-z]+\"): " + pattern.hasNext("[a-z]+"));
        System.out.println("next: " + pattern.next());
        System.out.println("hasNext(\"[a-z]+\"): " + pattern.hasNext("[a-z]+"));
        System.out.println("hasNext(\"\\\\d+\"): " + pattern.hasNext("\\d+"));
        System.out.println("hasNext(Pattern): " + pattern.hasNext(Pattern.compile("\\d+")));
        System.out.println("next: " + pattern.next());

        section("hasNext-closed");
        Scanner closedHasNext = new Scanner("x");
        closedHasNext.close();
        try {
            closedHasNext.hasNext();
        } catch (IllegalStateException e) {
            System.out.println("关闭后 hasNext: " + e.getClass().getSimpleName());
        }
        try {
            closedHasNext.hasNext("x");
        } catch (IllegalStateException e) {
            System.out.println("关闭后 hasNext(String): " + e.getClass().getSimpleName());
        }

        section("hasNextBigDecimal-basic");
        Scanner decimal = new Scanner("1.25 x 3e2");
        System.out.println("1.25: " + decimal.hasNextBigDecimal());
        System.out.println("nextBigDecimal: " + decimal.nextBigDecimal());
        System.out.println("x: " + decimal.hasNextBigDecimal());
        System.out.println("跳过 x: " + decimal.next());
        System.out.println("3e2: " + decimal.hasNextBigDecimal());
        System.out.println("nextBigDecimal: " + decimal.nextBigDecimal());
        System.out.println("末尾: " + decimal.hasNextBigDecimal());

        section("hasNextBigDecimal-closed");
        Scanner closedDecimal = new Scanner("1");
        closedDecimal.close();
        try {
            closedDecimal.hasNextBigDecimal();
        } catch (IllegalStateException e) {
            System.out.println("关闭后: " + e.getClass().getSimpleName());
        }

        section("hasNextBigInteger-basic");
        Scanner bigInteger = new Scanner("123456789012345678901234567890 ff zz");
        System.out.println("十进制: " + bigInteger.hasNextBigInteger());
        System.out.println("nextBigInteger: " + bigInteger.nextBigInteger());
        System.out.println("默认十进制下的 ff: " + bigInteger.hasNextBigInteger());
        System.out.println("十六进制的 ff: " + bigInteger.hasNextBigInteger(16));
        System.out.println("nextBigInteger(16): " + bigInteger.nextBigInteger(16));
        System.out.println("十六进制下的 zz: " + bigInteger.hasNextBigInteger(16));

        section("hasNextBigInteger-closed");
        Scanner closedBigInteger = new Scanner("1");
        closedBigInteger.close();
        try {
            closedBigInteger.hasNextBigInteger();
        } catch (IllegalStateException e) {
            System.out.println("关闭后: " + e.getClass().getSimpleName());
        }

        section("hasNextBoolean-basic");
        Scanner boolScanner = new Scanner("true FALSE True maybe");
        System.out.println("true: " + boolScanner.hasNextBoolean());
        System.out.println("next: " + boolScanner.next());
        System.out.println("FALSE: " + boolScanner.hasNextBoolean());
        System.out.println("next: " + boolScanner.next());
        System.out.println("True: " + boolScanner.hasNextBoolean());
        System.out.println("next: " + boolScanner.next());
        System.out.println("maybe: " + boolScanner.hasNextBoolean());

        section("hasNextBoolean-closed");
        Scanner closedBoolean = new Scanner("true");
        closedBoolean.close();
        try {
            closedBoolean.hasNextBoolean();
        } catch (IllegalStateException e) {
            System.out.println("关闭后: " + e.getClass().getSimpleName());
        }

        section("hasNextByte-basic");
        Scanner byteScanner = new Scanner("127 -128 128 7f");
        System.out.println("127: " + byteScanner.hasNextByte());
        System.out.println("nextByte: " + byteScanner.nextByte());
        System.out.println("-128: " + byteScanner.hasNextByte());
        System.out.println("nextByte: " + byteScanner.nextByte());
        System.out.println("128: " + byteScanner.hasNextByte());
        System.out.println("跳过 128: " + byteScanner.next());
        System.out.println("十六进制 7f: " + byteScanner.hasNextByte(16));
        System.out.println("nextByte(16): " + byteScanner.nextByte(16));

        section("hasNextByte-closed");
        Scanner closedByte = new Scanner("1");
        closedByte.close();
        try {
            closedByte.hasNextByte();
        } catch (IllegalStateException e) {
            System.out.println("关闭后: " + e.getClass().getSimpleName());
        }

        section("hasNextDouble-basic");
        Scanner doubleScanner = new Scanner("3.14 NaN abc");
        System.out.println("3.14: " + doubleScanner.hasNextDouble());
        System.out.println("nextDouble: " + doubleScanner.nextDouble());
        System.out.println("NaN: " + doubleScanner.hasNextDouble());
        double nan = doubleScanner.nextDouble();
        System.out.println("解析为 NaN: " + Double.isNaN(nan));
        System.out.println("abc: " + doubleScanner.hasNextDouble());

        section("hasNextDouble-closed");
        Scanner closedDouble = new Scanner("1.0");
        closedDouble.close();
        try {
            closedDouble.hasNextDouble();
        } catch (IllegalStateException e) {
            System.out.println("关闭后: " + e.getClass().getSimpleName());
        }

        section("hasNextFloat-basic");
        Scanner floatScanner = new Scanner("2.5 -1.5 abc");
        System.out.println("2.5: " + floatScanner.hasNextFloat());
        System.out.println("nextFloat: " + floatScanner.nextFloat());
        System.out.println("-1.5: " + floatScanner.hasNextFloat());
        System.out.println("nextFloat: " + floatScanner.nextFloat());
        System.out.println("abc: " + floatScanner.hasNextFloat());

        section("hasNextFloat-closed");
        Scanner closedFloat = new Scanner("1.0");
        closedFloat.close();
        try {
            closedFloat.hasNextFloat();
        } catch (IllegalStateException e) {
            System.out.println("关闭后: " + e.getClass().getSimpleName());
        }

        section("hasNextInt-basic");
        Scanner intScanner = new Scanner("42 -7 ff g");
        System.out.println("42: " + intScanner.hasNextInt());
        System.out.println("nextInt: " + intScanner.nextInt());
        System.out.println("-7: " + intScanner.hasNextInt());
        System.out.println("nextInt: " + intScanner.nextInt());
        System.out.println("默认十进制下的 ff: " + intScanner.hasNextInt());
        System.out.println("十六进制的 ff: " + intScanner.hasNextInt(16));
        System.out.println("nextInt(16): " + intScanner.nextInt(16));
        System.out.println("十六进制下的 g: " + intScanner.hasNextInt(16));

        section("hasNextInt-closed");
        Scanner closedInt = new Scanner("1");
        closedInt.close();
        try {
            closedInt.hasNextInt();
        } catch (IllegalStateException e) {
            System.out.println("关闭后: " + e.getClass().getSimpleName());
        }

        section("hasNextLine-basic");
        Scanner lineScanner = new Scanner("line1\nline2");
        System.out.println("第一行: " + lineScanner.hasNextLine());
        System.out.println("再调不前进: " + lineScanner.hasNextLine());
        System.out.println("nextLine: " + lineScanner.nextLine());
        System.out.println("第二行: " + lineScanner.hasNextLine());
        System.out.println("nextLine: " + lineScanner.nextLine());
        System.out.println("结束: " + lineScanner.hasNextLine());

        section("hasNextLine-closed");
        Scanner closedLine = new Scanner("a");
        closedLine.close();
        try {
            closedLine.hasNextLine();
        } catch (IllegalStateException e) {
            System.out.println("关闭后: " + e.getClass().getSimpleName());
        }

        section("hasNextLong-basic");
        Scanner longScanner = new Scanner("9223372036854775807 9223372036854775808 ff");
        System.out.println("最大值: " + longScanner.hasNextLong());
        System.out.println("nextLong: " + longScanner.nextLong());
        System.out.println("超出范围: " + longScanner.hasNextLong());
        System.out.println("跳过溢出值: " + longScanner.next());
        System.out.println("十六进制 ff: " + longScanner.hasNextLong(16));
        System.out.println("nextLong(16): " + longScanner.nextLong(16));

        section("hasNextLong-closed");
        Scanner closedLong = new Scanner("1");
        closedLong.close();
        try {
            closedLong.hasNextLong();
        } catch (IllegalStateException e) {
            System.out.println("关闭后: " + e.getClass().getSimpleName());
        }

        section("hasNextShort-basic");
        Scanner shortScanner = new Scanner("32767 -32768 32768 7fff");
        System.out.println("32767: " + shortScanner.hasNextShort());
        System.out.println("nextShort: " + shortScanner.nextShort());
        System.out.println("-32768: " + shortScanner.hasNextShort());
        System.out.println("nextShort: " + shortScanner.nextShort());
        System.out.println("32768: " + shortScanner.hasNextShort());
        System.out.println("跳过 32768: " + shortScanner.next());
        System.out.println("十六进制 7fff: " + shortScanner.hasNextShort(16));
        System.out.println("nextShort(16): " + shortScanner.nextShort(16));

        section("hasNextShort-closed");
        Scanner closedShort = new Scanner("1");
        closedShort.close();
        try {
            closedShort.hasNextShort();
        } catch (IllegalStateException e) {
            System.out.println("关闭后: " + e.getClass().getSimpleName());
        }

        section("ioException-basic");
        Scanner ok = new Scanner("ok");
        System.out.println("正常输入无异常: " + ok.ioException());
        ok.close();
        Scanner broken = new Scanner(new FailingReadable());
        System.out.println("读取失败后 hasNext: " + broken.hasNext());
        IOException failure = broken.ioException();
        System.out.println("ioException 消息: " + (failure == null ? "null" : failure.getMessage()));

        section("locale-basic");
        Scanner localized = new Scanner("x");
        System.out.println("初始是默认 FORMAT locale: " + localized.locale().equals(Locale.getDefault(Locale.Category.FORMAT)));
        localized.useLocale(Locale.GERMANY);
        System.out.println("设置后: " + localized.locale());
        localized.close();

        section("match-basic");
        Scanner matchScanner = new Scanner("id=42 name=alice");
        try {
            matchScanner.match();
        } catch (IllegalStateException e) {
            System.out.println("还没有匹配结果: " + e.getClass().getSimpleName());
        }
        System.out.println("findInLine: " + matchScanner.findInLine("id=(\\d+)"));
        MatchResult matchResult = matchScanner.match();
        System.out.println("group(): " + matchResult.group());
        System.out.println("group(1): " + matchResult.group(1));
        System.out.println("groupCount: " + matchResult.groupCount());
        System.out.println("start/end: " + matchResult.start() + "/" + matchResult.end());
        System.out.println("失败的查找: " + matchScanner.findInLine("zzz"));
        try {
            matchScanner.match();
        } catch (IllegalStateException e) {
            System.out.println("失败后 match(): " + e.getClass().getSimpleName());
        }

        section("match-next");
        Scanner afterNext = new Scanner("123 abc");
        System.out.println("nextInt: " + afterNext.nextInt());
        System.out.println("nextInt 后 match().group(): " + afterNext.match().group());

        section("next-basic");
        Scanner tokens = new Scanner("  hello   world\t!");
        System.out.println("1: [" + tokens.next() + "]");
        System.out.println("2: [" + tokens.next() + "]");
        System.out.println("3: [" + tokens.next() + "]");
        try {
            tokens.next();
        } catch (NoSuchElementException e) {
            System.out.println("耗尽: " + e.getClass().getSimpleName());
        }
        try {
            new Scanner("").next();
        } catch (NoSuchElementException e) {
            System.out.println("空输入: " + e.getClass().getSimpleName());
        }

        section("next-pattern");
        Scanner patternNext = new Scanner("abc 123 def");
        System.out.println("next(\"[a-z]+\"): " + patternNext.next("[a-z]+"));
        try {
            patternNext.next("[a-z]+");
        } catch (InputMismatchException e) {
            System.out.println("token 不匹配: " + e.getClass().getSimpleName());
        }
        System.out.println("失败不前进，next(): " + patternNext.next());
        System.out.println("next(Pattern): " + patternNext.next(Pattern.compile("[a-z]+")));

        section("next-closed");
        Scanner closedNext = new Scanner("a");
        closedNext.close();
        try {
            closedNext.next();
        } catch (IllegalStateException e) {
            System.out.println("关闭后 next: " + e.getClass().getSimpleName());
        }

        section("nextBigDecimal-basic");
        Scanner bigDecimal = new Scanner("123.45 2e3 x");
        System.out.println("1: " + bigDecimal.nextBigDecimal().toPlainString());
        System.out.println("2: " + bigDecimal.nextBigDecimal().toPlainString());
        try {
            bigDecimal.nextBigDecimal();
        } catch (InputMismatchException e) {
            System.out.println("非数字: " + e.getClass().getSimpleName());
        }
        System.out.println("失败后 token 仍在: " + bigDecimal.next());
        try {
            bigDecimal.nextBigDecimal();
        } catch (NoSuchElementException e) {
            System.out.println("输入耗尽: " + e.getClass().getSimpleName());
        }
        Scanner closedBigDecimal = new Scanner("1");
        closedBigDecimal.close();
        try {
            closedBigDecimal.nextBigDecimal();
        } catch (IllegalStateException e) {
            System.out.println("关闭后: " + e.getClass().getSimpleName());
        }

        section("nextBigInteger-basic");
        Scanner bigIntNext = new Scanner("123456789012345678901234567890 ff xyz");
        System.out.println("默认十进制: " + bigIntNext.nextBigInteger());
        System.out.println("十六进制 ff: " + bigIntNext.nextBigInteger(16));
        try {
            bigIntNext.nextBigInteger();
        } catch (InputMismatchException e) {
            System.out.println("非整数: " + e.getClass().getSimpleName());
        }
        try {
            new Scanner("").nextBigInteger();
        } catch (NoSuchElementException e) {
            System.out.println("输入耗尽: " + e.getClass().getSimpleName());
        }
        Scanner closedBigInt = new Scanner("1");
        closedBigInt.close();
        try {
            closedBigInt.nextBigInteger();
        } catch (IllegalStateException e) {
            System.out.println("关闭后: " + e.getClass().getSimpleName());
        }
    }
}
