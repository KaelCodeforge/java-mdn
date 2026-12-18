---
title: setTimeInMillis()
compat: java.util.Calendar#setTimeInMillis
---

# setTimeInMillis()

```java
public void setTimeInMillis(long milliseconds)
```

## 描述

`Calendar` 的 **`setTimeInMillis(long)`** 方法用给定的 `long` 毫秒值设置当前时间。毫秒值表示自 1970 年 1 月 1 日 0 点 0 分 0 秒 GMT 起的 UTC 毫秒数，设置后会按当前时区重新计算全部日历字段。

## 参数

<dl class="api-list">
<dt><code>milliseconds</code></dt>
<dd>新的时间值，自纪元（1970-01-01T00:00:00Z）起的 UTC 毫秒数。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Calendar/CalendarJob009Setters.java#setTimeInMillis-basic -->
```java
Calendar millisCal = utc();
millisCal.setTimeInMillis(0L);
System.out.println("setTimeInMillis(0) -> " + ymd(millisCal) + " "
        + millisCal.get(Calendar.HOUR_OF_DAY) + " 点");
// => setTimeInMillis(0) -> 1970-1-1 0 点
millisCal.setTimeInMillis(1704067200000L);
System.out.println("setTimeInMillis(1704067200000) -> " + ymd(millisCal));
// => setTimeInMillis(1704067200000) -> 2024-1-1
System.out.println("getTime() 返回的 Date -> " + millisCal.getTime().getTime());
// => getTime() 返回的 Date -> 1704067200000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#setTimeInMillis}}

## 参见

- {{Jref java.util.Calendar#getTimeInMillis}} —— 读取当前毫秒时间
- {{Jref java.util.Calendar#setTime}} —— 用 `Date` 设置时间
- {{Jref java.util.Calendar#getTime}} —— 以 `Date` 形式读取时间
- [`Calendar`](../index.md) —— 这个类型的全部成员
