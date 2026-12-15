---
title: isDigit()
compat: java.lang.Character#isDigit
generated: true
---

# isDigit()

`Character` 的 `isDigit` 是静态方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public static boolean isDigit(char character)
public static boolean isDigit(int codePoint)
```

> 规范原文：Determines if the specified character is a digit. A character is a digit if its general category type, provided by Character.getType(ch), is DECIMAL_DIGIT_NUMBER. Some Unicode character ranges that contain digits: &lt;ul&gt; &lt;li&gt;'\u005Cu0030' through '\u005Cu0039', ISO-LATIN-1 digits ('0' through '9') &lt;li&gt;'\u005Cu0660' through '\u005Cu0669', Arabic-Indic digits &lt;li&gt;'\u005Cu06F0'…

> 其余重载：Determines if the specified character (Unicode code point) is a digit. A character is a digit if its general category type, provided by getType(codePoint), is DECIMAL_DIGIT_NUMBER. Some Unicode character ranges that contain digits: &lt;ul&gt; &lt;li&gt;'\u005Cu0030' through '\u005Cu0039', ISO-LATIN-…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

true if the character is a digit; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isDigit-char, java.lang.Character#isDigit-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员