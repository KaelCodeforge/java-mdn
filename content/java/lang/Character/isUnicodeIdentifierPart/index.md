---
title: isUnicodeIdentifierPart()
compat: java.lang.Character#isUnicodeIdentifierPart
generated: true
---

# isUnicodeIdentifierPart()

`Character` 的 `isUnicodeIdentifierPart` 是静态方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public static boolean isUnicodeIdentifierPart(char character)
public static boolean isUnicodeIdentifierPart(int codePoint)
```

> 规范原文：Determines if the specified character may be part of a Unicode identifier as other than the first character. A character may be part of a Unicode identifier if and only if one of the following statements is true: &lt;ul&gt; &lt;li&gt; it is a letter &lt;li&gt; it is a connecting punctuation character (such as '_') &lt;li&gt; it is a digit &lt;li&gt; it is a numeric letter (such as a Roman numeral…

> 其余重载：Determines if the specified character (Unicode code point) may be part of a Unicode identifier as other than the first character. A character may be part of a Unicode identifier if and only if one of the following statements is true: &lt;ul&gt; &lt;li&gt; it is a letter &lt;li&gt; it is a connecting…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

true if the character may be part of a Unicode identifier; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isUnicodeIdentifierPart-char, java.lang.Character#isUnicodeIdentifierPart-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员