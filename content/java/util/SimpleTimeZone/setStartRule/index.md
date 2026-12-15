---
title: setStartRule()
compat: java.util.SimpleTimeZone#setStartRule
generated: true
---

# setStartRule()

`SimpleTimeZone` 的 `setStartRule` 是实例方法，接收 3 个参数，共 3 个重载。

```java
public void setStartRule(int startMonth, int startDay, int startTime)
public void setStartRule(int startMonth, int startDay, int startDayOfWeek, int startTime)
public void setStartRule(int startMonth, int startDay, int startDayOfWeek, int startTime, boolean after)
```

> 规范原文：Sets the daylight saving time start rule to a fixed date within a month. This method is equivalent to: &lt;pre&gt;setStartRule(startMonth, startDay, 0, startTime)&lt;/pre&gt;

> 其余重载：Sets the daylight saving time start rule. For example, if daylight saving time starts on the first Sunday in April at 2 am in local wall clock time, you can set the start rule by calling: &lt;pre&gt;setStartRule(Calendar.APRIL, 1, Calendar.SUNDAY, 2*60*60*1000);&lt;/pre&gt;

> 其余重载：Sets the daylight saving time start rule to a weekday before or after the given date within a month, e.g., the first Monday on or after the 8th

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>startMonth</code></dt>
<dd>The daylight saving time starting month. Month is a MONTH field value (0-based. e.g., 0 fo…</dd>
<dt><code>startDay</code></dt>
<dd>The day of the month on which the daylight saving time starts</dd>
<dt><code>startTime</code></dt>
<dd>The daylight saving time starting time in local wall clock time, which is local standard t…</dd>
<dt><code>startDayOfWeek</code></dt>
<dd>The daylight saving time starting day-of-week. See the class description for the special c…</dd>
<dt><code>after</code></dt>
<dd>If true, this rule selects the first dayOfWeek on or after dayOfMonth. If false, this rule…</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SimpleTimeZone#setStartRule-int-int-int, java.util.SimpleTimeZone#setStartRule-int-int-int-int, java.util.SimpleTimeZone#setStartRule-int-int-int-int-boolean}}

## 参见

- {{Jref java.util.SimpleTimeZone#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SimpleTimeZone#equals}} —— 同类的方法，放在一起看更清楚
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员