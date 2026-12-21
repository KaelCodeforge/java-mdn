---
title: setTimeZone()
compat: java.util.GregorianCalendar#setTimeZone
---

# setTimeZone()

```java
public void setTimeZone(java.util.TimeZone zone)
```

## 描述

`GregorianCalendar` 的 **`setTimeZone`** 设置日历使用的时区。

它覆写 `Calendar.setTimeZone`：除了把时区记到日历上，还会把新时区同步给 `GregorianCalendar` 内部用于日期计算的日历日期对象，确保之后 `computeFields` / `computeTime` 用的是同一个时区。

设置时区**不会改变日历表示的那个时间点**（毫秒值不变），改变的是之后读取 `HOUR_OF_DAY`、`DAY_OF_MONTH`、`DAY_OF_WEEK` 等字段时的解释方式：同一个瞬间在不同时区会得到不同的本地时间字段。

## 参数

<dl class="api-list">
<dt><code>zone</code></dt>
<dd>要使用的时区，例如 <code>TimeZone.getTimeZone("UTC")</code> 得到的对象。</dd>
</dl>

## 返回值

没有返回值。

## 示例

把 1970-01-01T00:00:00Z 这个瞬间放在 UTC 与 GMT+8 两个时区里看，小时字段分别是 0 和 8，而毫秒值保持为 0：

<!-- doctest java/util/GregorianCalendar/GregorianCalendarJob040.java#setTimeZone-basic -->
```java
GregorianCalendar zoneCal = utc();
zoneCal.setTimeInMillis(0L);
System.out.println("时区 UTC，1970-01-01T00:00:00Z 的小时 -> " + zoneCal.get(Calendar.HOUR_OF_DAY));
// => 时区 UTC，1970-01-01T00:00:00Z 的小时 -> 0
zoneCal.setTimeZone(TimeZone.getTimeZone("GMT+8"));
System.out.println("setTimeZone 后 getTimeZone().getID() -> " + zoneCal.getTimeZone().getID());
// => setTimeZone 后 getTimeZone().getID() -> GMT+08:00
System.out.println("同一瞬间在 GMT+8 的小时 -> " + zoneCal.get(Calendar.HOUR_OF_DAY));
// => 同一瞬间在 GMT+8 的小时 -> 8
System.out.println("瞬间毫秒值不变 -> " + (zoneCal.getTimeInMillis() == 0L));
// => 瞬间毫秒值不变 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.GregorianCalendar#setTimeZone}}

## 参见

- {{Jref java.util.GregorianCalendar#getTimeZone}} —— 读取当前时区
- {{Jref java.util.GregorianCalendar#toZonedDateTime}} —— 把日历连同当前时区转成 `ZonedDateTime`
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员
