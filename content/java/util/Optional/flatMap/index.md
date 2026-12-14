---
title: flatMap()
compat: java.util.Optional#flatMap
generated: true
---

# flatMap()

映射成一个 Optional，结果不会再套一层

`Optional` 的 `flatMap` 是实例方法，接收 2 个参数，返回 `Optional<U>`。

```java
public Optional<U> flatMap(java.util.function.Function<? super T, java.util.Optional<U>>)
```

## 返回值

返回 `Optional<U>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Optional#flatMap}}

## 参见

- {{Jref java.util.Optional#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Optional#equals}} —— 同类的方法，放在一起看更清楚
- [`Optional`](../index.md) —— 这个类型的全部成员