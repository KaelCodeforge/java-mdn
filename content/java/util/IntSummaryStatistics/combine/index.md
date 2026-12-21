---
title: combine()
compat: java.util.IntSummaryStatistics#combine
---

# combine()

```java
public void combine(java.util.IntSummaryStatistics other)
```

## 描述

`IntSummaryStatistics` 的 **`combine`** 把另一个 `IntSummaryStatistics` 的状态合并到当前实例：计数与总和分别相加，最小值取两者较小者，最大值取两者较大者。它让分区的统计结果可以合并回总结果，例如 `Stream.collect` 在并行执行时把各分区的统计两两合并。

合并只读取 `other` 的统计量，不修改 `other`；也不会保存原始数值。两边的总和相加时不做溢出检查，超出 `long` 范围会回绕。如果 `other` 是空实例（没有任何记录），当前实例的各统计量保持不变。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要合并进来的另一份统计结果。它不会被修改。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `other` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/IntSummaryStatistics/IntSummaryStatisticsJob075.java#combine-basic -->
```java
{
    IntSummaryStatistics left = new IntSummaryStatistics();
    left.accept(1);
    left.accept(8);
    IntSummaryStatistics right = new IntSummaryStatistics();
    right.accept(3);
    right.accept(6);
    left.combine(right);
    System.out.println("合并后: count=" + left.getCount()
            + "，sum=" + left.getSum()
            + "，min=" + left.getMin()
            + "，max=" + left.getMax()
            + "，average=" + left.getAverage());
// => 合并后: count=4，sum=18，min=1，max=8，average=4.5
    try {
        left.combine(null);
    } catch (NullPointerException e) {
        System.out.println("combine(null) 抛出 " + e.getClass().getSimpleName());
// => combine(null) 抛出 NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IntSummaryStatistics#combine}}

## 参见

- {{Jref java.util.IntSummaryStatistics#accept}}：逐值记录
- {{Jref java.util.IntSummaryStatistics#getAverage}}：合并后读平均值
- {{Jref java.util.IntSummaryStatistics#getMin}} 与 {{Jref java.util.IntSummaryStatistics#getMax}}：合并后读最值
- [`IntSummaryStatistics`](../index.md) —— 这个类型的全部成员
