---
title: finisher()
compat: java.util.stream.Gatherer#finisher
generated: true
---

# finisher()

```java
public BiConsumer<A, Gatherer.Downstream<? super R>> finisher()
```

## 描述

输入结束时执行的终结动作

`Gatherer` 的 `finisher` 是实例方法，不接收参数，返回 `BiConsumer<A, Gatherer.Downstream<? super R>>`。

> 规范原文：A function which accepts the final intermediate state and a Downstream object, allowing to perform a final action at the end of input elements

## 返回值

a function which transforms the intermediate result to the final result(s) which are then passed on to the provided Downstream

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Gatherer#finisher}}

## 参见

- {{Jref java.util.stream.Gatherer#andThen}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Gatherer#combiner}} —— 同类的方法，放在一起看更清楚
- [`Gatherer`](../index.md) —— 这个类型的全部成员