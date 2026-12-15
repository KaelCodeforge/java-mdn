---
title: offsetByCodePoints()
compat: java.lang.Character#offsetByCodePoints
generated: true
---

# offsetByCodePoints()

`Character` 的 `offsetByCodePoints` 是静态方法，返回 `int`，共 2 个重载。

```java
public static int offsetByCodePoints(CharSequence sequence, int index, int codePointOffset)
public static int offsetByCodePoints(char[] array, int start, int count, int index, int codePointOffset)
```

> 规范原文：Returns the index within the given char sequence that is offset from the given index by codePointOffset code points. Unpaired surrogates within the text range given by index and codePointOffset count as one code point each

> 其余重载：Returns the index within the given char subarray that is offset from the given index by codePointOffset code points. The start and count arguments specify a subarray of the char array. Unpaired surrogates within the text range given by index and codePointOffset count as one code point each

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>sequence</code></dt>
<dd>the char sequence</dd>
<dt><code>index</code></dt>
<dd>the index to be offset</dd>
<dt><code>codePointOffset</code></dt>
<dd>the offset in code points</dd>
<dt><code>array</code></dt>
<dd>the char array</dd>
<dt><code>start</code></dt>
<dd>the index of the first char of the subarray</dd>
<dt><code>count</code></dt>
<dd>the length of the subarray in chars</dd>
</dl>

## 返回值

- the index within the char sequence
- the index within the subarray

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#offsetByCodePoints-CharSequence-int-int, java.lang.Character#offsetByCodePoints-char-int-int-int-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员