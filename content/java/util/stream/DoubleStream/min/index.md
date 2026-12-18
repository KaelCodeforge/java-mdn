---
title: min()
compat: java.util.stream.DoubleStream#min
---

# min()

```java
public abstract OptionalDouble min()
```

## 描述

`DoubleStream` 的 **`min`** 返回流中最小元素的 `OptionalDouble`；流为空时返回空的 `OptionalDouble`。

这是**终止操作**（terminal operation），也是 `reduce(Double::min)` 的特例。比较遵循与 `max` 相同的浮点规则：

- 只要流中有任意元素是 `NaN`，最小值就是 `Double.NaN`；
- 认为 `-0.0` 严格小于 `+0.0`，所以同时含 `0.0` 与 `-0.0` 时最小的是 `-0.0`。

## 返回值

返回一个 `OptionalDouble`：非空流里是最小元素，空流里是 `OptionalDouble.empty()`。使用前先 `isPresent()` 或配合 `orElse` 处理空流。

## 示例

**正常、空流、NaN 与 ±0.0**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#min-basic -->
```java
System.out.println("min(1.5, -2.0, 3.25): " + DoubleStream.of(1.5, -2.0, 3.25).min());
// => min(1.5, -2.0, 3.25): OptionalDouble[-2.0]
System.out.println("空流 min: " + DoubleStream.empty().min());
// => 空流 min: OptionalDouble.empty
OptionalDouble minNan = DoubleStream.of(1.0, Double.NaN, 2.0).min();
System.out.println("含 NaN 时结果为 NaN: " + Double.isNaN(minNan.getAsDouble()));
// => 含 NaN 时结果为 NaN: true
System.out.println("min(0.0, -0.0): " + DoubleStream.of(0.0, -0.0).min().getAsDouble());
// => min(0.0, -0.0): -0.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#min}}

## 参见

- {{Jref java.util.stream.DoubleStream#max}} —— 取最大元素
- {{Jref java.util.stream.DoubleStream#summaryStatistics}} —— 一次拿到最值、和、计数与平均值
- {{Jref java.util.stream.DoubleStream#reduce}} —— 自定义规约
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
