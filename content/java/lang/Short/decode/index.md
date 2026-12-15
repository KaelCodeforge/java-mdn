---
title: decode()
compat: java.lang.Short#decode
generated: true
---

# decode()

`Short` 的 `decode` 是静态方法，接收 1 个参数，返回 `Short`。

```java
public static Short decode(String numberString)
```

> 规范原文：Decodes a String into a Short. Accepts decimal, hexadecimal, and octal numbers given by the following grammar: &lt;blockquote&gt; &lt;dl&gt; &lt;dt&gt;DecodableString: &lt;dd&gt;Sign&lt;sub&gt;opt&lt;/sub&gt; DecimalNumeral &lt;dd&gt;Sign&lt;sub&gt;opt&lt;/sub&gt; 0x HexDigits &lt;dd&gt;Sign&lt;sub&gt;opt&lt;/sub&gt; 0X HexDigits &lt;dd&gt;Sign&lt;sub&gt;opt&lt;/sub&gt; # HexDigits &lt;dd&gt;Sign&…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>numberString</code></dt>
<dd>the String to decode</dd>
</dl>

## 返回值

a Short object holding the short value represented by nm

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the String does not contain a parsable short | `NumberFormatException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Short#decode}}

## 参见

- {{Jref java.lang.Short#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Short#compare}} —— 同类的方法，放在一起看更清楚
- [`Short`](../index.md) —— 这个类型的全部成员