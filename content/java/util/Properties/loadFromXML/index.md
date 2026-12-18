---
title: loadFromXML()
compat: java.util.Properties#loadFromXML
---

# loadFromXML()

```java
public void loadFromXML(java.io.InputStream inputStream)
```

## 描述

`Properties` 的 **`loadFromXML`** 把指定输入流上 XML 文档所表示的全部属性加载进本属性表。

XML 文档必须带有如下 DOCTYPE 声明：

```text
<!DOCTYPE properties SYSTEM "http://java.sun.com/dtd/properties.dtd">
```

并且文档内容必须满足 `Properties` 类文档中描述的 properties DTD。实现必须能读取使用 `UTF-8` 或 `UTF-16` 编码的 XML 文档，也可以支持其他编码。

与 `load(InputStream)` 不同，本方法返回后**会关闭**指定的输入流。

## 参数

<dl class="api-list">
<dt><code>inputStream</code></dt>
<dd>从中读取 XML 文档的输入流。方法返回时该流会被关闭。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 从指定的输入流读取时发生 `IOException` | `IOException` |
| 文档的编码声明可以被读出，但声明了实现不支持的编码 | `java.io.UnsupportedEncodingException` |
| 输入流上的数据不是带有规定文档类型的合法 XML 文档 | `InvalidPropertiesFormatException` |
| 输入流为 `null` | `NullPointerException` |

## 示例

**读取 XML 属性文档并关闭流**

<!-- doctest java/util/Properties/PropertiesJob067.java#loadFromXML-basic -->
```java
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
// => 解析结果 color -> blue
System.out.println("解析结果 count -> " + loadedXml.getProperty("count"));
// => 解析结果 count -> 3
System.out.println("loadFromXML 会关闭流: " + xmlClosed[0]);
// => loadFromXML 会关闭流: true
```
<!-- /doctest -->

**不符合格式、空流与不支持的编码**

<!-- doctest java/util/Properties/PropertiesJob067.java#loadFromXML-errors -->
```java
Properties xmlBad = new Properties();
try {
    xmlBad.loadFromXML(new ByteArrayInputStream("<not-properties/>".getBytes("UTF-8")));
} catch (InvalidPropertiesFormatException e) {
    System.out.println("不符合规定格式 -> " + e.getClass().getSimpleName());
// => 不符合规定格式 -> InvalidPropertiesFormatException
}
try {
    xmlBad.loadFromXML(null);
} catch (NullPointerException e) {
    System.out.println("inputStream 为 null -> " + e.getClass().getSimpleName());
// => inputStream 为 null -> NullPointerException
}
String badEncodingXml = "<?xml version=\"1.0\" encoding=\"X-NOT-SUPPORTED\"?>\n"
        + "<!DOCTYPE properties SYSTEM \"http://java.sun.com/dtd/properties.dtd\">\n"
        + "<properties version=\"1.0\"><entry key=\"a\">1</entry></properties>";
try {
    xmlBad.loadFromXML(new ByteArrayInputStream(badEncodingXml.getBytes("UTF-8")));
} catch (UnsupportedEncodingException e) {
    System.out.println("不支持的编码声明 -> " + e.getClass().getSimpleName());
// => 不支持的编码声明 -> UnsupportedEncodingException
} catch (IOException e) {
    System.out.println("不支持的编码声明(IOException) -> " + e.getClass().getSimpleName());
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Properties#loadFromXML}}

## 参见

- {{Jref java.util.Properties#storeToXML-OutputStream-String-String}} —— 写出 XML 属性文档
- {{Jref java.util.Properties#load-InputStream}} —— 从按行格式的字节流读取
- [`Properties`](../index.md) —— 这个类型的全部成员
