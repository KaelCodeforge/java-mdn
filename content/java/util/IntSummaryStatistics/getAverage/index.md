---
title: getAverage()
compat: java.util.IntSummaryStatistics#getAverage
---

# getAverage()

```java
public final double getAverage()
```

## 描述

`IntSummaryStatistics` 的 **`getAverage`** 返回已记录数值的算术平均值，即总和除以计数；如果还没有记录任何值，返回 `0.0`。

平均值以 `double` 返回，即使总和能被计数整除也不是精确的十进制小数（例如 `2.0` 可以精确表示，而 `1.0 / 3` 只能得到近似值）。实现先把总和 `long` 转成 `double` 再除以计数，因此总和很大时可能损失低位精度。没有记录值时不会抛出除零异常，而是直接返回 `0.0`。

## 返回值

返回 `double`，即已记录数值的算术平均值；没有任何记录时返回 `0.0`。返回的是基本类型值，不涉及原对象身份。

## 示例

<!-- doctest java/util/IntSummaryStatistics/IntSummaryStatisticsJob075.java#getAverage-basic -->
```java
{
    IntSummaryStatistics empty = new IntSummaryStatistics();
    System.out.println("没有值时 getAverage() -> " + empty.getAverage());
// => 没有值时 getAverage() -> 0.0
    IntSummaryStatistics odd = new IntSummaryStatistics();
    odd.accept(1);
    odd.accept(2);
    System.out.println("1 和 2 的平均值 -> " + odd.getAverage());
// => 1 和 2 的平均值 -> 1.5
    IntSummaryStatistics exact = new IntSummaryStatistics();
    exact.accept(2);
    exact.accept(4);
    System.out.println("2 和 4 的平均值 -> " + exact.getAverage());
// => 2 和 4 的平均值 -> 3.0
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IntSummaryStatistics#getAverage}}

## 参见

- {{Jref java.util.IntSummaryStatistics#getSum}}：平均值背后的总和
- {{Jref java.util.IntSummaryStatistics#getCount}}：平均值背后的计数值
- [`IntSummaryStatistics`](../index.md) —— 这个类型的全部成员
