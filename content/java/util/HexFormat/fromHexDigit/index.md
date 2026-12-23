---
title: fromHexDigit()
compat: java.util.HexFormat#fromHexDigit
generated: true
---

# fromHexDigit()

```java
public static int fromHexDigit(int character)
```

## 描述

把单个十六进制字符或码点转成 0–15 的数值

`HexFormat` 的 `fromHexDigit` 是静态方法，接收 1 个参数，返回 `int`。

> 规范原文：Returns the value for the hexadecimal character or codepoint. The value is: &lt;ul&gt; &lt;li&gt;(ch - '0') for '0' through '9' inclusive, &lt;li&gt;(ch - 'A' + 10) for 'A' through 'F' inclusive, and &lt;li&gt;(ch - 'a' + 10) for 'a' through 'f' inclusive. &lt;/ul&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>a character or codepoint</dd>
</dl>

## 返回值

the value 0-15

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the codepoint is not a hexadecimal character | `NumberFormatException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.HexFormat#fromHexDigit}}

## 参见

- {{Jref java.util.HexFormat#delimiter}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.HexFormat#equals}} —— 同类的方法，放在一起看更清楚
- [`HexFormat`](../index.md) —— 这个类型的全部成员