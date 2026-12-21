---
title: accept()
compat: java.util.LongSummaryStatistics#accept
---

# accept()

```java
public void accept(int value)
public void accept(long value)
```

## 描述

`LongSummaryStatistics` 的 `accept` 把一个新值收录进统计信息。它有两个重载：

- `accept(int)`：先把 `int` 转成 `long`，再交给接收 `long` 的重载走同一套累积逻辑。
- `accept(long)`：把值收录进统计。

每次调用会把计数加一、把值累加到总和，并相应更新最小值与最大值；重复的值每一次调用都会被计入。该方法同时是 `LongConsumer` 与 `IntConsumer` 的函数式接口方法，所以实例可以直接作为回调目标，或以方法引用 `LongSummaryStatistics::accept` 的形式传给流的 `collect` 等接受消费者参数的方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要收录进统计的输入值；<code>int</code> 重载接收 <code>int</code>，<code>long</code> 重载接收 <code>long</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**收录 int 与 long**

<!-- doctest java/util/LongSummaryStatistics/LongSummaryStatisticsOps.java#accept-int -->
```java
LongSummaryStatistics accepted = new LongSummaryStatistics();
accepted.accept(10);
accepted.accept(20L);
accepted.accept(-5);
System.out.println("count=" + accepted.getCount() + ", sum=" + accepted.getSum()
        + ", min=" + accepted.getMin() + ", max=" + accepted.getMax());
// => count=3, sum=25, min=-5, max=20
System.out.println("average=" + accepted.getAverage());
// => average=8.333333333333334
```
<!-- /doctest -->

两个重载混用也可以，`int` 值会先拓宽成 `long`，统计口径完全一致。

**边界值**

<!-- doctest java/util/LongSummaryStatistics/LongSummaryStatisticsOps.java#accept-bounds -->
```java
LongSummaryStatistics extreme = new LongSummaryStatistics();
extreme.accept(Integer.MIN_VALUE);
extreme.accept(Integer.MAX_VALUE);
extreme.accept(Long.MIN_VALUE);
extreme.accept(Long.MAX_VALUE);
System.out.println("count=" + extreme.getCount() + ", min=" + extreme.getMin()
        + ", max=" + extreme.getMax() + ", sum=" + extreme.getSum());
// => count=4, min=-9223372036854775808, max=9223372036854775807, sum=-2
```
<!-- /doctest -->

`Integer.MIN_VALUE`、`Long.MAX_VALUE` 这类极值都会如实参与最小值、最大值的比较。总和按 `long` 累加，不检查溢出。

## 版本兼容性

{{Compat java.util.LongSummaryStatistics#accept-int, java.util.LongSummaryStatistics#accept-long}}

## 参见

- {{Jref java.util.LongSummaryStatistics#combine}}：把另一个统计对象的状态合并进来
- {{Jref java.util.LongSummaryStatistics#getCount}}：查看已收录多少个值
- [`LongSummaryStatistics`](../index.md)：这个类型的全部成员
