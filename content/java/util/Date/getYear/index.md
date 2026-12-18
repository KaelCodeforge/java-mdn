---
title: getYear()
compat: java.util.Date#getYear
---

# getYear()

```java
public int getYear()
```

## 描述

`Date` 的 **`getYear()`** 返回年份减去 1900 之后的结果：先取包含该时刻（或以该时刻开始）的那一年，再按**本地时区**解释，最后减去 1900。

例如 2024 年得到 `124`，1970 年得到 `70`，1900 年得到 `0`。该方法已废弃，官方建议改用 `Calendar.get(Calendar.YEAR) - 1900`。

## 返回值

返回 `int`，即本地时区下的年份减 1900 的值；不抛异常。

## 示例

**年份与 1900 的偏移**

<!-- doctest java/util/Date/DateJob035.java#getYear-basic -->
```java
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
System.out.println("2024 年的 getYear() -> " + new Date(124, 2, 15, 13, 45, 30).getYear());
// => 2024 年的 getYear() -> 124
System.out.println("1970-01-01 的 getYear() -> " + new Date(0L).getYear());
// => 1970-01-01 的 getYear() -> 70
System.out.println("1900-01-01 的 getYear() -> " + new Date(0, 0, 1).getYear());
// => 1900-01-01 的 getYear() -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#getYear}}

## 参见

- {{Jref java.util.Date#getMonth}}：月份
- {{Jref java.util.Date#getDate}}：该月的第几天
- [`Date`](../index.md)：这个类型的全部成员
