---
title: getMax()
compat: java.util.IntSummaryStatistics#getMax
---

# getMax()

```java
public final int getMax()
```

## 描述

`IntSummaryStatistics` 的 **`getMax`** 返回已记录数值中的最大值；如果还没有记录任何值，返回 `Integer.MIN_VALUE`。

`Integer.MIN_VALUE` 是空实例的哨兵初值，因为任何 `int` 值都大于等于它，第一个被记录的负值也能正常更新最大值。这意味着只看返回值**无法区分**「没有记录」和「确实记录过 `Integer.MIN_VALUE`」，需要区分时请结合 {{Jref java.util.IntSummaryStatistics#getCount}} 是否为 `0`。

## 返回值

返回 `int`，即已记录数值中的最大值；没有任何记录时返回 `Integer.MIN_VALUE`（`-2147483648`）。返回的是基本类型值，不涉及原对象身份。

## 示例

<!-- doctest java/util/IntSummaryStatistics/IntSummaryStatisticsJob075.java#getMax-basic -->
```java
{
    IntSummaryStatistics empty = new IntSummaryStatistics();
    System.out.println("没有值时 getMax() -> " + empty.getMax());
// => 没有值时 getMax() -> -2147483648
    IntSummaryStatistics negatives = new IntSummaryStatistics();
    negatives.accept(-10);
    negatives.accept(-3);
    negatives.accept(-7);
    System.out.println("全是负数时 getMax() -> " + negatives.getMax());
// => 全是负数时 getMax() -> -3
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IntSummaryStatistics#getMax}}

## 参见

- {{Jref java.util.IntSummaryStatistics#getMin}}：已记录数值中的最小值
- {{Jref java.util.IntSummaryStatistics#getCount}}：判断是否记录过值
- {{Jref java.util.IntSummaryStatistics#accept}}：记录数值时更新最大值
- [`IntSummaryStatistics`](../index.md) —— 这个类型的全部成员
