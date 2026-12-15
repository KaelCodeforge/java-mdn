---
title: accept()
compat: java.util.LongSummaryStatistics#accept
generated: true
---

# accept()

`LongSummaryStatistics` 的 `accept` 是实例方法，接收 1 个参数，共 2 个重载。

```java
public void accept(int value)
public void accept(long value)
```

> 规范原文：Records a new int value into the summary information

> 其余重载：Records a new long value into the summary information

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the input value</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.LongSummaryStatistics#accept-int, java.util.LongSummaryStatistics#accept-long}}

## 参见

- {{Jref java.util.LongSummaryStatistics#combine}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.LongSummaryStatistics#getAverage}} —— 同类的方法，放在一起看更清楚
- [`LongSummaryStatistics`](../index.md) —— 这个类型的全部成员