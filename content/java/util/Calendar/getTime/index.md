---
title: getTime()
compat: java.util.Calendar#getTime
---

# getTime()

```java
public final Date getTime()
```

## 描述

返回一个 `Date` 对象，表示本 `Calendar` 的时间值，即自 Epoch（1970-01-01T00:00:00Z）起的毫秒偏移量。每次调用都返回**新的** `Date` 对象，修改返回的 `Date` 不会影响本 `Calendar`；如果只需要毫秒数值，直接用 {{Jref java.util.Calendar#getTimeInMillis}}，无需创建临时对象。反过来，要把日历重置为某个时刻，见 {{Jref java.util.Calendar#setTime}}。

## 返回值

返回表示本 `Calendar` 时间值的新 `Date` 对象，其 `getTime()` 等于 {{Jref java.util.Calendar#getTimeInMillis}} 的返回值；返回的 `Date` 与日历不共享内部状态。本方法是 `final` 方法，不能被覆写。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getTime-basic -->
```java
Calendar timeCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
timeCal.clear();
timeCal.set(2024, Calendar.JUNE, 15, 10, 30, 0);
Date date = timeCal.getTime();
System.out.println("getTime() 毫秒值 = " + date.getTime());
// => getTime() 毫秒值 = 1718447400000
System.out.println("与 getTimeInMillis 一致 = " + (date.getTime() == timeCal.getTimeInMillis()));
// => 与 getTimeInMillis 一致 = true
System.out.println("每次返回新对象 = " + (timeCal.getTime() != timeCal.getTime()));
// => 每次返回新对象 = true
Date copy = timeCal.getTime();
copy.setTime(0L);
System.out.println("修改返回的 Date 不影响 Calendar = " + timeCal.getTimeInMillis());
// => 修改返回的 Date 不影响 Calendar = 1718447400000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getTime}}

## 参见

- {{Jref java.util.Calendar#getTimeInMillis}}：以 `long` 返回同一时间值
- {{Jref java.util.Calendar#setTime}}：用 `Date` 设置日历时间
- {{Jref java.util.Calendar#setTimeInMillis}}：用毫秒值设置日历时间
- [`Calendar`](../index.md)：这个类型的全部成员
