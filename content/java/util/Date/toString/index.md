---
title: toString()
compat: java.util.Date#toString
---

# toString()

```java
public String toString()
```

## 描述

`Date` 的 **`toString()`** 方法把此 `Date` 对象转换为如下形式的字符串：

```text
dow mon dd hh:mm:ss zzz yyyy
```

其中 `dow` 是星期（`Sun` 到 `Sat`），`mon` 是月份（`Jan` 到 `Dec`），`dd` 是 01 到 31 的两位日期，`hh` 是 00 到 23 的两位小时，`mm` 是 00 到 59 的两位分钟，`ss` 是 00 到 61 的两位秒，`zzz` 是时区缩写（可能反映夏令时；没有时区信息时为空字符串），`yyyy` 是四位年份。所有字段都按本地时区解释。

格式固定为英文缩写，不随默认 `Locale` 改变，但会随默认 `TimeZone` 改变。

## 返回值

返回此日期的字符串表示，类型为 `String`，从不返回 `null`。

## 示例

**格式与默认时区**

<!-- doctest java/util/Date/DateJob036Methods.java#toString-basic -->
```java
Date formatted = new Date(124, 2, 15, 13, 45, 30);
System.out.println("toString() -> " + formatted.toString());
// => toString() -> Fri Mar 15 13:45:30 UTC 2024
System.out.println("epoch -> " + new Date(0L).toString());
// => epoch -> Thu Jan 01 00:00:00 UTC 1970
Date fixed = new Date(1710510330000L);
System.out.println("同一时刻 UTC -> " + fixed.toString());
// => 同一时刻 UTC -> Fri Mar 15 13:45:30 UTC 2024
TimeZone.setDefault(TimeZone.getTimeZone("GMT+08:00"));
System.out.println("同一时刻 GMT+08 -> " + fixed.toString());
// => 同一时刻 GMT+08 -> Fri Mar 15 21:45:30 GMT+08:00 2024
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#toString}}

## 参见

- {{Jref java.util.Date#toGMTString}} —— GMT 格式
- {{Jref java.util.Date#toLocaleString}} —— 本地习惯格式
- {{Jref java.util.Date#parse}} —— 解析 `toString()` 形式的日期串
- [`Date`](../index.md) —— 这个类型的全部成员
