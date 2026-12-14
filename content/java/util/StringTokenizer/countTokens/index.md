---
title: countTokens()
compat: java.util.StringTokenizer#countTokens
generated: true
---

# countTokens()

`StringTokenizer` 的 `countTokens` 是实例方法，不接收参数，返回 `int`。

```java
public int countTokens()
```

> 规范原文：Calculates the number of times that this tokenizer's nextToken method can be called before it generates an exception. The current position is not advanced

## 返回值

the number of tokens remaining in the string using the current delimiter set

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.StringTokenizer#countTokens}}

## 参见

- {{Jref java.util.StringTokenizer#hasMoreElements}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.StringTokenizer#hasMoreTokens}} —— 同类的方法，放在一起看更清楚
- [`StringTokenizer`](../index.md) —— 这个类型的全部成员