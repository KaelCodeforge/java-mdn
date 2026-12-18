---
title: getSeconds()
compat: java.util.Date#getSeconds
---

# getSeconds()

```java
public int getSeconds()
```

## 描述

`Date` 的 **`getSeconds()`** 返回本日期在分钟内的秒数。返回值在 `0` 到 `61` 之间；数值 `60` 和 `61` 只会在把闰秒考虑在内的那些虚拟机上出现。

该方法已废弃，官方建议改用 `Calendar.get(Calendar.SECOND)`。

## 返回值

返回 `int`，即本地时区下该时刻秒字段的值，通常为 `0` 到 `59`；闰秒时可能出现 `60` 或 `61`。不抛异常。

## 示例

**读取秒字段**

<!-- doctest java/util/Date/DateJob035.java#getSeconds-basic -->
```java
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
System.out.println("13:45:30 的 getSeconds() -> " + new Date(124, 2, 15, 13, 45, 30).getSeconds());
// => 13:45:30 的 getSeconds() -> 30
System.out.println("13:45:59 的 getSeconds() -> " + new Date(124, 2, 15, 13, 45, 59).getSeconds());
// => 13:45:59 的 getSeconds() -> 59
System.out.println("13:45:00 的 getSeconds() -> " + new Date(124, 2, 15, 13, 45, 0).getSeconds());
// => 13:45:00 的 getSeconds() -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#getSeconds}}

## 参见

- {{Jref java.util.Date#getMinutes}}：分钟
- {{Jref java.util.Date#getHours}}：小时
- [`Date`](../index.md)：这个类型的全部成员
