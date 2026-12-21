---
title: findAny()
compat: java.util.stream.DoubleStream#findAny
---

# findAny()

```java
public abstract OptionalDouble findAny()
```

## 描述

`findAny` 返回描述本流中某个元素的 `OptionalDouble`，如果流为空则返回空的 `OptionalDouble`。它是短路终结操作。该方法的行为明确是**非确定性的**：可以自由选择流中的任意元素，以便在并行操作中获得最大性能；代价是对同一数据源多次调用可能不会返回相同结果。如果需要稳定的结果，请改用 `findFirst`。

## 返回值

返回 `OptionalDouble`：流非空时包含任意一个被选中的元素，流为空时返回 `OptionalDouble.empty()`。在顺序有序流上通常取到第一个元素，但规范并不保证这一点，代码不应依赖。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#findAny-basic -->
```java
System.out.println("顺序流的 findAny: " + DoubleStream.of(1.5, 2.5, 3.5).findAny());
// => 顺序流的 findAny: OptionalDouble[1.5]
System.out.println("带过滤: " + DoubleStream.of(1.5, 2.5, 3.5).filter(x -> x > 2).findAny());
// => 带过滤: OptionalDouble[2.5]
System.out.println("空流: " + DoubleStream.empty().findAny());
// => 空流: OptionalDouble.empty
System.out.println("filter 后为空: " + DoubleStream.of(1.5, 2.5).filter(x -> x > 10).findAny());
// => filter 后为空: OptionalDouble.empty
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#findAny}}

## 参见

- {{Jref java.util.stream.DoubleStream#findFirst}}：返回第一个元素，结果稳定
- {{Jref java.util.stream.DoubleStream#filter}}：先筛选再查找
- {{Jref java.util.stream.DoubleStream#anyMatch}}：只判断是否存在匹配元素
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
