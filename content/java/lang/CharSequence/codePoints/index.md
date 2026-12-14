---
title: codePoints()
compat: java.lang.CharSequence#codePoints
generated: true
---

# codePoints()

`CharSequence` 的 `codePoints` 是实例方法，不接收参数，返回 `IntStream`。

```java
public IntStream codePoints()
```

> 规范原文：Returns a stream of code point values from this sequence. Any surrogate pairs encountered in the sequence are combined as if by Character.toCodePoint and the result is passed to the stream. Any other code units, including ordinary BMP characters, unpaired surrogates, and undefined code units, are zero-extended to int values which are then passed to the stream. If the sequence is mutated while the…

## 返回值

an IntStream of Unicode code points from this sequence

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.CharSequence#codePoints}}

## 参见

- {{Jref java.lang.CharSequence#charAt}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.CharSequence#chars}} —— 同类的方法，放在一起看更清楚
- [`CharSequence`](../index.md) —— 这个类型的全部成员