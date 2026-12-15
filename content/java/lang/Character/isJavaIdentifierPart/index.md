---
title: isJavaIdentifierPart()
compat: java.lang.Character#isJavaIdentifierPart
generated: true
---

# isJavaIdentifierPart()

`Character` 的 `isJavaIdentifierPart` 是静态方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public static boolean isJavaIdentifierPart(char character)
public static boolean isJavaIdentifierPart(int codePoint)
```

> 规范原文：Determines if the specified character may be part of a Java identifier as other than the first character. A character may be part of a Java identifier if any of the following are true: &lt;ul&gt; &lt;li&gt; it is a letter &lt;li&gt; it is a currency symbol (such as '$') &lt;li&gt; it is a connecting punctuation character (such as '_') &lt;li&gt; it is a digit &lt;li&gt; it is a numeric letter (suc…

> 其余重载：Determines if the character (Unicode code point) may be part of a Java identifier as other than the first character. A character may be part of a Java identifier if any of the following are true: &lt;ul&gt; &lt;li&gt; it is a letter &lt;li&gt; it is a currency symbol (such as '$') &lt;li&gt; it is a…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

true if the character may be part of a Java identifier; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isJavaIdentifierPart-char, java.lang.Character#isJavaIdentifierPart-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员