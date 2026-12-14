---
title: flatMapToInt()
compat: java.util.stream.Stream#flatMapToInt
generated: true
---

# flatMapToInt()

摊平成 int 流

`Stream` 的 `flatMapToInt` 是实例方法，接收 2 个参数，返回 `IntStream`。

```java
public abstract IntStream flatMapToInt(java.util.function.Function<? super T, ? extends java.util.stream.IntStream>)
```

## 返回值

返回 `IntStream`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Stream#flatMapToInt}}

## 参见

- {{Jref java.util.stream.Stream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Stream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`Stream`](../index.md) —— 这个类型的全部成员