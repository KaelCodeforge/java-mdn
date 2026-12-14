---
title: chars()
compat: java.lang.CharSequence#chars
generated: true
---

# chars()

`CharSequence` 的 `chars` 是实例方法，不接收参数，返回 `IntStream`。

```java
public IntStream chars()
```

> 规范原文：Returns a string containing the characters in this sequence in the same order as this sequence. The length of the string will be the length of this sequence

## 返回值

a string consisting of exactly this sequence of characters

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.CharSequence#chars}}

## 参见

- {{Jref java.lang.CharSequence#charAt}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.CharSequence#codePoints}} —— 同类的方法，放在一起看更清楚
- [`CharSequence`](../index.md) —— 这个类型的全部成员