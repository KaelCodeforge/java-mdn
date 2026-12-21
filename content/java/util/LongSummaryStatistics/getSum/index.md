---
title: getSum()
compat: java.util.LongSummaryStatistics#getSum
---

# getSum()

```java
public final long getSum()
```

## 描述

`LongSummaryStatistics` 的 `getSum` 返回已收录值的总和；一个值都还没有收录时返回 `0`。

每次 `accept` 把值累加到总和，`combine` 时把另一方的总和加进来。总和按 `long` 相加，实现**不检查溢出**：结果超出 `long` 范围时会按二补数规则回绕，得到错误的总和，同时也影响 `getAverage` 的结果。

## 返回值

返回 `long`：已收录值的总和；没有收录任何值时返回 `0`。

## 示例

**正负值求和**

<!-- doctest java/util/LongSummaryStatistics/LongSummaryStatisticsOps.java#get-sum -->
```java
LongSummaryStatistics sumEmpty = new LongSummaryStatistics();
System.out.println("空统计的 sum: " + sumEmpty.getSum());
// => 空统计的 sum: 0
LongSummaryStatistics sumStats = new LongSummaryStatistics();
sumStats.accept(10);
sumStats.accept(-3);
sumStats.accept(20L);
System.out.println("sum: " + sumStats.getSum());
// => sum: 27
```
<!-- /doctest -->

**溢出不做检查**

<!-- doctest java/util/LongSummaryStatistics/LongSummaryStatisticsOps.java#get-sum-overflow -->
```java
LongSummaryStatistics overflow = new LongSummaryStatistics();
overflow.accept(Long.MAX_VALUE);
overflow.accept(Long.MAX_VALUE);
System.out.println("两个 Long.MAX_VALUE 的 sum: " + overflow.getSum());
// => 两个 Long.MAX_VALUE 的 sum: -2
```
<!-- /doctest -->

两个 `Long.MAX_VALUE` 相加超出 `long` 上限，回绕成 `-2`。需要精确处理大数求和时，要在业务侧改用 `BigInteger` 或自行做溢出检查。

## 版本兼容性

{{Compat java.util.LongSummaryStatistics#getSum}}

## 参见

- {{Jref java.util.LongSummaryStatistics#getAverage}}：总和除以计数得到的平均值
- {{Jref java.util.LongSummaryStatistics#accept-int}}：向统计对象收录值
- [`LongSummaryStatistics`](../index.md)：这个类型的全部成员
