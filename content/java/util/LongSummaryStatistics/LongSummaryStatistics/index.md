---
title: LongSummaryStatistics(...)
compat: java.util.LongSummaryStatistics#LongSummaryStatistics
generated: true
---

# LongSummaryStatistics(...)

`LongSummaryStatistics` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
public LongSummaryStatistics()
```

> 规范原文：A state object for collecting statistics such as count, min, max, sum, and average. This class is designed to work with (though does not require) streams. For example, you can compute summary statistics on a stream of longs with: &lt;pre&gt; LongSummaryStatistics stats = longStream.collect(LongSummaryStatistics::new, LongSummaryStatistics::accept, LongSummaryStatistics::combine); &lt;/pre&gt; Long…

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.LongSummaryStatistics#LongSummaryStatistics}}

## 参见

- {{Jref java.util.LongSummaryStatistics#accept-int}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.LongSummaryStatistics#combine}} —— 同类的方法，放在一起看更清楚
- [`LongSummaryStatistics`](../index.md) —— 这个类型的全部成员