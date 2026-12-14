---
title: collectingAndThen()
compat: java.util.stream.Collectors#collectingAndThen
generated: true
---

# collectingAndThen()

`Collectors` 的 `collectingAndThen` 是静态方法，接收 5 个参数，返回 `Collector<T, A, RR>`。

```java
public static Collector<T, A, RR> collectingAndThen(java.util.stream.Collector<T, A, R>, java.util.function.Function<R, RR>)
```

## 返回值

返回 `Collector<T, A, RR>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Collectors#collectingAndThen}}

## 参见

- {{Jref java.util.stream.Collectors#averagingDouble}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Collectors#averagingInt}} —— 同类的方法，放在一起看更清楚
- [`Collectors`](../index.md) —— 这个类型的全部成员