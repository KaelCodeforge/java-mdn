---
title: digit()
compat: java.lang.Character#digit
generated: true
---

# digit()

`Character` 的 `digit` 是静态方法，接收 2 个参数，返回 `int`，共 2 个重载。

```java
public static int digit(char character, int radix)
public static int digit(int codePoint, int radix)
```

> 规范原文：Returns the numeric value of the character ch in the specified radix. If the radix is not in the range MIN_RADIX radix MAX_RADIX or if the value of ch is not a valid digit in the specified radix, -1 is returned. A character is a valid digit if at least one of the following is true: &lt;ul&gt; &lt;li&gt;The method isDigit is true of the character and the Unicode decimal digit value of the character…

> 其余重载：Returns the numeric value of the specified character (Unicode code point) in the specified radix. If the radix is not in the range MIN_RADIX radix MAX_RADIX or if the character is not a valid digit in the specified radix, -1 is returned. A character is a valid digit if at least one of the following…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be converted</dd>
<dt><code>radix</code></dt>
<dd>the radix</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be converted</dd>
</dl>

## 返回值

the numeric value represented by the character in the specified radix

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#digit-char-int, java.lang.Character#digit-int-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员