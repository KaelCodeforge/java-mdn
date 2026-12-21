---
title: DST_OFFSET
compat: java.util.Calendar#DST_OFFSET
---

# DST_OFFSET

```java
public static final int DST_OFFSET
```

## 描述

用于 `get` 和 `set` 的字段编号，表示夏令时偏移量，单位为毫秒。如果日历所用的 `TimeZone` 实现支持历史夏令时规则变更，这个字段会反映对应时刻正确的夏令时偏移。

## 字段值

类型 `int`，`final` 常量，值 `16`，是传给 `get` / `set` 的字段编号。字段值是毫秒数：处于夏令时期间为正的偏移量（如纽约夏季是 `3600000`，即 1 小时），不处于夏令时期间为 `0`。

它和 `ZONE_OFFSET`（相对 GMT 的标准偏移）是两个字段：某一时刻与 UTC 的总偏移等于 `ZONE_OFFSET + DST_OFFSET`。设置日历字段后计算时间时，`TimeZone` 会根据时区规则给出这两个偏移；也可以显式设置它们来覆盖时区信息。

## 示例

<!-- doctest java/util/Calendar/CalendarJob005Fields.java#dst_offset-basic -->
```java
Calendar calDst = new GregorianCalendar(TimeZone.getTimeZone("America/New_York"), Locale.US);
calDst.clear();
calDst.set(2024, Calendar.JULY, 15, 12, 0, 0);
System.out.println("DST_OFFSET = " + Calendar.DST_OFFSET);
// => DST_OFFSET = 16
System.out.println("纽约 2024-07-15 的 DST_OFFSET = " + calDst.get(Calendar.DST_OFFSET) + " 毫秒");
// => 纽约 2024-07-15 的 DST_OFFSET = 3600000 毫秒
System.out.println("同一时刻的 ZONE_OFFSET = " + calDst.get(Calendar.ZONE_OFFSET) + " 毫秒");
// => 同一时刻的 ZONE_OFFSET = -18000000 毫秒
calDst.set(2024, Calendar.JANUARY, 15, 12, 0, 0);
System.out.println("纽约 2024-01-15 的 DST_OFFSET = " + calDst.get(Calendar.DST_OFFSET) + " 毫秒");
// => 纽约 2024-01-15 的 DST_OFFSET = 0 毫秒
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#DST_OFFSET}}

## 参见

- {{Jref java.util.Calendar#ZONE_OFFSET}}：相对 GMT 的标准偏移
- {{Jref java.util.Calendar#getTimeZone}}：当前日历使用的时区
- {{Jref java.util.Calendar#setTimeZone}}：设置时区
- {{Jref java.util.Calendar#get}}：读取 `DST_OFFSET` 字段
- {{Jref java.util.Calendar#set}}：设置 `DST_OFFSET` 字段
- [`Calendar`](../index.md)：这个类型的全部成员
