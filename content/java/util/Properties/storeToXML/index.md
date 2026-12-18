---
title: storeToXML()
compat: java.util.Properties#storeToXML
---

# storeToXML()

```java
public void storeToXML(java.io.OutputStream outputStream, String comment)
public void storeToXML(java.io.OutputStream outputStream, String comment, String encoding)
```

## 描述

`Properties` 的 **`storeToXML`** 生成表示本表中所有属性的 XML 文档并写出到指定的输出流。

两参数形式等价于使用 `"UTF-8"` 编码的三参数调用：`props.storeToXML(os, comment)` 与 `props.storeToXML(os, comment, "UTF-8")` 行为完全相同。

写出的 XML 文档带有如下 DOCTYPE 声明：

```text
<!DOCTYPE properties SYSTEM "http://java.sun.com/dtd/properties.dtd">
```

如果指定的 `comment` 为 `null`，文档中不会保存注释。实现必须支持写出 `UTF-8` 或 `UTF-16` 编码的 XML 文档，也可以支持其他编码。方法返回后，指定的流仍然保持打开。

## 参数

<dl class="api-list">
<dt><code>outputStream</code></dt>
<dd>用于写出 XML 文档的输出流。</dd>
<dt><code>comment</code></dt>
<dd>对属性列表的描述；为 <code>null</code> 时不写入注释。</dd>
<dt><code>encoding</code></dt>
<dd>要使用的字符编码名称（例如 <code>"UTF-8"</code> 或 <code>"UTF-16"</code>）。只有三参数重载有这个参数。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 向指定输出流写出时发生 `IOException` | `IOException` |
| 实现不支持指定的 `encoding` | `java.io.UnsupportedEncodingException` |
| `outputStream` 为 `null`，或三参数重载中 `encoding` 为 `null` | `NullPointerException` |
| 本 `Properties` 对象包含任何不是 `String` 的键或值 | `ClassCastException` |

## 示例

**写出 XML 并重新读取**

<!-- doctest java/util/Properties/PropertiesJob067.java#storeToXML-basic -->
```java
Properties xmlStore = new Properties();
xmlStore.setProperty("color", "blue");
xmlStore.setProperty("size", "42");
ByteArrayOutputStream xmlOut = new ByteArrayOutputStream();
xmlStore.storeToXML(xmlOut, "demo xml");
String xmlText = xmlOut.toString("UTF-8");
System.out.println("含 DOCTYPE: " + xmlText.contains("<!DOCTYPE properties SYSTEM \"http://java.sun.com/dtd/properties.dtd\">"));
// => 含 DOCTYPE: true
System.out.println("含注释: " + xmlText.contains("<comment>demo xml</comment>"));
// => 含注释: true
System.out.println("含版本属性: " + xmlText.contains("version=\"1.0\""));
// => 含版本属性: true
Properties xmlReloaded = new Properties();
xmlReloaded.loadFromXML(new ByteArrayInputStream(xmlText.getBytes("UTF-8")));
System.out.println("重新读取 color -> " + xmlReloaded.getProperty("color") + "，size -> " + xmlReloaded.getProperty("size"));
// => 重新读取 color -> blue，size -> 42
```
<!-- /doctest -->

**指定编码、`null` 注释与流保持打开**

<!-- doctest java/util/Properties/PropertiesJob067.java#storeToXML-encoding -->
```java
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
// => UTF-8 声明: true
System.out.println("comment 为 null 时不写 comment 元素: " + !utf8Text.contains("<comment>"));
// => comment 为 null 时不写 comment 元素: true
System.out.println("UTF-8 直接保存中文: " + utf8Text.contains("word\">\u4e2d\u6587"));
// => UTF-8 直接保存中文: true
System.out.println("storeToXML 后流仍打开: " + !xmlStoreClosed[0]);
// => storeToXML 后流仍打开: true
ByteArrayOutputStream utf16Out = new ByteArrayOutputStream();
xmlEncProps.storeToXML(utf16Out, "c", "UTF-16");
byte[] utf16Bytes = utf16Out.toByteArray();
System.out.println("UTF-16 开头字节: "
        + Integer.toHexString(utf16Bytes[0] & 0xFF) + " " + Integer.toHexString(utf16Bytes[1] & 0xFF));
// => UTF-16 开头字节: fe ff
```
<!-- /doctest -->

**空流、不支持的编码与 `null` 编码**

<!-- doctest java/util/Properties/PropertiesJob067.java#storeToXML-errors -->
```java
try {
    new Properties().storeToXML(null, null);
} catch (NullPointerException e) {
    System.out.println("outputStream 为 null -> " + e.getClass().getSimpleName());
// => outputStream 为 null -> NullPointerException
}
try {
    new Properties().storeToXML(new ByteArrayOutputStream(), null, "NO-SUCH-ENCODING");
} catch (UnsupportedEncodingException e) {
    System.out.println("不支持的编码 -> " + e.getClass().getSimpleName());
// => 不支持的编码 -> UnsupportedEncodingException
} catch (IOException e) {
    System.out.println("不支持的编码(IOException) -> " + e.getClass().getSimpleName());
// => encoding 为 null -> NullPointerException
}
try {
    new Properties().storeToXML(new ByteArrayOutputStream(), null, null);
} catch (NullPointerException e) {
    System.out.println("encoding 为 null -> " + e.getClass().getSimpleName());
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Properties#storeToXML-OutputStream-String, java.util.Properties#storeToXML-OutputStream-String-String}}

## 参见

- {{Jref java.util.Properties#loadFromXML}} —— 读取 XML 属性文档
- {{Jref java.util.Properties#store-OutputStream-String}} —— 以按行格式写出
- [`Properties`](../index.md) —— 这个类型的全部成员
