---
title: isSurrogatePair()
compat: java.lang.Character#isSurrogatePair
generated: true
---

# isSurrogatePair()

`Character` 的 `isSurrogatePair` 是静态方法，接收 2 个参数，返回 `boolean`。

```java
public static boolean isSurrogatePair(char high, char low)
```

> 规范原文：Determines whether the specified pair of char values is a valid &lt;a href="http://www.unicode.org/glossary/#surrogate_pair"&gt; Unicode surrogate pair&lt;/a&gt;. This method is equivalent to the expression: &lt;blockquote&gt;&lt;pre&gt;isHighSurrogate(high) && isLowSurrogate(low) &lt;/pre&gt;&lt;/blockquote&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>high</code></dt>
<dd>the high-surrogate code value to be tested</dd>
<dt><code>low</code></dt>
<dd>the low-surrogate code value to be tested</dd>
</dl>

## 返回值

true if the specified high and low-surrogate code values represent a valid surrogate pair; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isSurrogatePair}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员