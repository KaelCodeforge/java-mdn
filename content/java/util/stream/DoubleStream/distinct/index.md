---
title: distinct()
compat: java.util.stream.DoubleStream#distinct
---

# distinct()

```java
public abstract DoubleStream distinct()
```

## 描述

`distinct` 返回由本流中不重复元素组成的流。元素是否相等按 `Double.compare(double, double)` 判断：因此所有 `NaN` 互相视为相等，只保留一个；而 `0.0` 与 `-0.0` 被视为不同的值，两者都会保留。它是一个有状态中间操作，需要记住已经出现过的元素。

在有序并行流水线中 `distinct` 需要维护顺序约束，开销可能比较大。

## 返回值

返回去重后的新 `DoubleStream`；对于有遇到顺序的流，保留每个值首次出现的位置，相对顺序不变。空流返回空流。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#distinct-basic -->
```java
System.out.println("去重: " + Arrays.toString(DoubleStream.of(1.5, 2.5, 1.5, 3.5, 2.5).distinct().toArray()));
// => 去重: [1.5, 2.5, 3.5]
System.out.println("NaN 只留一个: " + Arrays.toString(DoubleStream.of(Double.NaN, 1.0, Double.NaN).distinct().toArray()));
// => NaN 只留一个: [NaN, 1.0]
System.out.println("0.0 与 -0.0 都保留: " + Arrays.toString(DoubleStream.of(-0.0, 0.0, 0.0, -0.0).distinct().toArray()));
// => 0.0 与 -0.0 都保留: [-0.0, 0.0]
System.out.println("保持首次出现顺序: " + Arrays.toString(DoubleStream.of(3.5, 1.5, 3.5, 2.5).distinct().toArray()));
// => 保持首次出现顺序: [3.5, 1.5, 2.5]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#distinct}}

## 参见

- {{Jref java.util.stream.DoubleStream#sorted}}：排序
- {{Jref java.util.stream.DoubleStream#filter}}：按条件筛选元素
- {{Jref java.util.stream.DoubleStream#boxed}}：用普通 <code>Stream</code> 的 <code>Collectors.toSet()</code> 去重
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
