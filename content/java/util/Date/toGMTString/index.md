---
title: toGMTString()
compat: java.util.Date#toGMTString
---

# toGMTString()

```java
public String toGMTString()
```

## 描述

`Date` 的 **`toGMTString()`** 方法生成此 `Date` 对象的 GMT 字符串表示，格式为 `d mon yyyy hh:mm:ss GMT`，其中 `d` 是 1 到 31（一位或两位数字），`mon` 是 `Jan` 到 `Dec` 的三字母缩写，`yyyy` 是四位年份，`hh:mm:ss` 是 00 到 23 时、00 到 59 分、00 到 61 秒，结尾固定是 `GMT`。

结果不依赖本地时区。此方法已废弃，新代码应使用 `DateFormat` 并把时区设为 GMT 来格式化。

## 返回值

返回表示此日期的 GMT 格式字符串，类型为 `String`，从不返回 `null`。

## 示例

**GMT 格式与本地时区无关**

<!-- doctest java/util/Date/DateJob036Methods.java#toGMTString-basic -->
```java
Date gmt = new Date(124, 2, 15, 13, 45, 30);
System.out.println("toGMTString() -> " + gmt.toGMTString());
// => toGMTString() -> 15 Mar 2024 13:45:30 GMT
System.out.println("Early epoch -> " + new Date(0L).toGMTString());
// => Early epoch -> 1 Jan 1970 00:00:00 GMT
Date singleDigitDay = new Date(124, 2, 5, 1, 2, 3);
System.out.println("个位数日期 -> " + singleDigitDay.toGMTString());
// => 个位数日期 -> 5 Mar 2024 01:02:03 GMT
TimeZone.setDefault(TimeZone.getTimeZone("GMT+08:00"));
System.out.println("换默认时区后结果不变 -> " + new Date(124, 2, 15, 21, 45, 30).toGMTString());
// => 换默认时区后结果不变 -> 15 Mar 2024 13:45:30 GMT
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#toGMTString}}

## 参见

- {{Jref java.util.Date#toString}} —— 使用本地时区的字符串表示
- {{Jref java.util.Date#toLocaleString}} —— 使用本地习惯的字符串表示
- [`Date`](../index.md) —— 这个类型的全部成员
