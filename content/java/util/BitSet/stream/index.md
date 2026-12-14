---
title: stream()
compat: java.util.BitSet#stream
generated: true
---

# stream()

`BitSet` 的 `stream` 是实例方法，不接收参数，返回 `IntStream`。

```java
public IntStream stream()
```

> 规范原文：Returns a stream of indices for which this BitSet contains a bit in the set state. The indices are returned in order, from lowest to highest. The size of the stream is the number of bits in the set state, equal to the value returned by the #cardinality() method. The bit set must remain constant during the execution of the terminal stream operation. Otherwise, the result of the terminal stream oper…

## 返回值

a stream of integers representing set indices

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.BitSet#stream}}

## 参见

- {{Jref java.util.BitSet#and}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.BitSet#andNot}} —— 同类的方法，放在一起看更清楚
- [`BitSet`](../index.md) —— 这个类型的全部成员