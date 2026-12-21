---
title: accept()
compat: java.util.DoubleSummaryStatistics#accept
---

# accept()

```java
public void accept(double value)
```

## 描述

把一个 `double` 值记录到统计信息中：计数加一，并更新总和、最小值与最大值。

这个方法就是 `java.util.function.DoubleConsumer` 的 `accept` 实现。每调用一次就相当于把 `value` 并入统计：`count` 递增、参与 `sum` 计算，并用 `Math.min` / `Math.max` 更新极值。因为 `Math.min` 与 `Math.max` 对 `NaN` 的传播规则，一旦传入 `NaN`，最小值与最大值也会变成 `NaN`；而计数仍会照常加一。传入 `-0.0` 和 `0.0` 时，最小值取 `-0.0`、最大值取 `0.0`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要记录的输入值。任何 <code>double</code> 值都合法，包括 <code>NaN</code>、正负无穷以及 <code>-0.0</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**记录普通值**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#accept-basic -->
```java
DoubleSummaryStatistics stats = new DoubleSummaryStatistics();
stats.accept(1.0);
stats.accept(2.0);
stats.accept(3.0);
System.out.println("accept 三个值 -> count=" + stats.getCount() + ", sum=" + stats.getSum()
        + ", average=" + stats.getAverage());
// => accept 三个值 -> count=3, sum=6.0, average=2.0
System.out.println("accept 三个值 -> min=" + stats.getMin() + ", max=" + stats.getMax());
// => accept 三个值 -> min=1.0, max=3.0
```
<!-- /doctest -->

**记录 `NaN` 会污染极值与总和**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#accept-nan -->
```java
DoubleSummaryStatistics nanStats = new DoubleSummaryStatistics();
nanStats.accept(1.0);
nanStats.accept(Double.NaN);
System.out.println("加入 NaN 后 count=" + nanStats.getCount()
        + ", min=" + nanStats.getMin() + ", max=" + nanStats.getMax());
// => 加入 NaN 后 count=2, min=NaN, max=NaN
```
<!-- /doctest -->

**作为 `DoubleConsumer` 直接传给 `forEach`**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#accept-as-consumer -->
```java
DoubleSummaryStatistics consumerStats = new DoubleSummaryStatistics();
DoubleStream.of(4.0, 8.0).forEach(consumerStats);
System.out.println("作为 DoubleConsumer 传给 forEach -> count=" + consumerStats.getCount()
        + ", sum=" + consumerStats.getSum());
// => 作为 DoubleConsumer 传给 forEach -> count=2, sum=12.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.DoubleSummaryStatistics#accept}}

## 参见

- {{Jref java.util.DoubleSummaryStatistics#combine}}：一次并入另一个统计对象的全部状态
- {{Jref java.util.DoubleSummaryStatistics#getCount}}：读取已记录的数值个数
- {{Jref java.util.DoubleSummaryStatistics#getSum}}：读取记录值的总和
- [`DoubleSummaryStatistics`](../index.md)：这个类型的全部成员
