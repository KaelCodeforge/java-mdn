---
title: getMinutes()
compat: java.util.Date#getMinutes
---

# getMinutes()

```java
public int getMinutes()
```

## 描述

`Date` 的 **`getMinutes()`** 返回本日期在小时内的分钟数，按**本地时区**解释。返回值在 `0` 到 `59` 之间。

该方法已废弃，官方建议改用 `Calendar.get(Calendar.MINUTE)`。

## 返回值

返回 `int`，即本地时区下该时刻分钟字段的值，范围 `0` 到 `59`，不抛异常。

## 示例

**读取分钟字段**

<!-- doctest java/util/Date/DateJob035.java#getMinutes-basic -->
```java
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
System.out.println("13:45:30 的 getMinutes() -> " + new Date(124, 2, 15, 13, 45, 30).getMinutes());
// => 13:45:30 的 getMinutes() -> 45
System.out.println("整点的 getMinutes() -> " + new Date(124, 2, 15, 13, 0, 30).getMinutes());
// => 整点的 getMinutes() -> 0
System.out.println("59 分的 getMinutes() -> " + new Date(124, 2, 15, 13, 59, 30).getMinutes());
// => 59 分的 getMinutes() -> 59
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#getMinutes}}

## 参见

- {{Jref java.util.Date#getHours}}：小时
- {{Jref java.util.Date#getSeconds}}：秒
- {{Jref java.util.Date#setMinutes}}：设置分钟
- [`Date`](../index.md)：这个类型的全部成员
