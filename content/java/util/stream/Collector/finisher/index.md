---
title: finisher()
compat: java.util.stream.Collector#finisher
generated: true
---

# finisher()

把中间容器转成最终结果，直接返回容器时就是恒等变换

`Collector` 的 `finisher` 是实例方法，不接收参数，返回 `Function<A, R>`。

```java
public abstract Function<A, R> finisher()
```

## 返回值

返回 `Function<A, R>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Collector#finisher}}

## 参见

- {{Jref java.util.stream.Collector#accumulator}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Collector#characteristics}} —— 同类的方法，放在一起看更清楚
- [`Collector`](../index.md) —— 这个类型的全部成员