---
title: isJavaLetter()
compat: java.lang.Character#isJavaLetter
generated: true
---

# isJavaLetter()

`Character` 的 `isJavaLetter` 是静态方法，接收 1 个参数，返回 `boolean`。

```java
public static boolean isJavaLetter(char character)
```

> 规范原文：Determines if the specified character is permissible as the first character in a Java identifier. A character may start a Java identifier if and only if one of the following is true: &lt;ul&gt; &lt;li&gt; isLetter(ch) returns true &lt;li&gt; getType(ch) returns LETTER_NUMBER &lt;li&gt; ch is a currency symbol (such as '$') &lt;li&gt; ch is a connecting punctuation character (such as '_'). &lt;/ul&…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
</dl>

## 返回值

true if the character may start a Java identifier; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isJavaLetter}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员