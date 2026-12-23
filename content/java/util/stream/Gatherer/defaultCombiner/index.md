---
title: defaultCombiner()
compat: java.util.stream.Gatherer#defaultCombiner
generated: true
---

# defaultCombiner()

```java
public static BinaryOperator<A> defaultCombiner()
```

## 描述

默认的合并器，表示该 Gatherer 只能顺序求值

`Gatherer` 的 `defaultCombiner` 是静态方法，不接收参数，返回 `BinaryOperator<A>`。

> 规范原文：Returns a combiner which is the default combiner of a Gatherer. The returned combiner identifies that the owning Gatherer must only be evaluated sequentially

## 返回值

the instance of the default combiner

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Gatherer#defaultCombiner}}

## 参见

- {{Jref java.util.stream.Gatherer#andThen}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Gatherer#combiner}} —— 同类的方法，放在一起看更清楚
- [`Gatherer`](../index.md) —— 这个类型的全部成员