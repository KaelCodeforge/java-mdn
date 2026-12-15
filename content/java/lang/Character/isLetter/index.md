---
title: isLetter()
compat: java.lang.Character#isLetter
generated: true
---

# isLetter()

`Character` 的 `isLetter` 是静态方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public static boolean isLetter(char character)
public static boolean isLetter(int codePoint)
```

> 规范原文：Determines if the specified character is a letter. A character is considered to be a letter if its general category type, provided by Character.getType(ch), is any of the following: &lt;ul&gt; &lt;li&gt; UPPERCASE_LETTER &lt;li&gt; LOWERCASE_LETTER &lt;li&gt; TITLECASE_LETTER &lt;li&gt; MODIFIER_LETTER &lt;li&gt; OTHER_LETTER &lt;/ul&gt; Not all letters have case. Many characters are letters but a…

> 其余重载：Determines if the specified character (Unicode code point) is a letter. A character is considered to be a letter if its general category type, provided by getType(codePoint), is any of the following: &lt;ul&gt; &lt;li&gt; UPPERCASE_LETTER &lt;li&gt; LOWERCASE_LETTER &lt;li&gt; TITLECASE_LETTER &lt;l…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

true if the character is a letter; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isLetter-char, java.lang.Character#isLetter-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员