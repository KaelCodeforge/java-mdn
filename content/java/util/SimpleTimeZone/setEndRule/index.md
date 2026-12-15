---
title: setEndRule()
compat: java.util.SimpleTimeZone#setEndRule
generated: true
---

# setEndRule()

`SimpleTimeZone` 的 `setEndRule` 是实例方法，接收 3 个参数，共 3 个重载。

```java
public void setEndRule(int endMonth, int endDay, int endTime)
public void setEndRule(int endMonth, int endDay, int endDayOfWeek, int endTime)
public void setEndRule(int endMonth, int endDay, int endDayOfWeek, int endTime, boolean after)
```

> 规范原文：Sets the daylight saving time end rule to a fixed date within a month. This method is equivalent to: &lt;pre&gt;setEndRule(endMonth, endDay, 0, endTime)&lt;/pre&gt;

> 其余重载：Sets the daylight saving time end rule. For example, if daylight saving time ends on the last Sunday in October at 2 am in wall clock time, you can set the end rule by calling: setEndRule(Calendar.OCTOBER, -1, Calendar.SUNDAY, 2*60*60*1000);

> 其余重载：Sets the daylight saving time end rule to a weekday before or after the given date within a month, e.g., the first Monday on or after the 8th

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>endMonth</code></dt>
<dd>The daylight saving time ending month. Month is a MONTH field value (0-based. e.g., 9 for…</dd>
<dt><code>endDay</code></dt>
<dd>The day of the month on which the daylight saving time ends</dd>
<dt><code>endTime</code></dt>
<dd>The daylight saving ending time in local wall clock time, (in milliseconds within the day)…</dd>
<dt><code>endDayOfWeek</code></dt>
<dd>The daylight saving time ending day-of-week. See the class description for the special cas…</dd>
<dt><code>after</code></dt>
<dd>If true, this rule selects the first endDayOfWeek on or after endDay. If false, this rule…</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SimpleTimeZone#setEndRule-int-int-int, java.util.SimpleTimeZone#setEndRule-int-int-int-int, java.util.SimpleTimeZone#setEndRule-int-int-int-int-boolean}}

## 参见

- {{Jref java.util.SimpleTimeZone#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SimpleTimeZone#equals}} —— 同类的方法，放在一起看更清楚
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员