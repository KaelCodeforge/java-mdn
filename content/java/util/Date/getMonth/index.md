---
title: getMonth()
compat: java.util.Date#getMonth
---

# getMonth()

```java
public int getMonth()
```

## 描述

`Date` 的 **`getMonth()`** 返回表示月份的整数，对应包含该时刻（或以该时刻开始）的那一天，按**本地时区**解释。返回值在 `0` 到 `11` 之间，其中 `0` 表示一月。

注意月份从 `0` 开始（`0` = 一月、`11` = 十二月），和 `Calendar.MONTH` 的约定相同，而日常表述通常从 1 开始，展示时通常要加 1。该方法已废弃，官方建议改用 `Calendar.get(Calendar.MONTH)`。

## 返回值

返回 `int`，即本地时区下的月份编号，范围 `0` 到 `11`（`0` 为一月），不抛异常。

## 示例

**0 到 11 的月份编号**

<!-- doctest java/util/Date/DateJob035.java#getMonth-basic -->
```java
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
Date march = new Date(124, 2, 15, 13, 45, 30);
System.out.println("2024 年 3 月的 getMonth() -> " + march.getMonth());
// => 2024 年 3 月的 getMonth() -> 2
System.out.println("2024 年 1 月的 getMonth() -> " + new Date(124, 0, 15).getMonth());
// => 2024 年 1 月的 getMonth() -> 0
System.out.println("2024 年 12 月的 getMonth() -> " + new Date(124, 11, 15).getMonth());
// => 2024 年 12 月的 getMonth() -> 11
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#getMonth}}

## 参见

- {{Jref java.util.Date#getDate}}：该月的第几天
- {{Jref java.util.Date#getYear}}：年份
- {{Jref java.util.Date#getDay}}：星期几
- [`Date`](../index.md)：这个类型的全部成员
