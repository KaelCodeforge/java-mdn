---
title: charCount()
compat: java.lang.Character#charCount
generated: true
---

# charCount()

`Character` 的 `charCount` 是静态方法，接收 1 个参数，返回 `int`。

```java
public static int charCount(int codePoint)
```

> 规范原文：Determines the number of char values needed to represent the specified character (Unicode code point). If the specified character is equal to or greater than 0x10000, then the method returns 2. Otherwise, the method returns 1. This method doesn't validate the specified character to be a valid Unicode code point. The caller must validate the character value using isValidCodePoint if necessary

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

2 if the character is a valid supplementary character; 1 otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#charCount}}

## 参见

- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#codePointAt-CharSequence-int}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员