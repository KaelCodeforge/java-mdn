---
title: hasMoreTokens()
compat: java.util.StringTokenizer#hasMoreTokens
generated: true
---

# hasMoreTokens()

`StringTokenizer` 的 `hasMoreTokens` 是实例方法，不接收参数，返回 `boolean`。

```java
public boolean hasMoreTokens()
```

> 规范原文：Tests if there are more tokens available from this tokenizer's string. If this method returns true, then a subsequent call to nextToken with no argument will successfully return a token

## 返回值

true if and only if there is at least one token in the string after the current position; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.StringTokenizer#hasMoreTokens}}

## 参见

- {{Jref java.util.StringTokenizer#countTokens}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.StringTokenizer#hasMoreElements}} —— 同类的方法，放在一起看更清楚
- [`StringTokenizer`](../index.md) —— 这个类型的全部成员