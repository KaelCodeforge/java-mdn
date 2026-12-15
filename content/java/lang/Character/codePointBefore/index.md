---
title: codePointBefore()
compat: java.lang.Character#codePointBefore
generated: true
---

# codePointBefore()

`Character` 的 `codePointBefore` 是静态方法，返回 `int`，共 3 个重载。

```java
public static int codePointBefore(CharSequence sequence, int index)
public static int codePointBefore(char[] array, int index)
public static int codePointBefore(char[] array, int index, int start)
```

> 规范原文：Returns the code point preceding the given index of the CharSequence. If the char value at (index - 1) in the CharSequence is in the low-surrogate range, (index - 2) is not negative, and the char value at (index - 2) in the CharSequence is in the high-surrogate range, then the supplementary code point corresponding to this surrogate pair is returned. Otherwise, the char value at (index - 1) is ret…

> 其余重载：Returns the code point preceding the given index of the char array. If the char value at (index - 1) in the char array is in the low-surrogate range, (index - 2) is not negative, and the char value at (index - 2) in the char array is in the high-surrogate range, then the supplementary code point cor…

> 其余重载：Returns the code point preceding the given index of the char array, where only array elements with index greater than or equal to start can be used. If the char value at (index - 1) in the char array is in the low-surrogate range, (index - 2) is not less than start, and the char value at (index - 2)…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>sequence</code></dt>
<dd>the CharSequence instance</dd>
<dt><code>index</code></dt>
<dd>the index following the code point that should be returned</dd>
<dt><code>array</code></dt>
<dd>the char array</dd>
<dt><code>start</code></dt>
<dd>the index of the first array element in the char array</dd>
</dl>

## 返回值

the Unicode code point value before the given index

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#codePointBefore-CharSequence-int, java.lang.Character#codePointBefore-char-int, java.lang.Character#codePointBefore-char-int-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员