---
title: isHexDigit()
compat: java.util.HexFormat#isHexDigit
generated: true
---

# isHexDigit()

```java
public static boolean isHexDigit(int character)
```

## 描述

某个字符或码点是否为合法的十六进制字符

`HexFormat` 的 `isHexDigit` 是静态方法，接收 1 个参数，返回 `boolean`。

> 规范原文：Returns true if the character is a valid hexadecimal character or codepoint. The valid hexadecimal characters are: &lt;ul&gt; &lt;li&gt;'0' ('\u005Cu0030') through '9' ('\u005Cu0039') inclusive, &lt;li&gt;'A' ('\u005Cu0041') through 'F' ('\u005Cu0046') inclusive, and &lt;li&gt;'a' ('\u005Cu0061') through 'f' ('\u005Cu0066') inclusive. &lt;/ul&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>a codepoint</dd>
</dl>

## 返回值

true if the character is valid a hexadecimal character, otherwise false

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.HexFormat#isHexDigit}}

## 参见

- {{Jref java.util.HexFormat#delimiter}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.HexFormat#equals}} —— 同类的方法，放在一起看更清楚
- [`HexFormat`](../index.md) —— 这个类型的全部成员