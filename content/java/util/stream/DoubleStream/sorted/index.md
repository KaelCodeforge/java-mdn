---
title: sorted()
compat: java.util.stream.DoubleStream#sorted
---

# sorted()

```java
public abstract DoubleStream sorted()
```

## 描述

`DoubleStream` 的 **`sorted`** 返回一个按升序排列元素的新流。元素按照 `Double.compare(double, double)` 的规则排序。

这是一个**有状态的中间操作**（stateful intermediate operation）：需要先看到全部元素才能排序，因此不会像无状态操作那样逐个向下游传递。`Double.compare` 给出的顺序与数值比较基本一致，但有两点特殊：`NaN` 排在所有数之后（最大），`-0.0` 排在 `+0.0` 之前。

## 返回值

返回一个元素相同但按升序排列的新 `DoubleStream`，不是原流本身；空流排序后仍为空流，单元素流排序后不变。排序顺序由 `Double.compare` 定义。

## 示例

**排序、NaN 与 ±0.0**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#sorted-basic -->
```java
System.out.println("升序: " + Arrays.toString(DoubleStream.of(3.5, 1.5, 2.5).sorted().toArray()));
// => 升序: [1.5, 2.5, 3.5]
System.out.println("含 NaN 与 ±0.0: " + Arrays.toString(DoubleStream.of(Double.NaN, 1.0, -0.0, 0.0).sorted().toArray()));
// => 含 NaN 与 ±0.0: [-0.0, 0.0, 1.0, NaN]
System.out.println("空流: " + Arrays.toString(DoubleStream.empty().sorted().toArray()));
// => 空流: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#sorted}}

## 参见

- {{Jref java.util.stream.DoubleStream#distinct}} —— 去重
- {{Jref java.util.stream.DoubleStream#min}} —— 取最小值
- {{Jref java.util.stream.DoubleStream#max}} —— 取最大值
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
