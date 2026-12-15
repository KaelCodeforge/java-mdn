---
title: combine()
compat: java.util.DoubleSummaryStatistics#combine
generated: true
---

# combine()

`DoubleSummaryStatistics` 的 `combine` 是实例方法，接收 1 个参数。

```java
public void combine(java.util.DoubleSummaryStatistics other)
```

> 规范原文：Combines the state of another DoubleSummaryStatistics into this one

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>other</code></dt>
<dd>another DoubleSummaryStatistics</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if other is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.DoubleSummaryStatistics#combine}}

## 参见

- {{Jref java.util.DoubleSummaryStatistics#accept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.DoubleSummaryStatistics#getAverage}} —— 同类的方法，放在一起看更清楚
- [`DoubleSummaryStatistics`](../index.md) —— 这个类型的全部成员