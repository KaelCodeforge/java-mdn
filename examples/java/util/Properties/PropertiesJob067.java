import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.InvalidPropertiesFormatException;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.TreeSet;

/** Properties 的读取、默认值链、保存与 XML 读写示例（job067） */
public class PropertiesJob067 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static List<String> nonCommentLines(String text) {
        List<String> lines = new ArrayList<>();
        for (String line : text.split("\\r?\\n")) {
            if (!line.startsWith("#") && !line.isEmpty()) {
                lines.add(line);
            }
        }
        Collections.sort(lines);
        return lines;
    }

    public static void main(String[] args) throws Exception {
        section("class-overview");
        Properties app = new Properties();
        app.setProperty("app.name", "demo");
        app.setProperty("app.version", "1.0");
        System.out.println("getProperty(\"app.name\") -> " + app.getProperty("app.name"));
        System.out.println("getProperty(\"missing\") -> " + app.getProperty("missing"));
        System.out.println("getProperty(\"missing\", \"fallback\") -> " + app.getProperty("missing", "fallback"));
        Properties withDefaults = new Properties(app);
        System.out.println("有默认值表的子表查 app.name -> " + withDefaults.getProperty("app.name"));
        System.out.println("子表自身 size -> " + withDefaults.size() + "，默认值表 size -> " + app.size());

        section("constructors-empty");
        Properties ctorEmpty = new Properties();
        System.out.println("new Properties() 为空: " + ctorEmpty.isEmpty());
        System.out.println("查不到的键: " + ctorEmpty.getProperty("any"));

        section("constructors-defaults");
        Properties ctorParent = new Properties();
        ctorParent.setProperty("shared", "from-parent");
        ctorParent.setProperty("onlyParent", "parent-value");
        Properties ctorChild = new Properties(ctorParent);
        ctorChild.setProperty("shared", "from-child");
        ctorChild.setProperty("onlyChild", "child-value");
        System.out.println("子表优先: " + ctorChild.getProperty("shared"));
        System.out.println("子表没有时查默认表: " + ctorChild.getProperty("onlyParent"));
        System.out.println("都找不到: " + ctorChild.getProperty("none"));
        System.out.println("size 只算子表自身: " + ctorChild.size());

        section("defaults-field");
        Properties defaultsParent = new Properties();
        defaultsParent.setProperty("fromDefaults", "yes");
        class ExposedProperties extends Properties {
            ExposedProperties(Properties defaults) {
                super(defaults);
            }

            Properties defaultsField() {
                return defaults;
            }
        }
        ExposedProperties defaultsChild = new ExposedProperties(defaultsParent);
        System.out.println("defaults 字段就是传入的默认表: " + (defaultsChild.defaultsField() == defaultsParent));
        System.out.println("类型是 Properties: " + defaultsChild.defaultsField().getClass().getSimpleName());
        System.out.println("通过默认表查到: " + defaultsChild.defaultsField().getProperty("fromDefaults"));

        section("getProperty-single");
        Properties getOne = new Properties();
        getOne.setProperty("color", "blue");
        System.out.println("存在 -> " + getOne.getProperty("color"));
        System.out.println("不存在 -> " + getOne.getProperty("size"));
        getOne.put("number", 42);
        System.out.println("值不是 String 视为未找到 -> " + getOne.getProperty("number"));
        Properties getParent = new Properties();
        getParent.setProperty("region", "north");
        getParent.setProperty("owner", "ops");
        Properties getGrand = new Properties(getParent);
        getGrand.setProperty("region", "global");
        Properties getChild = new Properties(getGrand);
        getChild.setProperty("name", "leaf");
        System.out.println("自身 -> " + getChild.getProperty("name"));
        System.out.println("父表覆盖祖先表 -> " + getChild.getProperty("region"));
        System.out.println("递归查到祖先表 -> " + getChild.getProperty("owner"));

        section("getProperty-default");
        Properties getDefault = new Properties();
        getDefault.setProperty("mode", "fast");
        System.out.println("存在 -> " + getDefault.getProperty("mode", "slow"));
        System.out.println("不存在 -> " + getDefault.getProperty("missing", "slow"));
        Properties getDefaultChild = new Properties(getDefault);
        System.out.println("默认表里有 -> " + getDefaultChild.getProperty("mode", "slow"));
        System.out.println("默认值可以是 null -> " + getDefault.getProperty("missing", null));

        section("setProperty-basic");
        Properties setProps = new Properties();
        Object first = setProps.setProperty("lang", "zh");
        Object second = setProps.setProperty("lang", "en");
        System.out.println("首次返回 -> " + first);
        System.out.println("覆盖返回旧值 -> " + second);
        System.out.println("返回类型是 -> " + second.getClass().getSimpleName());
        System.out.println("当前值 -> " + setProps.getProperty("lang"));
        Properties setInherited = new Properties(setProps);
        System.out.println("键只在默认表里时 setProperty 返回 -> " + setInherited.setProperty("lang", "de"));
        System.out.println("默认表未被改动: " + setProps.getProperty("lang"));

        section("propertyNames-basic");
        Properties namesDefaults = new Properties();
        namesDefaults.setProperty("c", "3");
        namesDefaults.setProperty("a", "0");
        Properties namesChild = new Properties(namesDefaults);
        namesChild.setProperty("b", "2");
        namesChild.setProperty("a", "1");
        List<String> nameList = new ArrayList<>();
        for (Enumeration<?> e = namesChild.propertyNames(); e.hasMoreElements(); ) {
            nameList.add((String) e.nextElement());
        }
        Collections.sort(nameList);
        System.out.println("包含自身与默认表的键并去重 -> " + nameList);
        System.out.println("枚举元素的类型 -> " + namesChild.propertyNames().nextElement().getClass().getSimpleName());

        section("propertyNames-non-string");
        Properties badNames = new Properties();
        badNames.put(1, "one");
        try {
            badNames.propertyNames();
        } catch (ClassCastException e) {
            System.out.println("非 String 键 -> " + e.getClass().getSimpleName());
        }
        Properties badNameDefaults = new Properties();
        badNameDefaults.put(2, "two");
        Properties badNameChild = new Properties(badNameDefaults);
        badNameChild.setProperty("ok", "yes");
        try {
            badNameChild.propertyNames();
        } catch (ClassCastException e) {
            System.out.println("默认表里有非 String 键 -> " + e.getClass().getSimpleName());
        }

        section("stringPropertyNames-basic");
        Properties strDefaults = new Properties();
        strDefaults.setProperty("host", "default-host");
        strDefaults.setProperty("timeout", "30");
        strDefaults.put(9, "nine");
        Properties strChild = new Properties(strDefaults);
        strChild.setProperty("host", "localhost");
        strChild.setProperty("port", "8080");
        strChild.put("count", 3);
        strChild.put(7, "seven");
        System.out.println("stringPropertyNames -> " + new TreeSet<>(strChild.stringPropertyNames()));
        Set<String> strNameSet = strChild.stringPropertyNames();
        strChild.setProperty("later", "yes");
        System.out.println("之后新增属性，已取出的 Set 不变 -> " + new TreeSet<>(strNameSet));
        strNameSet.remove("port");
        System.out.println("从 Set 删除后 Properties 仍保留 -> " + strChild.getProperty("port"));

        section("list-stream");
        Properties listProps = new Properties();
        listProps.setProperty("alpha", "1");
        listProps.setProperty("beta", "2");
        listProps.setProperty("long", "01234567890123456789012345678901234567890123456789");
        ByteArrayOutputStream listBytes = new ByteArrayOutputStream();
        PrintStream listOut = new PrintStream(listBytes, true, "UTF-8");
        listProps.list(listOut);
        listOut.flush();
        for (String line : nonCommentLines(listBytes.toString("UTF-8"))) {
            System.out.println(line);
        }

        section("list-writer");
        Properties listWriterProps = new Properties();
        listWriterProps.setProperty("k", "v");
        StringWriter listSw = new StringWriter();
        PrintWriter listPw = new PrintWriter(listSw);
        listWriterProps.list(listPw);
        listPw.flush();
        for (String line : nonCommentLines(listSw.toString())) {
            System.out.println(line);
        }

        section("list-non-string");
        Properties listBadKey = new Properties();
        listBadKey.put(1, "x");
        try {
            listBadKey.list(new PrintStream(new ByteArrayOutputStream()));
        } catch (ClassCastException e) {
            System.out.println("非 String 键（PrintStream）-> " + e.getClass().getSimpleName());
        }
        try {
            listBadKey.list(new PrintWriter(new StringWriter()));
        } catch (ClassCastException e) {
            System.out.println("非 String 键（PrintWriter）-> " + e.getClass().getSimpleName());
        }
        Properties listBadValue = new Properties();
        listBadValue.put("k", 42);
        try {
            listBadValue.list(new PrintStream(new ByteArrayOutputStream()));
        } catch (ClassCastException e) {
            System.out.println("非 String 值 -> " + e.getClass().getSimpleName());
        }

        section("load-reader-basic");
        String loadText = "# comment\n"
                + "! also comment\n"
                + "\n"
                + "name = demo\n"
                + "color:blue\n"
                + "spaced    value with spaces  \n"
                + "empty\n"
                + "continued = one, \\\n"
                + "    two, \\\n"
                + "    three\n"
                + "escaped\\:\\=key = value\n"
                + "unicode = \\u4e2d\\u6587\n";
        Properties loaded = new Properties();
        loaded.load(new StringReader(loadText));
        List<String> loadedKeys = new ArrayList<>(loaded.stringPropertyNames());
        Collections.sort(loadedKeys);
        for (String k : loadedKeys) {
            System.out.println("[" + k + "] = [" + loaded.getProperty(k) + "]");
        }

        section("load-input-stream");
        String streamText = "name = demo\nraw = caf\u00e9\nunicode = \\u4e2d\\u6587\n";
        byte[] latin1Bytes = streamText.getBytes("ISO-8859-1");
        Properties loadedStream = new Properties();
        loadedStream.load(new ByteArrayInputStream(latin1Bytes));
        List<String> loadedStreamKeys = new ArrayList<>(loadedStream.stringPropertyNames());
        Collections.sort(loadedStreamKeys);
        for (String k : loadedStreamKeys) {
            System.out.println("[" + k + "] = [" + loadedStream.getProperty(k) + "]");
        }

        section("load-stream-open");
        class TrackingReader extends FilterReader {
            boolean closed = false;

            TrackingReader(Reader in) {
                super(in);
            }

            @Override
            public void close() throws IOException {
                closed = true;
                super.close();
            }
        }
        TrackingReader loadTracking = new TrackingReader(new StringReader("a=1\n"));
        Properties loadOpen = new Properties();
        loadOpen.load(loadTracking);
        System.out.println("解析结果 a -> " + loadOpen.getProperty("a"));
        System.out.println("load 后流仍打开: " + !loadTracking.closed);

        section("load-errors");
        Properties loadBadUnicode = new Properties();
        try {
            loadBadUnicode.load(new StringReader("bad = \\u12G4\n"));
        } catch (IllegalArgumentException e) {
            System.out.println("非法 Unicode 转义 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        class FailingReader extends Reader {
            @Override
            public int read(char[] cbuf, int off, int len) throws IOException {
                throw new IOException("read failed");
            }

            @Override
            public void close() throws IOException {
            }
        }
        Properties loadIo = new Properties();
        try {
            loadIo.load(new FailingReader());
        } catch (IOException e) {
            System.out.println("底层读取失败 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        section("loadFromXML-basic");
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
                + "<!DOCTYPE properties SYSTEM \"http://java.sun.com/dtd/properties.dtd\">\n"
                + "<properties version=\"1.0\">\n"
                + "<comment>demo</comment>\n"
                + "<entry key=\"color\">blue</entry>\n"
                + "<entry key=\"count\">3</entry>\n"
                + "</properties>\n";
        final boolean[] xmlClosed = {false};
        ByteArrayInputStream loadXmlIn = new ByteArrayInputStream(xml.getBytes("UTF-8")) {
            @Override
            public void close() throws IOException {
                xmlClosed[0] = true;
                super.close();
            }
        };
        Properties loadedXml = new Properties();
        loadedXml.loadFromXML(loadXmlIn);
        System.out.println("解析结果 color -> " + loadedXml.getProperty("color"));
        System.out.println("解析结果 count -> " + loadedXml.getProperty("count"));
        System.out.println("loadFromXML 会关闭流: " + xmlClosed[0]);

        section("loadFromXML-errors");
        Properties xmlBad = new Properties();
        try {
            xmlBad.loadFromXML(new ByteArrayInputStream("<not-properties/>".getBytes("UTF-8")));
        } catch (InvalidPropertiesFormatException e) {
            System.out.println("不符合规定格式 -> " + e.getClass().getSimpleName());
        }
        try {
            xmlBad.loadFromXML(null);
        } catch (NullPointerException e) {
            System.out.println("inputStream 为 null -> " + e.getClass().getSimpleName());
        }
        String badEncodingXml = "<?xml version=\"1.0\" encoding=\"X-NOT-SUPPORTED\"?>\n"
                + "<!DOCTYPE properties SYSTEM \"http://java.sun.com/dtd/properties.dtd\">\n"
                + "<properties version=\"1.0\"><entry key=\"a\">1</entry></properties>";
        try {
            xmlBad.loadFromXML(new ByteArrayInputStream(badEncodingXml.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException e) {
            System.out.println("不支持的编码声明 -> " + e.getClass().getSimpleName());
        } catch (IOException e) {
            System.out.println("不支持的编码声明(IOException) -> " + e.getClass().getSimpleName());
        }

        section("save-basic");
        Properties saveProps = new Properties();
        saveProps.setProperty("user", "alice");
        saveProps.setProperty("role", "admin");
        ByteArrayOutputStream saveOut = new ByteArrayOutputStream();
        saveProps.save(saveOut, "saved config");
        String saveText = saveOut.toString("ISO-8859-1");
        System.out.println("注释行存在: " + saveText.contains("#saved config"));
        for (String line : nonCommentLines(saveText)) {
            System.out.println(line);
        }

        section("save-suppress");
        Properties saveSilent = new Properties();
        saveSilent.setProperty("a", "1");
        OutputStream failingOut = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                throw new IOException("write failed");
            }
        };
        saveSilent.save(failingOut, "demo");
        System.out.println("save 吞掉 IOException，调用正常返回");

        section("save-non-string");
        Properties saveBad = new Properties();
        saveBad.put(1, "x");
        try {
            saveBad.save(new ByteArrayOutputStream(), "demo");
        } catch (ClassCastException e) {
            System.out.println("非 String 键 -> " + e.getClass().getSimpleName());
        }

        section("store-writer");
        Properties storeWriterDefaults = new Properties();
        storeWriterDefaults.setProperty("onlyDefault", "1");
        Properties storeWriterChild = new Properties(storeWriterDefaults);
        storeWriterChild.setProperty("a key", " leading space");
        storeWriterChild.setProperty("special=:#!", "value");
        StringWriter storeSw = new StringWriter();
        storeWriterChild.store(storeSw, "my comment");
        String stored = storeSw.toString();
        System.out.println("注释写入: " + stored.contains("#my comment"));
        for (String line : nonCommentLines(stored)) {
            System.out.println(line);
        }
        System.out.println("默认表的属性不写入: " + !stored.contains("onlyDefault"));
        StringWriter storeSw2 = new StringWriter();
        storeWriterChild.store(storeSw2, "line1\nline2");
        String stored2 = storeSw2.toString();
        System.out.println("多行注释每行都加 #: " + (stored2.contains("#line1") && stored2.contains("#line2")));
        storeSw.write("tail");
        System.out.println("store 后流仍打开: " + storeSw.toString().endsWith("tail"));

        section("store-output-stream");
        Properties storeOutProps = new Properties();
        storeOutProps.setProperty("greeting", "\u4e2d\u6587");
        ByteArrayOutputStream storeBytes = new ByteArrayOutputStream();
        storeOutProps.store(storeBytes, null);
        String storeOutText = storeBytes.toString("ISO-8859-1");
        System.out.println("Latin-1 之外的字符转义: " + storeOutText.contains("greeting=\\u4E2D\\u6587"));
        System.out.println("comments 为 null 时不写 #null: " + !storeOutText.contains("#null"));
        Properties storeOutReload = new Properties();
        storeOutReload.load(new ByteArrayInputStream(storeOutText.getBytes("ISO-8859-1")));
        System.out.println("load 回来: " + storeOutReload.getProperty("greeting"));
        ByteArrayOutputStream storeFlushed = new ByteArrayOutputStream();
        storeOutProps.store(storeFlushed, "c");
        System.out.println("store 返回前已 flush: " + (storeFlushed.size() > 0));

        section("store-errors");
        Properties storeErr = new Properties();
        storeErr.setProperty("ok", "1");
        try {
            storeErr.store((java.io.Writer) null, "demo");
        } catch (NullPointerException e) {
            System.out.println("writer 为 null -> " + e.getClass().getSimpleName());
        }
        try {
            storeErr.store((OutputStream) null, "demo");
        } catch (NullPointerException e) {
            System.out.println("outputStream 为 null -> " + e.getClass().getSimpleName());
        }
        Properties storeErrBad = new Properties();
        storeErrBad.put(1, "x");
        try {
            storeErrBad.store(new StringWriter(), "demo");
        } catch (ClassCastException e) {
            System.out.println("非 String 键 -> " + e.getClass().getSimpleName());
        }
        Properties storeErrBadValue = new Properties();
        storeErrBadValue.put("k", 1);
        try {
            storeErrBadValue.store(new ByteArrayOutputStream(), "demo");
        } catch (ClassCastException e) {
            System.out.println("非 String 值 -> " + e.getClass().getSimpleName());
        }

        section("storeToXML-basic");
        Properties xmlStore = new Properties();
        xmlStore.setProperty("color", "blue");
        xmlStore.setProperty("size", "42");
        ByteArrayOutputStream xmlOut = new ByteArrayOutputStream();
        xmlStore.storeToXML(xmlOut, "demo xml");
        String xmlText = xmlOut.toString("UTF-8");
        System.out.println("含 DOCTYPE: " + xmlText.contains("<!DOCTYPE properties SYSTEM \"http://java.sun.com/dtd/properties.dtd\">"));
        System.out.println("含注释: " + xmlText.contains("<comment>demo xml</comment>"));
        System.out.println("含版本属性: " + xmlText.contains("version=\"1.0\""));
        Properties xmlReloaded = new Properties();
        xmlReloaded.loadFromXML(new ByteArrayInputStream(xmlText.getBytes("UTF-8")));
        System.out.println("重新读取 color -> " + xmlReloaded.getProperty("color") + "，size -> " + xmlReloaded.getProperty("size"));

        section("storeToXML-encoding");
        Properties xmlEncProps = new Properties();
        xmlEncProps.setProperty("word", "\u4e2d\u6587");
        final boolean[] xmlStoreClosed = {false};
        ByteArrayOutputStream utf8Out = new ByteArrayOutputStream() {
            @Override
            public void close() throws IOException {
                xmlStoreClosed[0] = true;
                super.close();
            }
        };
        xmlEncProps.storeToXML(utf8Out, null, "UTF-8");
        String utf8Text = utf8Out.toString("UTF-8");
        System.out.println("UTF-8 声明: " + utf8Text.contains("encoding=\"UTF-8\""));
        System.out.println("comment 为 null 时不写 comment 元素: " + !utf8Text.contains("<comment>"));
        System.out.println("UTF-8 直接保存中文: " + utf8Text.contains("word\">\u4e2d\u6587"));
        System.out.println("storeToXML 后流仍打开: " + !xmlStoreClosed[0]);
        ByteArrayOutputStream utf16Out = new ByteArrayOutputStream();
        xmlEncProps.storeToXML(utf16Out, "c", "UTF-16");
        byte[] utf16Bytes = utf16Out.toByteArray();
        System.out.println("UTF-16 开头字节: "
                + Integer.toHexString(utf16Bytes[0] & 0xFF) + " " + Integer.toHexString(utf16Bytes[1] & 0xFF));

        section("storeToXML-errors");
        try {
            new Properties().storeToXML(null, null);
        } catch (NullPointerException e) {
            System.out.println("outputStream 为 null -> " + e.getClass().getSimpleName());
        }
        try {
            new Properties().storeToXML(new ByteArrayOutputStream(), null, "NO-SUCH-ENCODING");
        } catch (UnsupportedEncodingException e) {
            System.out.println("不支持的编码 -> " + e.getClass().getSimpleName());
        } catch (IOException e) {
            System.out.println("不支持的编码(IOException) -> " + e.getClass().getSimpleName());
        }
        try {
            new Properties().storeToXML(new ByteArrayOutputStream(), null, null);
        } catch (NullPointerException e) {
            System.out.println("encoding 为 null -> " + e.getClass().getSimpleName());
        }
    }
}
