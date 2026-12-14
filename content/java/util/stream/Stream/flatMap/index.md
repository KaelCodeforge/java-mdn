---
title: flatMap()
compat: java.util.stream.Stream#flatMap
generated: true
---

# flatMap()

每个元素映射成一条流，再把所有流摊平成一条

`Stream` 的 `flatMap` 是实例方法，接收 2 个参数，返回 `Stream<R>`。

```java
public abstract Stream<R> flatMap(java.util.function.Function<? super T, ? extends java.util.stream.Stream<? extends R>>)
```

## 返回值

返回 `Stream<R>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Stream#flatMap}}

## 参见

- {{Jref java.util.stream.Stream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Stream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`Stream`](../index.md) —— 这个类型的全部成员