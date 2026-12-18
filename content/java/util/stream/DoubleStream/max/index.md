---
title: max()
compat: java.util.stream.DoubleStream#max
---

# max()

```java
public abstract OptionalDouble max()
```

## 描述

`DoubleStream` 的 **`max`** 返回流中最大元素的 `OptionalDouble`；流为空时返回空的 `OptionalDouble`。

这是**终止操作**（terminal operation），也是 `reduce(Double::max)` 的特例。比较使用浮点语义的特殊规则：

- 只要流中有任意元素是 `NaN`，最大值就是 `Double.NaN`；
- 与数值比较运算符不同，它认为 `-0.0` 严格小于 `+0.0`，所以同时含 `0.0` 与 `-0.0` 时最大的是 `0.0`。

## 返回值

返回一个 `OptionalDouble`：非空流里是最大元素，空流里是 `OptionalDouble.empty()`。调用方通过 `isPresent()` 判断是否有值再取 `getAsDouble()`，避免空流时取值抛出 `NoSuchElementException`。

## 示例

**正常、空流、NaN 与 ±0.0**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#max-basic -->
```java
System.out.println("max(1.5, -2.0, 3.25): " + DoubleStream.of(1.5, -2.0, 3.25).max());
// => max(1.5, -2.0, 3.25): OptionalDouble[3.25]
System.out.println("空流 max: " + DoubleStream.empty().max());
// => 空流 max: OptionalDouble.empty
OptionalDouble maxNan = DoubleStream.of(1.0, Double.NaN, 2.0).max();
System.out.println("含 NaN 时结果为 NaN: " + Double.isNaN(maxNan.getAsDouble()));
// => 含 NaN 时结果为 NaN: true
System.out.println("max(0.0, -0.0): " + DoubleStream.of(0.0, -0.0).max().getAsDouble());
// => max(0.0, -0.0): 0.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#max}}

## 参见

- {{Jref java.util.stream.DoubleStream#min}} —— 取最小元素
- {{Jref java.util.stream.DoubleStream#summaryStatistics}} —— 一次拿到最值、和、计数与平均值
- {{Jref java.util.stream.DoubleStream#reduce}} —— 自定义规约
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
