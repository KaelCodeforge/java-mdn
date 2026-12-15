---
title: isLetterOrDigit()
compat: java.lang.Character#isLetterOrDigit
generated: true
---

# isLetterOrDigit()

`Character` 的 `isLetterOrDigit` 是静态方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public static boolean isLetterOrDigit(char character)
public static boolean isLetterOrDigit(int codePoint)
```

> 规范原文：Determines if the specified character is a letter or digit. A character is considered to be a letter or digit if either Character.isLetter(char ch) or Character.isDigit(char ch) returns true for the character. Note: This method cannot handle &lt;a href="#supplementary"&gt; supplementary characters&lt;/a&gt;. To support all Unicode characters, including supplementary characters, use the #isLetterOr…

> 其余重载：Determines if the specified character (Unicode code point) is a letter or digit. A character is considered to be a letter or digit if either isLetter(codePoint) or isDigit(codePoint) returns true for the character

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

true if the character is a letter or digit; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isLetterOrDigit-char, java.lang.Character#isLetterOrDigit-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员