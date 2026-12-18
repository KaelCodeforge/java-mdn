---
title: sum()
compat: java.util.stream.DoubleStream#sum
---

# sum()

```java
public abstract double sum()
```

## 描述

`DoubleStream` 的 **`sum`** 返回流中所有元素的和。

这是**终止操作**（terminal operation），也是规约的特例。浮点求和并不精确，因此它不等同于简单循环里的加法：加法的顺序由实现自行决定（为了兼顾速度与精度，实现可能使用补偿求和等方式），不保证固定顺序。

有两条边界规则需要记住：

- 只要流中有任意元素是 `NaN`，或者求和过程中结果曾变成 `NaN`，最终结果就是 `NaN`；
- 空流的和为 `0.0`。

按绝对值递增顺序排列元素通常能得到更精确的求和结果。

## 返回值

返回流中各元素之和，类型为 `double`；空流返回 `0.0`；含 `NaN` 时返回 `NaN`；含正负无穷时按浮点加法规则得到对应的无穷或 `NaN`。

## 示例

**正常求和、空流与 NaN**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#sum-basic -->
```java
System.out.println("1.5 + 2.5 + 3.0: " + DoubleStream.of(1.5, 2.5, 3.0).sum());
// => 1.5 + 2.5 + 3.0: 7.0
System.out.println("空流 sum: " + DoubleStream.empty().sum());
// => 空流 sum: 0.0
double nanSum = DoubleStream.of(1.0, Double.NaN, 2.0).sum();
System.out.println("含 NaN 时 isNaN: " + Double.isNaN(nanSum));
// => 含 NaN 时 isNaN: true
System.out.println("含无穷: " + DoubleStream.of(1.0, Double.POSITIVE_INFINITY).sum());
// => 含无穷: Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#sum}}

## 参见

- {{Jref java.util.stream.DoubleStream#reduce}} —— 通用的规约形式
- {{Jref java.util.stream.DoubleStream#average}} —— 求平均值
- {{Jref java.util.stream.DoubleStream#summaryStatistics}} —— 一次拿到和、最值、计数与平均值
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
