---
title: getTimeInMillis()
compat: java.util.Calendar#getTimeInMillis
---

# getTimeInMillis()

```java
public long getTimeInMillis()
```

## 描述

以毫秒为单位返回本 `Calendar` 的时间值，即自 Epoch（1970-01-01T00:00:00Z）起的 UTC 毫秒偏移量。如果字段值尚未转换为时间值，调用本方法会先完成计算。它是获取时间值的原始形式，不创建 `Date` 对象；需要 `Date` 时见 {{Jref java.util.Calendar#getTime}}。

## 返回值

返回本 `Calendar` 当前的时间值，类型为 `long`，表示自 Epoch 起的 UTC 毫秒数；调用 `clear()` 后时间值为 0（对应 1970-01-01T00:00:00Z）。

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getTimeInMillis-basic -->
```java
Calendar millisCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
millisCal.clear();
System.out.println("clear() 后 = " + millisCal.getTimeInMillis());
// => clear() 后 = 0
millisCal.set(2024, Calendar.JUNE, 15, 10, 30, 0);
System.out.println("固定时间 = " + millisCal.getTimeInMillis());
// => 固定时间 = 1718447400000
millisCal.setTimeInMillis(0L);
System.out.println("setTimeInMillis(0) 后 YEAR = " + millisCal.get(Calendar.YEAR)
        + ", DAY_OF_MONTH = " + millisCal.get(Calendar.DAY_OF_MONTH));
// => setTimeInMillis(0) 后 YEAR = 1970, DAY_OF_MONTH = 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getTimeInMillis}}

## 参见

- {{Jref java.util.Calendar#getTime}}：以 `Date` 返回同一时间值
- {{Jref java.util.Calendar#setTimeInMillis}}：用毫秒值设置日历时间
- {{Jref java.util.Calendar#setTime}}：用 `Date` 设置日历时间
- [`Calendar`](../index.md)：这个类型的全部成员
