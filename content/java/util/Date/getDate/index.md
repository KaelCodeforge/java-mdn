---
title: getDate()
compat: java.util.Date#getDate
---

# getDate()

```java
public int getDate()
```

## 描述

`Date` 的 **`getDate()`** 返回本 `Date` 对象所表示的月份中的第几天。返回值在 `1` 到 `31` 之间，表示包含该时刻（或以该时刻开始）的那一天，按**本地时区**解释。

同一个绝对时刻在不同时区可能落在不同的日期上，因此结果取决于当前默认时区。该方法已废弃，官方建议改用 `Calendar.get(Calendar.DAY_OF_MONTH)`。

## 返回值

返回 `int`，即本地时区下该日期在月份中的第几天，范围 `1` 到 `31`。它只读不修改日期，也不会抛异常。

## 示例

**读取日期并观察时区影响**

<!-- doctest java/util/Date/DateJob035.java#getDate-basic -->
```java
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
Date date = new Date(124, 2, 15, 13, 45, 30);
System.out.println("2024-03-15 13:45:30 UTC 的 getDate() -> " + date.getDate());
// => 2024-03-15 13:45:30 UTC 的 getDate() -> 15
Date nearMidnight = new Date(124, 2, 15, 20, 0, 0);
TimeZone.setDefault(TimeZone.getTimeZone("GMT+08:00"));
System.out.println("同一时刻在 GMT+08 下的 getDate() -> " + nearMidnight.getDate());
// => 同一时刻在 GMT+08 下的 getDate() -> 16
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#getDate}}

## 参见

- {{Jref java.util.Date#getMonth}}：月份（从 0 开始）
- {{Jref java.util.Date#getDay}}：星期几
- {{Jref java.util.Date#setDate}}：设置该月的第几天
- [`Date`](../index.md)：这个类型的全部成员
