---
title: getTimezoneOffset()
compat: java.util.Date#getTimezoneOffset
---

# getTimezoneOffset()

```java
public int getTimezoneOffset()
```

## 描述

`Date` 的 **`getTimezoneOffset()`** 返回本地时区相对于 UTC 的偏移，单位是分钟，取的是与当前 `Date` 对象所表示时刻相适应的偏移（也就是说会考虑该时刻是否处于夏令时）。

以格林尼治以西五个时区的马萨诸塞州为例：`new Date(96, 1, 14).getTimezoneOffset()` 返回 `300`，因为 1996 年 2 月 14 日使用的是标准时间（东部标准时间），比 UTC 晚五小时；而 `new Date(96, 5, 1).getTimezoneOffset()` 返回 `240`，因为 1996 年 6 月 1 日使用夏令时（东部夏令时间），只比 UTC 晚四小时。

本方法的结果等价于下面这个计算：

```java
(this.getTime() - UTC(this.getYear(),
                      this.getMonth(),
                      this.getDate(),
                      this.getHours(),
                      this.getMinutes(),
                      this.getSeconds())) / (60 * 1000)
```

符号的约定是"本地时间比 UTC 晚多少分钟"：UTC 以西的时区返回正数，UTC 以东返回负数，UTC 本身返回 `0`。结果取决于当前默认时区。该方法已废弃，官方建议改用 `-(Calendar.get(Calendar.ZONE_OFFSET) + Calendar.get(Calendar.DST_OFFSET)) / (60 * 1000)`。

## 返回值

返回 `int`，即当前时区在该时刻相对 UTC 的偏移分钟数：UTC 以西为正，以东为负，UTC 为 `0`。不抛异常。

## 示例

**不同时区的偏移值**

<!-- doctest java/util/Date/DateJob035.java#getTimezoneOffset-basic -->
```java
TimeZone.setDefault(new SimpleTimeZone(8 * 60 * 60 * 1000, "GMT+08"));
System.out.println("东八区 getTimezoneOffset() -> " + new Date(124, 2, 15, 13, 45, 30).getTimezoneOffset());
// => 东八区 getTimezoneOffset() -> -480
TimeZone.setDefault(new SimpleTimeZone(-5 * 60 * 60 * 1000, "GMT-05"));
System.out.println("西五区 getTimezoneOffset() -> " + new Date(0L).getTimezoneOffset());
// => 西五区 getTimezoneOffset() -> 300
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
System.out.println("UTC getTimezoneOffset() -> " + new Date(0L).getTimezoneOffset());
// => UTC getTimezoneOffset() -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#getTimezoneOffset}}

## 参见

- {{Jref java.util.Date#UTC}}：计算表达式里用到的 UTC 换算
- {{Jref java.util.Date#getTime}}：被比较的时间值
- {{Jref java.util.TimeZone#getDefault}}：当前默认时区
- [`Date`](../index.md)：这个类型的全部成员
