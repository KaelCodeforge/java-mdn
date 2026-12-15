---
title: toChars()
compat: java.lang.Character#toChars
generated: true
---

# toChars()

`Character` 的 `toChars` 是静态方法，共 2 个重载。

```java
public static char[] toChars(int codePoint)
public static int toChars(int codePoint, char[] destination, int destinationIndex)
```

> 规范原文：Converts the specified character (Unicode code point) to its UTF-16 representation stored in a char array. If the specified code point is a BMP (Basic Multilingual Plane or Plane 0) value, the resulting char array has the same value as codePoint. If the specified code point is a supplementary code point, the resulting char array has the corresponding surrogate pair

> 其余重载：Converts the specified character (Unicode code point) to its UTF-16 representation. If the specified code point is a BMP (Basic Multilingual Plane or Plane 0) value, the same value is stored in dst[dstIndex], and 1 is returned. If the specified code point is a supplementary character, its surrogate…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>a Unicode code point</dd>
<dt><code>destination</code></dt>
<dd>an array of char in which the codePoint's UTF-16 value is stored</dd>
<dt><code>destinationIndex</code></dt>
<dd>the start index into the dst array where the converted value is stored</dd>
</dl>

## 返回值

- a char array having codePoint's UTF-16 representation
- 1 if the code point is a BMP code point, 2 if the code point is a supplementary code point

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#toChars-int, java.lang.Character#toChars-int-char-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员