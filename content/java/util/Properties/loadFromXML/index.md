---
title: loadFromXML()
compat: java.util.Properties#loadFromXML
generated: true
---

# loadFromXML()

`Properties` 的 `loadFromXML` 是实例方法，接收 1 个参数。

```java
public void loadFromXML(java.io.InputStream in)
```

> 规范原文：Loads all of the properties represented by the XML document on the specified input stream into this properties table. The XML document must have the following DOCTYPE declaration: &lt;pre&gt; !DOCTYPE properties SYSTEM "http://java.sun.com/dtd/properties.dtd" &lt;/pre&gt; Furthermore, the document must satisfy the properties DTD described above. An implementation is required to read XML documents…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>in</code></dt>
<dd>the input stream from which to read the XML document</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if reading from the specified input stream results in an IOException | `IOException` |
| if the document's encoding declaration can be read and it specifies an… | `java.io.UnsupportedEncodingException` |
| Data on input stream does not constitute a valid XML document with the… | `InvalidPropertiesFormatException` |
| if in is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Properties#loadFromXML}}

## 参见

- {{Jref java.util.Properties#getProperty-String}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Properties#list-PrintStream}} —— 同类的方法，放在一起看更清楚
- [`Properties`](../index.md) —— 这个类型的全部成员