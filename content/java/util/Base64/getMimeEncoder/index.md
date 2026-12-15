---
title: getMimeEncoder()
compat: java.util.Base64#getMimeEncoder
generated: true
---

# getMimeEncoder()

`Base64` 的 `getMimeEncoder` 是静态方法，不接收参数，返回 `Base64.Encoder`，共 2 个重载。

```java
public static Base64.Encoder getMimeEncoder()
public static Base64.Encoder getMimeEncoder(int lineLength, byte[] lineSeparator)
```

> 规范原文：Returns a Encoder that encodes using the &lt;a href="#mime"&gt;MIME&lt;/a&gt; type base64 encoding scheme

> 其余重载：Returns a Encoder that encodes using the &lt;a href="#mime"&gt;MIME&lt;/a&gt; type base64 encoding scheme with specified line length and line separators

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>lineLength</code></dt>
<dd>the length of each output line (rounded down to nearest multiple of 4). If lineLength &lt…</dd>
<dt><code>lineSeparator</code></dt>
<dd>the line separator for each output line</dd>
</dl>

## 返回值

A Base64 encoder

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if lineSeparator includes any character of "The Base64 Alphabet" as sp… | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Base64#getMimeEncoder, java.util.Base64#getMimeEncoder-int-byte}}

## 参见

- {{Jref java.util.Base64#getDecoder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Base64#getEncoder}} —— 同类的方法，放在一起看更清楚
- [`Base64`](../index.md) —— 这个类型的全部成员