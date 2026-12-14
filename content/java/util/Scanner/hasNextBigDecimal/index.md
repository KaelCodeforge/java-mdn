---
title: hasNextBigDecimal()
compat: java.util.Scanner#hasNextBigDecimal
generated: true
---

# hasNextBigDecimal()

`Scanner` 的 `hasNextBigDecimal` 是实例方法，不接收参数，返回 `boolean`。

```java
public boolean hasNextBigDecimal()
```

> 规范原文：Returns true if the next token in this scanner's input can be interpreted as a BigDecimal using the #nextBigDecimal method. The scanner does not advance past any input

## 返回值

true if and only if this scanner's next token is a valid BigDecimal

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this scanner is closed | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#hasNextBigDecimal}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员