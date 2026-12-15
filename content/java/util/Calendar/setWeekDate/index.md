---
title: setWeekDate()
compat: java.util.Calendar#setWeekDate
generated: true
---

# setWeekDate()

`Calendar` 的 `setWeekDate` 是实例方法，接收 3 个参数。

```java
public void setWeekDate(int weekYear, int weekOfYear, int dayOfWeek)
```

> 规范原文：Sets the week-based date parameters to the values with the given date specifiers - week year, week of year, and day of week. If the specified calendar doesn't support week dates, the build method will throw an IllegalArgumentException

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>weekYear</code></dt>
<dd>the week year</dd>
<dt><code>weekOfYear</code></dt>
<dd>the week number based on weekYear</dd>
<dt><code>dayOfWeek</code></dt>
<dd>the day of week value: one of the constants for the DAY_OF_WEEK field: SUNDAY, ..., SATURD…</dd>
</dl>

## 返回值

this Calendar.Builder

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#setWeekDate}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员