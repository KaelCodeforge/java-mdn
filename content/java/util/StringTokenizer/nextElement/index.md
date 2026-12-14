---
title: nextElement()
compat: java.util.StringTokenizer#nextElement
generated: true
---

# nextElement()

`StringTokenizer` 的 `nextElement` 是实例方法，不接收参数，返回 `Object`。

```java
public Object nextElement()
```

> 规范原文：Returns the same value as the nextToken method, except that its declared return value is Object rather than String. It exists so that this class can implement the Enumeration interface

## 返回值

the next token in the string

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.StringTokenizer#nextElement}}

## 参见

- {{Jref java.util.StringTokenizer#countTokens}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.StringTokenizer#hasMoreElements}} —— 同类的方法，放在一起看更清楚
- [`StringTokenizer`](../index.md) —— 这个类型的全部成员