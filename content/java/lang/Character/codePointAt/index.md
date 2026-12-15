---
title: codePointAt()
compat: java.lang.Character#codePointAt
generated: true
---

# codePointAt()

`Character` 的 `codePointAt` 是静态方法，返回 `int`，共 3 个重载。

```java
public static int codePointAt(CharSequence sequence, int index)
public static int codePointAt(char[] array, int index)
public static int codePointAt(char[] array, int index, int limit)
```

> 规范原文：Returns the code point at the given index of the CharSequence. If the char value at the given index in the CharSequence is in the high-surrogate range, the following index is less than the length of the CharSequence, and the char value at the following index is in the low-surrogate range, then the supplementary code point corresponding to this surrogate pair is returned. Otherwise, the char value…

> 其余重载：Returns the code point at the given index of the char array. If the char value at the given index in the char array is in the high-surrogate range, the following index is less than the length of the char array, and the char value at the following index is in the low-surrogate range, then the supplem…

> 其余重载：Returns the code point at the given index of the char array, where only array elements with index less than limit can be used. If the char value at the given index in the char array is in the high-surrogate range, the following index is less than the limit, and the char value at the following index…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>sequence</code></dt>
<dd>a sequence of char values (Unicode code units)</dd>
<dt><code>index</code></dt>
<dd>the index to the char values (Unicode code units) in seq to be converted</dd>
<dt><code>array</code></dt>
<dd>the char array</dd>
<dt><code>limit</code></dt>
<dd>the index after the last array element that can be used in the char array</dd>
</dl>

## 返回值

the Unicode code point at the given index

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#codePointAt-CharSequence-int, java.lang.Character#codePointAt-char-int, java.lang.Character#codePointAt-char-int-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员