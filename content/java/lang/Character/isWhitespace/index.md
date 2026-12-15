---
title: isWhitespace()
compat: java.lang.Character#isWhitespace
generated: true
---

# isWhitespace()

`Character` 的 `isWhitespace` 是静态方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public static boolean isWhitespace(char character)
public static boolean isWhitespace(int codePoint)
```

> 规范原文：Determines if the specified character is white space according to Java. A character is a Java whitespace character if and only if it satisfies one of the following criteria: &lt;ul&gt; &lt;li&gt; It is a Unicode space character (SPACE_SEPARATOR, LINE_SEPARATOR, or PARAGRAPH_SEPARATOR) but is not also a non-breaking space ('\u005Cu00A0', '\u005Cu2007', '\u005Cu202F'). &lt;li&gt; It is '\u005Ct', U+…

> 其余重载：Determines if the specified character (Unicode code point) is white space according to Java. A character is a Java whitespace character if and only if it satisfies one of the following criteria: &lt;ul&gt; &lt;li&gt; It is a Unicode space character (#SPACE_SEPARATOR, #LINE_SEPARATOR, or #PARAGRAPH_S…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

true if the character is a Java whitespace character; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isWhitespace-char, java.lang.Character#isWhitespace-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员