---
title: isAlphabetic()
compat: java.lang.Character#isAlphabetic
generated: true
---

# isAlphabetic()

`Character` 的 `isAlphabetic` 是静态方法，接收 1 个参数，返回 `boolean`。

```java
public static boolean isAlphabetic(int codePoint)
```

> 规范原文：Determines if the specified character (Unicode code point) is an alphabet. A character is considered to be alphabetic if its general category type, provided by getType(codePoint), is any of the following: &lt;ul&gt; &lt;li&gt; UPPERCASE_LETTER &lt;li&gt; LOWERCASE_LETTER &lt;li&gt; TITLECASE_LETTER &lt;li&gt; MODIFIER_LETTER &lt;li&gt; OTHER_LETTER &lt;li&gt; LETTER_NUMBER &lt;/ul&gt; or it has co…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

true if the character is a Unicode alphabet character, false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isAlphabetic}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员