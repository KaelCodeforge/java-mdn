---
title: setWeekDate()
compat: java.util.GregorianCalendar#setWeekDate
generated: true
---

# setWeekDate()

`GregorianCalendar` 的 `setWeekDate` 是实例方法，接收 3 个参数。

```java
public void setWeekDate(int weekYear, int weekOfYear, int dayOfWeek)
```

> 规范原文：Sets this GregorianCalendar to the date given by the date specifiers - &lt;a href="#week_year"&gt;weekYear&lt;/a&gt;, weekOfYear, and dayOfWeek. weekOfYear follows the &lt;a href="#week_and_year"&gt;WEEK_OF_YEAR numbering&lt;/a&gt;. The dayOfWeek value must be one of the DAY_OF_WEEK values: SUNDAY to SATURDAY. Note that the numeric day-of-week representation differs from the ISO 8601 standard, and…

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

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.GregorianCalendar#setWeekDate}}

## 参见

- {{Jref java.util.GregorianCalendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.GregorianCalendar#clone}} —— 同类的方法，放在一起看更清楚
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员