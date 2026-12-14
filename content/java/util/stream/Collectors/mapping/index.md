---
title: mapping()
compat: java.util.stream.Collectors#mapping
generated: true
---

# mapping()

`Collectors` 的 `mapping` 是静态方法，接收 5 个参数，返回 `Collector<T, ?, R>`。

```java
public static Collector<T, ?, R> mapping(java.util.function.Function<? super T, ? extends U>, java.util.stream.Collector<? super U, A, R>)
```

## 返回值

返回 `Collector<T, ?, R>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Collectors#mapping}}

## 参见

- {{Jref java.util.stream.Collectors#averagingDouble}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Collectors#averagingInt}} —— 同类的方法，放在一起看更清楚
- [`Collectors`](../index.md) —— 这个类型的全部成员