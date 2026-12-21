---
title: store()
compat: java.util.Properties#store
---

# store()

```java
public void store(java.io.OutputStream outputStream, String comments)
public void store(java.io.Writer writer, String comments)
```

## 描述

`Properties` 的 **`store`** 把本属性表（键和元素对）写到输出流或字符流中，写出的格式可以用 `load(InputStream)` 或 `load(Reader)` 重新读回。

本属性表**默认值表**里的属性（如果有）**不会**被本方法写出。

### 格式

`store(Writer, String)` 写成字符格式：

- 如果 `comments` 不为 `null`，先写出 ASCII `#`、注释字符串和一个行分隔符，作为标识注释。`comments` 中的换行（`\n`、`\r` 或 `\r\n`）会被替换成 `Writer` 生成的行分隔符；如果注释中换行后的下一个字符不是 `#` 或 `!`，会在这个行分隔符之后补写一个 `#`。
- 接着总会写一行注释，由 ASCII `#`、当前日期和时间（与 `Date` 对当前时间调用 `toString` 的结果相同）以及 `Writer` 生成的行分隔符组成。
- 然后逐行写出本属性表中的每个条目：先写键字符串，再写 ASCII `=`，再写对应的元素字符串。键中的所有空格前都会加反斜杠 `\`；元素开头的前导空格前会加反斜杠，但元素中间的或末尾的空格不加。键和元素中的 `#`、`!`、`=`、`:` 前都会加反斜杠，确保以后能正确读回。
- 所有条目写完后刷新输出流；方法返回后流仍然保持打开。

`store(OutputStream, String)` 输出注释、键和值的格式与上面相同，区别是：

- 流使用 **ISO 8859-1** 字符编码写出。
- 注释中不在 Latin-1 范围内的字符写成 `\uXXXX`（对应其 Unicode 十六进制值）。
- 属性键或值中小于 `\u0020` 或大于 `\u007E` 的字符写成 `\uXXXX`（对应其十六进制值）。

同样地，写完后刷新流，方法返回后流仍然保持打开。

## 参数

<dl class="api-list">
<dt><code>outputStream</code></dt>
<dd>接收输出的字节流（<code>store(OutputStream, String)</code> 重载）。</dd>
<dt><code>comments</code></dt>
<dd>对属性列表的描述，作为注释写出；可以为 <code>null</code>。</dd>
<dt><code>writer</code></dt>
<dd>接收输出的字符流写入器（<code>store(Writer, String)</code> 重载）。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 把属性列表写入指定输出时发生 `IOException` | `IOException` |
| 本 `Properties` 对象包含任何不是 `String` 的键或值 | `ClassCastException` |
| `writer`（或 `outputStream`）为 `null` | `NullPointerException` |

## 示例

**`store(Writer, String)`：注释、转义与默认表不写出**

<!-- doctest java/util/Properties/PropertiesJob067.java#store-writer -->
```java
Properties storeWriterDefaults = new Properties();
storeWriterDefaults.setProperty("onlyDefault", "1");
Properties storeWriterChild = new Properties(storeWriterDefaults);
storeWriterChild.setProperty("a key", " leading space");
storeWriterChild.setProperty("special=:#!", "value");
StringWriter storeSw = new StringWriter();
storeWriterChild.store(storeSw, "my comment");
String stored = storeSw.toString();
System.out.println("注释写入: " + stored.contains("#my comment"));
// => 注释写入: true
for (String line : nonCommentLines(stored)) {
    System.out.println(line);
// => a\ key=\ leading space
}
System.out.println("默认表的属性不写入: " + !stored.contains("onlyDefault"));
// => special\=\:\#\!=value
StringWriter storeSw2 = new StringWriter();
storeWriterChild.store(storeSw2, "line1\nline2");
String stored2 = storeSw2.toString();
System.out.println("多行注释每行都加 #: " + (stored2.contains("#line1") && stored2.contains("#line2")));
// => 默认表的属性不写入: true
storeSw.write("tail");
System.out.println("store 后流仍打开: " + storeSw.toString().endsWith("tail"));
// => 多行注释每行都加 #: true
// => store 后流仍打开: true
```
<!-- /doctest -->

**`store(OutputStream, String)`：ISO 8859-1 与非 Latin-1 字符转义**

<!-- doctest java/util/Properties/PropertiesJob067.java#store-output-stream -->
```java
Properties storeOutProps = new Properties();
storeOutProps.setProperty("greeting", "\u4e2d\u6587");
ByteArrayOutputStream storeBytes = new ByteArrayOutputStream();
storeOutProps.store(storeBytes, null);
String storeOutText = storeBytes.toString("ISO-8859-1");
System.out.println("Latin-1 之外的字符转义: " + storeOutText.contains("greeting=\\u4E2D\\u6587"));
// => Latin-1 之外的字符转义: true
System.out.println("comments 为 null 时不写 #null: " + !storeOutText.contains("#null"));
// => comments 为 null 时不写 #null: true
Properties storeOutReload = new Properties();
storeOutReload.load(new ByteArrayInputStream(storeOutText.getBytes("ISO-8859-1")));
System.out.println("load 回来: " + storeOutReload.getProperty("greeting"));
// => load 回来: 中文
ByteArrayOutputStream storeFlushed = new ByteArrayOutputStream();
storeOutProps.store(storeFlushed, "c");
System.out.println("store 返回前已 flush: " + (storeFlushed.size() > 0));
// => store 返回前已 flush: true
```
<!-- /doctest -->

**空流与非字符串键值**

<!-- doctest java/util/Properties/PropertiesJob067.java#store-errors -->
```java
Properties storeErr = new Properties();
storeErr.setProperty("ok", "1");
try {
    storeErr.store((java.io.Writer) null, "demo");
} catch (NullPointerException e) {
    System.out.println("writer 为 null -> " + e.getClass().getSimpleName());
// => writer 为 null -> NullPointerException
}
try {
    storeErr.store((OutputStream) null, "demo");
} catch (NullPointerException e) {
    System.out.println("outputStream 为 null -> " + e.getClass().getSimpleName());
// => outputStream 为 null -> NullPointerException
}
Properties storeErrBad = new Properties();
storeErrBad.put(1, "x");
try {
    storeErrBad.store(new StringWriter(), "demo");
} catch (ClassCastException e) {
    System.out.println("非 String 键 -> " + e.getClass().getSimpleName());
// => 非 String 键 -> ClassCastException
}
Properties storeErrBadValue = new Properties();
storeErrBadValue.put("k", 1);
try {
    storeErrBadValue.store(new ByteArrayOutputStream(), "demo");
} catch (ClassCastException e) {
    System.out.println("非 String 值 -> " + e.getClass().getSimpleName());
// => 非 String 值 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Properties#store-OutputStream-String, java.util.Properties#store-Writer-String}}

## 参见

- {{Jref java.util.Properties#load-InputStream}} —— 读回 `store` 写出的内容
- {{Jref java.util.Properties#storeToXML-OutputStream-String-String}} —— 以 XML 格式写出
- [`Properties`](../index.md) —— 这个类型的全部成员
