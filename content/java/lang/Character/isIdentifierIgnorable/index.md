---
title: isIdentifierIgnorable()
compat: java.lang.Character#isIdentifierIgnorable
generated: true
---

# isIdentifierIgnorable()

`Character` 的 `isIdentifierIgnorable` 是静态方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public static boolean isIdentifierIgnorable(char character)
public static boolean isIdentifierIgnorable(int codePoint)
```

> 规范原文：Determines if the specified character should be regarded as an ignorable character in a Java identifier or a Unicode identifier. The following Unicode characters are ignorable in a Java identifier or a Unicode identifier: &lt;ul&gt; &lt;li&gt;ISO control characters that are not whitespace &lt;ul&gt; &lt;li&gt;'\u005Cu0000' through '\u005Cu0008' &lt;li&gt;'\u005Cu000E' through '\u005Cu001B' &lt;li&…

> 其余重载：Determines if the specified character (Unicode code point) should be regarded as an ignorable character in a Java identifier or a Unicode identifier. The following Unicode characters are ignorable in a Java identifier or a Unicode identifier: &lt;ul&gt; &lt;li&gt;ISO control characters that are not…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

true if the character is an ignorable control character that may be part of a Java or Unicode identifier; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isIdentifierIgnorable-char, java.lang.Character#isIdentifierIgnorable-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员