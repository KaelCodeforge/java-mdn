---
title: combiner()
compat: java.util.stream.Collector#combiner
generated: true
---

# combiner()

并行时把两个部分结果合并成一个

`Collector` 的 `combiner` 是实例方法，不接收参数，返回 `BinaryOperator<A>`。

```java
public abstract BinaryOperator<A> combiner()
```

## 返回值

返回 `BinaryOperator<A>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Collector#combiner}}

## 参见

- {{Jref java.util.stream.Collector#accumulator}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Collector#characteristics}} —— 同类的方法，放在一起看更清楚
- [`Collector`](../index.md) —— 这个类型的全部成员