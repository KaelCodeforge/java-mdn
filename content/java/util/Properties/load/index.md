---
title: load()
compat: java.util.Properties#load
generated: true
---

# load()

`Properties` 的 `load` 是实例方法，接收 1 个参数，共 2 个重载。

```java
public void load(java.io.InputStream inStream)
public void load(java.io.Reader reader)
```

> 规范原文：Reads a property list (key and element pairs) from the input byte stream. The input stream is in a simple line-oriented format as specified in load(Reader) and is assumed to use the ISO 8859-1 character encoding; that is each byte is one Latin1 character. Characters not in Latin1, and certain special characters, are represented in keys and elements using Unicode escapes as defined in section 3.3 o…

> 其余重载：Reads a property list (key and element pairs) from the input character stream in a simple line-oriented format. Properties are processed in terms of lines. There are two kinds of line, natural lines and logical lines. A natural line is defined as a line of characters that is terminated either by a s…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>inStream</code></dt>
<dd>the input stream</dd>
<dt><code>reader</code></dt>
<dd>the input character stream</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the input stream contains a malformed Unicode escape sequence | `IllegalArgumentException` |
| if an error occurred when reading from the input stream | `IOException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Properties#load-InputStream, java.util.Properties#load-Reader}}

## 参见

- {{Jref java.util.Properties#getProperty-String}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Properties#list-PrintStream}} —— 同类的方法，放在一起看更清楚
- [`Properties`](../index.md) —— 这个类型的全部成员