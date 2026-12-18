---
title: PropertyResourceBundle(...)
compat: java.util.PropertyResourceBundle#constructors
---

# PropertyResourceBundle(...)

```java
public PropertyResourceBundle(java.io.InputStream stream)
public PropertyResourceBundle(java.io.Reader reader)
```

## 描述

`PropertyResourceBundle` 有两个公开构造器，都是从一份 `.properties` 格式的输入创建资源包：一个接收 `InputStream`，一个接收 `Reader`。两者都会把属性文件读进内部的键值映射，之后通过 `getString` / `getObject` / `handleGetObject` 取值。

两个重载的差别只在**输入的字符编码**：

- `PropertyResourceBundle(InputStream)` 要求输入流使用 **ISO-8859-1** 编码；超出 ISO-8859-1 范围的字符必须以 Unicode 转义（`\uXXXX`）的形式写进属性文件；
- `PropertyResourceBundle(Reader)` 对属性文件的编码**没有限制**，由调用方选择的 `Reader` 决定如何解码，因此可以直接写中文等非 Latin-1 字符。

注意这里输入的是属性文件内容本身，而不是文件名；`ResourceBundle.getBundle` 会自动查找并加载 `.properties` 文件为你构造好这个类型。

## 参数

<dl class="api-list">
<dt><code>stream</code></dt>
<dd>表示要读取的属性文件的输入流，流内容必须按 ISO-8859-1 编码。不能为 <code>null</code>。</dd>
<dt><code>reader</code></dt>
<dd>表示要读取的属性文件的字符流，编码由调用方控制，没有 ISO-8859-1 的限制。不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 读取输入时发生 I/O 错误 | `IOException` |
| `stream` 或 `reader` 为 `null` | `NullPointerException` |
| 输入中发现格式错误的 Unicode 转义序列 | `IllegalArgumentException` |

## 示例

<!-- doctest java/util/PropertyResourceBundle/PropertyResourceBundleBasics.java#constructors-inputstream -->
```java
InputStream in = new ByteArrayInputStream("title=Java Reference\nanswer=42\n".getBytes("ISO-8859-1"));
PropertyResourceBundle fromStream = new PropertyResourceBundle(in);
System.out.println("InputStream 读取 title -> " + fromStream.getString("title"));
// => InputStream 读取 title -> Java Reference
InputStream escaped = new ByteArrayInputStream("cn=\\u4e2d\\u6587\n".getBytes("ISO-8859-1"));
System.out.println("ISO-8859-1 中转义读取 cn -> " + new PropertyResourceBundle(escaped).getString("cn"));
// => ISO-8859-1 中转义读取 cn -> 中文
try {
    new PropertyResourceBundle((InputStream) null);
} catch (NullPointerException e) {
    System.out.println("null InputStream -> " + e.getClass().getSimpleName());
// => null InputStream -> NullPointerException
}
try {
    new PropertyResourceBundle(new ByteArrayInputStream("bad=\\uZZZZ\n".getBytes("ISO-8859-1")));
} catch (IllegalArgumentException e) {
    System.out.println("非法 Unicode 转义 -> " + e.getClass().getSimpleName());
// => 非法 Unicode 转义 -> IllegalArgumentException
}
```
<!-- /doctest -->

`InputStream` 构造器按 ISO-8859-1 读取属性文件：Latin-1 范围内的文本可以直接写，中文写成 `\uXXXX` 转义；传 `null` 抛 `NullPointerException`，非法转义抛 `IllegalArgumentException`。

<!-- doctest java/util/PropertyResourceBundle/PropertyResourceBundleBasics.java#constructors-reader -->
```java
PropertyResourceBundle fromReader = new PropertyResourceBundle(new StringReader("cn=中文\ngreet=你好\n"));
System.out.println("Reader 直接读取中文 cn -> " + fromReader.getString("cn"));
// => Reader 直接读取中文 cn -> 中文
System.out.println("Reader 读取 greet -> " + fromReader.getString("greet"));
// => Reader 读取 greet -> 你好
try {
    new PropertyResourceBundle((Reader) null);
} catch (NullPointerException e) {
    System.out.println("null Reader -> " + e.getClass().getSimpleName());
// => null Reader -> NullPointerException
}
```
<!-- /doctest -->

`Reader` 构造器直接从中文字符流读取，中文原文即可，不必写成转义；传 `null` 同样抛 `NullPointerException`。

## 版本兼容性

{{Compat java.util.PropertyResourceBundle#PropertyResourceBundle-InputStream, java.util.PropertyResourceBundle#PropertyResourceBundle-Reader}}

## 参见

- {{Jref java.util.PropertyResourceBundle#getKeys}} —— 列出资源包里的键
- {{Jref java.util.PropertyResourceBundle#handleGetObject}} —— 按键取值
- [`PropertyResourceBundle`](../index.md) —— 这个类型的全部成员
- [`Properties.load`](../../Properties/) —— 底层读取属性文件的实现
