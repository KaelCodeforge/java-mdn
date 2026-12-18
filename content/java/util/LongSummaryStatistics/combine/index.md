---
title: combine()
compat: java.util.LongSummaryStatistics#combine
---

# combine()

```java
public void combine(java.util.LongSummaryStatistics other)
```

## 描述

`LongSummaryStatistics` 的 `combine` 把另一个 `LongSummaryStatistics` 的状态合并进当前对象：计数与总和相加，最小值取两者的较小者，最大值取两者的较大者。

合并之后，平均值等由计数与总和导出的统计量会自动反映两边合起来的结果。它常和 `accept` 一起以 `LongSummaryStatistics::combine` 的方法引用形式交给流的 `collect`，用于合并并行分片各自算出的局部统计。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要合并进来的另一个 <code>LongSummaryStatistics</code>；合并后 <code>other</code> 自身的状态不变。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `other` 为 `null` | `NullPointerException` |

## 示例

**合并两个统计对象**

<!-- doctest java/util/LongSummaryStatistics/LongSummaryStatisticsOps.java#combine-basic -->
```java
LongSummaryStatistics left = new LongSummaryStatistics();
left.accept(1);
left.accept(2);
LongSummaryStatistics right = new LongSummaryStatistics();
right.accept(10);
right.accept(20);
right.accept(30L);
left.combine(right);
System.out.println("合并后: count=" + left.getCount() + ", sum=" + left.getSum()
        + ", min=" + left.getMin() + ", max=" + left.getMax()
        + ", average=" + left.getAverage());
// => 合并后: count=5, sum=63, min=1, max=30, average=12.6
LongSummaryStatistics onlyEmpty = new LongSummaryStatistics();
onlyEmpty.combine(new LongSummaryStatistics());
System.out.println("合并空统计后仍为空: count=" + onlyEmpty.getCount()
        + ", sum=" + onlyEmpty.getSum() + ", min=" + onlyEmpty.getMin()
        + ", max=" + onlyEmpty.getMax());
// => 合并空统计后仍为空: count=0, sum=0, min=9223372036854775807, max=-9223372036854775808
```
<!-- /doctest -->

合并后的最小值、最大值、计数、总和都是两边的汇总结果。合并一个空统计对象不会改变当前状态：空对象的计数与总和都是 `0`，初值 `min = Long.MAX_VALUE`、`max = Long.MIN_VALUE` 也不会影响比较结果。

**合并 null**

<!-- doctest java/util/LongSummaryStatistics/LongSummaryStatisticsOps.java#combine-null -->
```java
LongSummaryStatistics target = new LongSummaryStatistics();
target.accept(5);
try {
    target.combine(null);
} catch (NullPointerException e) {
    System.out.println("combine(null) 抛 " + e.getClass().getSimpleName());
// => combine(null) 抛 NullPointerException
}
System.out.println("异常后自身状态未被修改: count=" + target.getCount() + ", sum=" + target.getSum());
// => 异常后自身状态未被修改: count=1, sum=5
```
<!-- /doctest -->

传入 `null` 会在读取 `other` 的状态时抛出 `NullPointerException`，抛出前当前对象尚未被修改。

## 版本兼容性

{{Compat java.util.LongSummaryStatistics#combine}}

## 参见

- {{Jref java.util.LongSummaryStatistics#accept-int}}：向统计对象逐个收录值
- {{Jref java.util.LongSummaryStatistics#getCount}}：查看合并后的计数
- {{Jref java.util.LongSummaryStatistics#getAverage}}：由计数与总和导出的平均值
- [`LongSummaryStatistics`](../index.md)：这个类型的全部成员
