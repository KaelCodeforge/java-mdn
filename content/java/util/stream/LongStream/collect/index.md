---
title: collect()
compat: java.util.stream.LongStream#collect
generated: true
---

# collect()

`LongStream` 的 `collect` 是实例方法，接收 4 个参数，返回 `R`。

```java
public abstract R collect(java.util.function.Supplier<R>, java.util.function.ObjLongConsumer<R>, java.util.function.BiConsumer<R, R>)
```

## 返回值

返回 `R`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.LongStream#collect}}

## 参见

- {{Jref java.util.stream.LongStream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.LongStream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`LongStream`](../index.md) —— 这个类型的全部成员