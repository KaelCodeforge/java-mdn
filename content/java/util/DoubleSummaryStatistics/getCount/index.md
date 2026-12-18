---
title: getCount()
compat: java.util.DoubleSummaryStatistics#getCount
---

# getCount()

```java
public final long getCount()
```

## 描述

返回已经记录到统计对象中的数值个数。

每次调用 {{Jref java.util.DoubleSummaryStatistics#accept}} 计数加一，调用 {{Jref java.util.DoubleSummaryStatistics#combine}} 则把另一个统计对象的计数加进来。计数对 `NaN`、无穷大和 `-0.0` 一视同仁，都会计入。

## 返回值

返回 `long`：已记录的数值个数。新建的空统计对象返回 `0`，不会返回负数。

## 示例

**初始计数为 0，`accept` 后递增**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#getCount-basic -->
```java
DoubleSummaryStatistics countStats = new DoubleSummaryStatistics();
System.out.println("初始计数 -> " + countStats.getCount());
// => 初始计数 -> 0
countStats.accept(1.0);
countStats.accept(Double.NaN);
countStats.accept(Double.POSITIVE_INFINITY);
System.out.println("接受 3 个值后计数 -> " + countStats.getCount());
// => 接受 3 个值后计数 -> 3
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.DoubleSummaryStatistics#getCount}}

## 参见

- {{Jref java.util.DoubleSummaryStatistics#accept}}：每记录一个值计数加一
- {{Jref java.util.DoubleSummaryStatistics#combine}}：合并另一个对象的计数
- {{Jref java.util.DoubleSummaryStatistics#getAverage}}：用计数计算平均值
- [`DoubleSummaryStatistics`](../index.md)：这个类型的全部成员
