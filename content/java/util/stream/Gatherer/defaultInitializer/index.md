---
title: defaultInitializer()
compat: java.util.stream.Gatherer#defaultInitializer
generated: true
---

# defaultInitializer()

```java
public static Supplier<A> defaultInitializer()
```

## 描述

默认的初始化器，表示该 Gatherer 无状态

`Gatherer` 的 `defaultInitializer` 是静态方法，不接收参数，返回 `Supplier<A>`。

> 规范原文：Returns an initializer which is the default initializer of a Gatherer. The returned initializer identifies that the owner Gatherer is stateless

## 返回值

the instance of the default initializer

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Gatherer#defaultInitializer}}

## 参见

- {{Jref java.util.stream.Gatherer#andThen}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Gatherer#combiner}} —— 同类的方法，放在一起看更清楚
- [`Gatherer`](../index.md) —— 这个类型的全部成员