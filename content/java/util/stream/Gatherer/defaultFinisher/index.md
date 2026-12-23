---
title: defaultFinisher()
compat: java.util.stream.Gatherer#defaultFinisher
generated: true
---

# defaultFinisher()

```java
public static BiConsumer<A, Gatherer.Downstream<? super R>> defaultFinisher()
```

## 描述

默认的终结器，表示输入结束时无需额外动作

`Gatherer` 的 `defaultFinisher` 是静态方法，不接收参数，返回 `BiConsumer<A, Gatherer.Downstream<? super R>>`。

> 规范原文：Returns a finisher which is the default finisher of a Gatherer. The returned finisher identifies that the owning Gatherer performs no additional actions at the end of input

## 返回值

the instance of the default finisher

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Gatherer#defaultFinisher}}

## 参见

- {{Jref java.util.stream.Gatherer#andThen}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Gatherer#combiner}} —— 同类的方法，放在一起看更清楚
- [`Gatherer`](../index.md) —— 这个类型的全部成员