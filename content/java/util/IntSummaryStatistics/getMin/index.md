---
title: getMin()
compat: java.util.IntSummaryStatistics#getMin
---

# getMin()

```java
public final int getMin()
```

## 描述

`IntSummaryStatistics` 的 **`getMin`** 返回已记录数值中的最小值；如果还没有记录任何值，返回 `Integer.MAX_VALUE`。

`Integer.MAX_VALUE` 是空实例的哨兵初值，因为任何 `int` 值都小于等于它，第一个被记录的值（哪怕很大）也能正常更新最小值。这意味着只看返回值**无法区分**「没有记录」和「确实记录过 `Integer.MAX_VALUE`」，需要区分时请结合 {{Jref java.util.IntSummaryStatistics#getCount}} 是否为 `0`。

## 返回值

返回 `int`，即已记录数值中的最小值；没有任何记录时返回 `Integer.MAX_VALUE`（`2147483647`）。返回的是基本类型值，不涉及原对象身份。

## 示例

<!-- doctest java/util/IntSummaryStatistics/IntSummaryStatisticsJob075.java#getMin-basic -->
```java
{
    IntSummaryStatistics empty = new IntSummaryStatistics();
    System.out.println("没有值时 getMin() -> " + empty.getMin());
// => 没有值时 getMin() -> 2147483647
    IntSummaryStatistics values = new IntSummaryStatistics();
    values.accept(10);
    values.accept(-3);
    values.accept(7);
    System.out.println("10, -3, 7 中 getMin() -> " + values.getMin());
// => 10, -3, 7 中 getMin() -> -3
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IntSummaryStatistics#getMin}}

## 参见

- {{Jref java.util.IntSummaryStatistics#getMax}}：已记录数值中的最大值
- {{Jref java.util.IntSummaryStatistics#getCount}}：判断是否记录过值
- {{Jref java.util.IntSummaryStatistics#accept}}：记录数值时更新最小值
- [`IntSummaryStatistics`](../index.md) —— 这个类型的全部成员
