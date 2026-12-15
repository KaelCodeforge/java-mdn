---
title: isUnicodeIdentifierStart()
compat: java.lang.Character#isUnicodeIdentifierStart
generated: true
---

# isUnicodeIdentifierStart()

`Character` 的 `isUnicodeIdentifierStart` 是静态方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public static boolean isUnicodeIdentifierStart(char character)
public static boolean isUnicodeIdentifierStart(int codePoint)
```

> 规范原文：Determines if the specified character is permissible as the first character in a Unicode identifier. A character may start a Unicode identifier if and only if one of the following conditions is true: &lt;ul&gt; &lt;li&gt; isLetter(ch) returns true &lt;li&gt; getType(ch) returns LETTER_NUMBER. &lt;/ul&gt; Note: This method cannot handle &lt;a href="#supplementary"&gt; supplementary characters&lt;/a…

> 其余重载：Determines if the specified character (Unicode code point) is permissible as the first character in a Unicode identifier. A character may start a Unicode identifier if and only if one of the following conditions is true: &lt;ul&gt; &lt;li&gt; isLetter(codePoint) returns true &lt;li&gt; getType(codeP…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

true if the character may start a Unicode identifier; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isUnicodeIdentifierStart-char, java.lang.Character#isUnicodeIdentifierStart-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员