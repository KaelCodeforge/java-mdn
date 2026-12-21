---
title: accept()
compat: java.util.IntSummaryStatistics#accept
---

# accept()

```java
public void accept(int value)
```

## 描述

`IntSummaryStatistics` 的 **`accept`** 把一个 `int` 值记录进当前统计：计数加一、总和累加该值、用该值更新最小值与最大值。它实现了 `IntConsumer` 接口，因此可以直接作为 `IntStream` 的消费动作，或写成方法引用 `IntSummaryStatistics::accept` 交给 `Stream.collect`。

每调用一次就多记录一个值；同一个值重复记录会重复计数、重复累加，最小值与最大值则按数值比较取小、取大。这个方法不检查总和是否溢出。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要记录进统计的输入值。任何 <code>int</code> 值都合法，包括负数和最值 <code>Integer.MIN_VALUE</code>、<code>Integer.MAX_VALUE</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/IntSummaryStatistics/IntSummaryStatisticsJob075.java#accept-basic -->
```java
{
    IntSummaryStatistics stats = new IntSummaryStatistics();
    stats.accept(10);
    stats.accept(-4);
    stats.accept(7);
    System.out.println("接受 10, -4, 7 后: count=" + stats.getCount()
            + "，sum=" + stats.getSum()
            + "，min=" + stats.getMin()
            + "，max=" + stats.getMax());
// => 接受 10, -4, 7 后: count=3，sum=13，min=-4，max=10
    stats.accept(-4);
    System.out.println("重复值也算一次: count=" + stats.getCount()
            + "，sum=" + stats.getSum()
            + "，min=" + stats.getMin());
// => 重复值也算一次: count=4，sum=9，min=-4
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IntSummaryStatistics#accept}}

## 参见

- {{Jref java.util.IntSummaryStatistics#combine}}：把另一份统计合并进来
- {{Jref java.util.IntSummaryStatistics#getCount}}：读记录了多少个值
- {{Jref java.util.IntSummaryStatistics#getSum}}：读当前总和
- [`IntSummaryStatistics`](../index.md) —— 这个类型的全部成员
