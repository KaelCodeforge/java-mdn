---
title: codePointCount()
compat: java.lang.Character#codePointCount
generated: true
---

# codePointCount()

`Character` 的 `codePointCount` 是静态方法，接收 3 个参数，返回 `int`，共 2 个重载。

```java
public static int codePointCount(CharSequence sequence, int beginIndex, int endIndex)
public static int codePointCount(char[] array, int offset, int count)
```

> 规范原文：Returns the number of Unicode code points in the text range of the specified char sequence. The text range begins at the specified beginIndex and extends to the char at index endIndex - 1. Thus the length (in chars) of the text range is endIndex-beginIndex. Unpaired surrogates within the text range count as one code point each

> 其余重载：Returns the number of Unicode code points in a subarray of the char array argument. The offset argument is the index of the first char of the subarray and the count argument specifies the length of the subarray in chars. Unpaired surrogates within the subarray count as one code point each

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>sequence</code></dt>
<dd>the char sequence</dd>
<dt><code>beginIndex</code></dt>
<dd>the index to the first char of the text range</dd>
<dt><code>endIndex</code></dt>
<dd>the index after the last char of the text range</dd>
<dt><code>array</code></dt>
<dd>the char array</dd>
<dt><code>offset</code></dt>
<dd>the index of the first char in the given char array</dd>
<dt><code>count</code></dt>
<dd>the length of the subarray in chars</dd>
</dl>

## 返回值

- the number of Unicode code points in the specified text range
- the number of Unicode code points in the specified subarray

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#codePointCount-CharSequence-int-int, java.lang.Character#codePointCount-char-int-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员