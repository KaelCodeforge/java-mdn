---
title: getHours()
compat: java.util.Date#getHours
---

# getHours()

```java
public int getHours()
```

## 描述

`Date` 的 **`getHours()`** 返回本 `Date` 对象表示的小时。返回值是 `0` 到 `23` 的数字，表示包含该时刻（或以该时刻开始）的那一天中的小时，按**本地时区**解释。

它是 24 小时制：午夜到凌晨 1 点的小时是 `0`，正午到下午 1 点的小时是 `12`。结果取决于当前默认时区。该方法已废弃，官方建议改用 `Calendar.get(Calendar.HOUR_OF_DAY)`。

## 返回值

返回 `int`，即本地时区下的小时，范围 `0` 到 `23`，不抛异常。

## 示例

**读取小时并观察时区影响**

<!-- doctest java/util/Date/DateJob035.java#getHours-basic -->
```java
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
Date time = new Date(124, 2, 15, 13, 45, 30);
System.out.println("2024-03-15 13:45:30 UTC 的 getHours() -> " + time.getHours());
// => 2024-03-15 13:45:30 UTC 的 getHours() -> 13
Date lateEvening = new Date(124, 2, 15, 23, 30, 0);
TimeZone.setDefault(TimeZone.getTimeZone("GMT+08:00"));
System.out.println("23:30 UTC 在 GMT+08 下的 getHours() -> " + lateEvening.getHours());
// => 23:30 UTC 在 GMT+08 下的 getHours() -> 7
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#getHours}}

## 参见

- {{Jref java.util.Date#getMinutes}}：分钟
- {{Jref java.util.Date#getSeconds}}：秒
- {{Jref java.util.Date#setHours}}：设置小时
- [`Date`](../index.md)：这个类型的全部成员
