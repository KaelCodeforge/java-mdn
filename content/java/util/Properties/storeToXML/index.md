---
title: storeToXML()
compat: java.util.Properties#storeToXML
generated: true
---

# storeToXML()

`Properties` 的 `storeToXML` 是实例方法，共 2 个重载。

```java
public void storeToXML(java.io.OutputStream outputStream, String comment)
public void storeToXML(java.io.OutputStream outputStream, String comment, String encoding)
```

> 规范原文：Emits an XML document representing all of the properties contained in this table. An invocation of this method of the form props.storeToXML(os, comment) behaves in exactly the same way as the invocation props.storeToXML(os, comment, "UTF-8");

> 其余重载：Emits an XML document representing all of the properties contained in this table, using the specified encoding. The XML document will have the following DOCTYPE declaration: &lt;pre&gt; !DOCTYPE properties SYSTEM "http://java.sun.com/dtd/properties.dtd" &lt;/pre&gt; If the specified comment is null…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>outputStream</code></dt>
<dd>the output stream on which to emit the XML document</dd>
<dt><code>comment</code></dt>
<dd>a description of the property list, or null if no comment is desired</dd>
<dt><code>encoding</code></dt>
<dd>the name of a supported &lt;a href="../lang/package-summary.html#charenc"&gt; character en…</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if writing to the specified output stream results in an IOException | `IOException` |
| if os is null | `NullPointerException` |
| if this Properties object contains any keys or values that are not Str… | `ClassCastException` |
| if the encoding is not supported by the implementation | `java.io.UnsupportedEncodingException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Properties#storeToXML-OutputStream-String, java.util.Properties#storeToXML-OutputStream-String-String}}

## 参见

- {{Jref java.util.Properties#getProperty-String}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Properties#list-PrintStream}} —— 同类的方法，放在一起看更清楚
- [`Properties`](../index.md) —— 这个类型的全部成员