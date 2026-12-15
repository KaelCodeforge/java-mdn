---
title: isSpace()
compat: java.lang.Character#isSpace
generated: true
---

# isSpace()

`Character` 的 `isSpace` 是静态方法，接收 1 个参数，返回 `boolean`。

```java
public static boolean isSpace(char character)
```

> 规范原文：Determines if the specified character is ISO-LATIN-1 white space. This method returns true for the following five characters only: &lt;table summary="truechars"&gt; &lt;tr&gt;&lt;td&gt;'\t'&lt;/td&gt; &lt;td&gt;U+0009&lt;/td&gt; &lt;td&gt;HORIZONTAL TABULATION&lt;/td&gt;&lt;/tr&gt; &lt;tr&gt;&lt;td&gt;'\n'&lt;/td&gt; &lt;td&gt;U+000A&lt;/td&gt; &lt;td&gt;NEW LINE&lt;/td&gt;&lt;/tr&gt; &lt;tr&gt;&l…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
</dl>

## 返回值

true if the character is ISO-LATIN-1 white space; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isSpace}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员