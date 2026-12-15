---
title: toCodePoint()
compat: java.lang.Character#toCodePoint
generated: true
---

# toCodePoint()

`Character` 的 `toCodePoint` 是静态方法，接收 2 个参数，返回 `int`。

```java
public static int toCodePoint(char high, char low)
```

> 规范原文：Converts the specified surrogate pair to its supplementary code point value. This method does not validate the specified surrogate pair. The caller must validate it using isSurrogatePair if necessary

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>high</code></dt>
<dd>the high-surrogate code unit</dd>
<dt><code>low</code></dt>
<dd>the low-surrogate code unit</dd>
</dl>

## 返回值

the supplementary code point composed from the specified surrogate pair

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#toCodePoint}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员