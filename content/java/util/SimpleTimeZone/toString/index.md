---
title: toString()
compat: java.util.SimpleTimeZone#toString
---

# toString()

```java
public String toString()
```

## 描述

`SimpleTimeZone` 的 **`toString`** 返回这个时区的字符串表示，包含类名、时区 ID、原始偏移以及夏令时规则的各项参数。

返回值的形如 `java.util.SimpleTimeZone[id=...,offset=...,dstSavings=...,useDaylight=...,startYear=...,startMode=...,startMonth=...,...]`，便于调试时一眼看到对象内部保存的全部规则字段；日志和界面展示请改用 `getID()` 等具体接口，不要解析这个字符串。

## 返回值

返回描述当前时区对象的 `String`，包含类名、ID、原始偏移和夏令时起止规则的完整字段值。

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#toString-format -->
```java
SimpleTimeZone stringZone = new SimpleTimeZone(-8 * HOUR, "Test/ToString",
    Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
System.out.println(stringZone.toString());
// => java.util.SimpleTimeZone[id=Test/ToString,offset=-28800000,dstSavings=3600000,useDaylight=true,startYear=0,startMode=3,startMonth=3,startDay=1,startDayOfWeek=1,startTime=7200000,startTimeMode=0,endMode=2,endMonth=9,endDay=-1,endDayOfWeek=1,endTime=7200000,endTimeMode=0]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#toString}}

## 参见

- {{Jref java.util.SimpleTimeZone#getRawOffset}} —— 读取原始偏移
- {{Jref java.util.SimpleTimeZone#hasSameRules}} —— 比较两个时区的规则
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
