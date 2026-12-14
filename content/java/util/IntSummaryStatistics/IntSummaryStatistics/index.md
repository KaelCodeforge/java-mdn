---
title: IntSummaryStatistics(...)
compat: java.util.IntSummaryStatistics#IntSummaryStatistics
generated: true
---

# IntSummaryStatistics(...)

`IntSummaryStatistics` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
public IntSummaryStatistics()
```

> 规范原文：A state object for collecting statistics such as count, min, max, sum, and average. This class is designed to work with (though does not require) streams. For example, you can compute summary statistics on a stream of ints with: &lt;pre&gt; IntSummaryStatistics stats = intStream.collect(IntSummaryStatistics::new, IntSummaryStatistics::accept, IntSummaryStatistics::combine); &lt;/pre&gt; IntSummary…

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.IntSummaryStatistics#IntSummaryStatistics}}

## 参见

- {{Jref java.util.IntSummaryStatistics#accept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.IntSummaryStatistics#combine}} —— 同类的方法，放在一起看更清楚
- [`IntSummaryStatistics`](../index.md) —— 这个类型的全部成员