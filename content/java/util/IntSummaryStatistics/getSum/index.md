---
title: getSum()
compat: java.util.IntSummaryStatistics#getSum
---

# getSum()

```java
public final long getSum()
```

## 描述

`IntSummaryStatistics` 的 **`getSum`** 返回已记录数值的总和；如果还没有记录任何值，返回 `0`。

总和用 `long` 保存，所以多个 `int` 相加不会像 `int` 那样在加到约 21 亿时就溢出；但官方说明该实现**不检查总和本身的溢出**，如果累加结果超出 `long` 范围，返回值会按二进制补码回绕。正负值相加按普通算术抵消。

## 返回值

返回 `long`，即已记录数值的总和；没有任何记录时返回 `0`。返回的是基本类型值，不涉及原对象身份。

## 示例

<!-- doctest java/util/IntSummaryStatistics/IntSummaryStatisticsJob075.java#getSum-basic -->
```java
{
    IntSummaryStatistics empty = new IntSummaryStatistics();
    System.out.println("没有值时 getSum() -> " + empty.getSum());
// => 没有值时 getSum() -> 0
    IntSummaryStatistics stats = new IntSummaryStatistics();
    stats.accept(1000000000);
    stats.accept(1000000000);
    System.out.println("两个 10 亿相加 getSum() -> " + stats.getSum());
// => 两个 10 亿相加 getSum() -> 2000000000
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IntSummaryStatistics#getSum}}

## 参见

- {{Jref java.util.IntSummaryStatistics#getAverage}}：总和除以计数得到平均值
- {{Jref java.util.IntSummaryStatistics#getCount}}：已记录数值的个数
- {{Jref java.util.IntSummaryStatistics#accept}}：记录数值时累加总和
- [`IntSummaryStatistics`](../index.md) —— 这个类型的全部成员
