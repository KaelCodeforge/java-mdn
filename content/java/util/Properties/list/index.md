---
title: list()
compat: java.util.Properties#list
---

# list()

```java
public void list(java.io.PrintStream outputStream)
public void list(java.io.PrintWriter outputStream)
```

## 描述

`Properties` 的 **`list`** 把本属性表打印到指定的输出流，主要用于调试。

输出内容包含本属性表自己的键值对，也包含默认值表里的属性（同名的键以本表为准）。实际输出先是一行 `-- listing properties --`，随后每行一条 `key=value`；值的长度超过 40 个字符时只打印前 37 个字符，后面接 `...`。键的打印顺序不做保证。

## 参数

<dl class="api-list">
<dt><code>outputStream</code></dt>
<dd>接收打印内容的输出流。第一个重载接收 <code>PrintStream</code>，第二个重载接收 <code>PrintWriter</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 本属性表中任何一个键不是字符串 | `ClassCastException` |

同理，如果属性表里有非 `String` 类型的值，打印时同样会因为类型转换失败而抛出 `ClassCastException`。

## 示例

**打印到 `PrintStream`（含超长值截断）**

<!-- doctest java/util/Properties/PropertiesJob067.java#list-stream -->
```java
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
// => -- listing properties --
// => alpha=1
// => beta=2
// => long=0123456789012345678901234567890123456...
}
```
<!-- /doctest -->

**打印到 `PrintWriter`**

<!-- doctest java/util/Properties/PropertiesJob067.java#list-writer -->
```java
Properties listWriterProps = new Properties();
listWriterProps.setProperty("k", "v");
StringWriter listSw = new StringWriter();
PrintWriter listPw = new PrintWriter(listSw);
listWriterProps.list(listPw);
listPw.flush();
for (String line : nonCommentLines(listSw.toString())) {
    System.out.println(line);
// => -- listing properties --
// => k=v
}
```
<!-- /doctest -->

**含非字符串键或值时的异常**

<!-- doctest java/util/Properties/PropertiesJob067.java#list-non-string -->
```java
Properties listBadKey = new Properties();
listBadKey.put(1, "x");
try {
    listBadKey.list(new PrintStream(new ByteArrayOutputStream()));
} catch (ClassCastException e) {
    System.out.println("非 String 键（PrintStream）-> " + e.getClass().getSimpleName());
// => 非 String 键（PrintStream）-> ClassCastException
}
try {
    listBadKey.list(new PrintWriter(new StringWriter()));
} catch (ClassCastException e) {
    System.out.println("非 String 键（PrintWriter）-> " + e.getClass().getSimpleName());
// => 非 String 键（PrintWriter）-> ClassCastException
}
Properties listBadValue = new Properties();
listBadValue.put("k", 42);
try {
    listBadValue.list(new PrintStream(new ByteArrayOutputStream()));
} catch (ClassCastException e) {
    System.out.println("非 String 值 -> " + e.getClass().getSimpleName());
// => 非 String 值 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Properties#list-PrintStream, java.util.Properties#list-PrintWriter}}

## 参见

- {{Jref java.util.Properties#propertyNames}} —— 枚举全部属性键
- {{Jref java.util.Properties#store}} —— 把属性以可重新加载的格式写出
- [`Properties`](../index.md) —— 这个类型的全部成员
