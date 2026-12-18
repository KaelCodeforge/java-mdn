---
title: getDay()
compat: java.util.Date#getDay
---

# getDay()

```java
public int getDay()
```

## 描述

`Date` 的 **`getDay()`** 返回本日期是星期几。返回值 `0` 表示星期日、`1` 表示星期一、`2` 表示星期二、`3` 表示星期三、`4` 表示星期四、`5` 表示星期五、`6` 表示星期六，表示包含该时刻（或以该时刻开始）的那一天，按**本地时区**解释。

注意它的基准是 0 = 星期日；其他新旧 API（例如 `Calendar.DAY_OF_WEEK`）往往以 1 为星期日，换算时要小心。该方法已废弃，官方建议改用 `Calendar.get(Calendar.DAY_OF_WEEK)`。

## 返回值

返回 `int`，范围 `0` 到 `6`，分别对应星期日到星期六（本地时区）。方法与当前默认时区有关，不抛异常。

## 示例

**不同日期的星期编号**

<!-- doctest java/util/Date/DateJob035.java#getDay-basic -->
```java
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
System.out.println("2024-03-15（周五） -> " + new Date(124, 2, 15, 13, 45, 30).getDay());
// => 2024-03-15（周五） -> 5
System.out.println("2024-03-17（周日） -> " + new Date(124, 2, 17, 0, 0, 0).getDay());
// => 2024-03-17（周日） -> 0
System.out.println("1970-01-01（周四） -> " + new Date(0L).getDay());
// => 1970-01-01（周四） -> 4
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#getDay}}

## 参见

- {{Jref java.util.Date#getDate}}：月份中的第几天
- {{Jref java.util.Date#getMonth}}：月份
- [`Date`](../index.md)：这个类型的全部成员
