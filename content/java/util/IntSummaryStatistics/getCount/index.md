---
title: getCount()
compat: java.util.IntSummaryStatistics#getCount
---

# getCount()

```java
public final long getCount()
```

## 描述

`IntSummaryStatistics` 的 **`getCount`** 返回已经记录进统计的数值个数：每次调用 {{Jref java.util.IntSummaryStatistics#accept}} 加一，合并另一份统计时把对方的计数加进来。

计数用 `long` 保存，不会因为记录数量多而像 `int` 那样提前溢出。刚创建或还没有接收任何值的实例返回 `0`，因此它也是判断这份统计是否「有数据」的依据之一。

## 返回值

返回 `long`，即已记录数值的个数；没有记录时返回 `0`。返回的是基本类型值，不涉及原对象身份。

## 示例

<!-- doctest java/util/IntSummaryStatistics/IntSummaryStatisticsJob075.java#getCount-basic -->
```java
{
    IntSummaryStatistics stats = new IntSummaryStatistics();
    System.out.println("初始 getCount() -> " + stats.getCount());
// => 初始 getCount() -> 0
    stats.accept(5);
    stats.accept(5);
    stats.accept(5);
    System.out.println("记录 3 次后 getCount() -> " + stats.getCount());
// => 记录 3 次后 getCount() -> 3
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IntSummaryStatistics#getCount}}

## 参见

- {{Jref java.util.IntSummaryStatistics#accept}}：每记录一个值计数加一
- {{Jref java.util.IntSummaryStatistics#getSum}}：已记录数值的总和
- {{Jref java.util.IntSummaryStatistics#getAverage}}：总和除以计数
- [`IntSummaryStatistics`](../index.md) —— 这个类型的全部成员
