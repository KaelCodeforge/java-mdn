---
title: combine()
compat: java.util.DoubleSummaryStatistics#combine
---

# combine()

```java
public void combine(java.util.DoubleSummaryStatistics other)
```

## 描述

把另一个 `DoubleSummaryStatistics` 的状态并入当前对象：计数与总和相加，最小值取两者较小者，最大值取两者较大者；传入的 `other` 本身保持不变。

这个方法用于合并两份分别统计的结果，最典型的场景是并行流或分治计算中把各分区的局部统计合并成全局统计。合并后当前对象的状态相当于按任意顺序记录过两者的全部数值，计数、总和、极值都正确。

如果当前对象还是空的（最小值是正无穷、最大值是负无穷），合并后极值会正确来自 `other`；如果 `other` 为空，则当前对象的状态不受影响。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要合并进来的另一个 <code>DoubleSummaryStatistics</code>。它的状态不会被修改。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `other` 为 `null` | `NullPointerException` |

## 示例

**合并两个统计对象**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#combine-basic -->
```java
DoubleSummaryStatistics left = new DoubleSummaryStatistics();
left.accept(1.0);
left.accept(2.0);
DoubleSummaryStatistics right = new DoubleSummaryStatistics();
right.accept(10.0);
right.accept(20.0);
left.combine(right);
System.out.println("合并后 count=" + left.getCount() + ", sum=" + left.getSum()
        + ", min=" + left.getMin() + ", max=" + left.getMax()
        + ", average=" + left.getAverage());
// => 合并后 count=4, sum=33.0, min=1.0, max=20.0, average=8.25
System.out.println("被合并的 right 不受影响 count=" + right.getCount()
        + ", sum=" + right.getSum());
// => 被合并的 right 不受影响 count=2, sum=30.0
```
<!-- /doctest -->

**传入 `null` 抛 `NullPointerException`**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#combine-null -->
```java
DoubleSummaryStatistics target = new DoubleSummaryStatistics();
try {
    target.combine(null);
} catch (NullPointerException e) {
    System.out.println("combine(null) -> " + e.getClass().getSimpleName());
// => combine(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.DoubleSummaryStatistics#combine}}

## 参见

- {{Jref java.util.DoubleSummaryStatistics#accept}}：逐个记录数值
- {{Jref java.util.DoubleSummaryStatistics#getCount}}：读取合并后的计数
- {{Jref java.util.DoubleSummaryStatistics#getAverage}}：读取合并后的平均值
- [`DoubleSummaryStatistics`](../index.md)：这个类型的全部成员
