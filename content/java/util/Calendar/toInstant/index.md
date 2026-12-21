---
title: toInstant()
compat: java.util.Calendar#toInstant
---

# toInstant()

```java
public final Instant toInstant()
```

## 描述

`Calendar` 的 **`toInstant()`** 方法把当前日历转换为 `java.time.Instant`。转换得到的 `Instant` 与当前 `Calendar` 在时间线上表示同一时刻。

## 返回值

返回 `java.time.Instant`，表示与该 `Calendar` 相同的时刻。实现上等价于 `Instant.ofEpochMilli(getTimeInMillis())`，调用它不会修改当前 `Calendar` 的状态。

## 示例

<!-- doctest java/util/Calendar/CalendarJob009Queries.java#toInstant-basic -->
```java
Calendar instCal = utc();
instCal.setTimeInMillis(0L);
Instant epoch = instCal.toInstant();
System.out.println("setTimeInMillis(0) 的 toInstant() -> " + epoch);
// => setTimeInMillis(0) 的 toInstant() -> 1970-01-01T00:00:00Z
instCal.set(2024, Calendar.MARCH, 15, 1, 2, 3);
Instant later = instCal.toInstant();
System.out.println("2024-03-15 01:02:03 UTC -> " + later);
// => 2024-03-15 01:02:03 UTC -> 2024-03-15T01:02:03Z
System.out.println("与 getTimeInMillis() 表示同一时刻 -> "
        + (later.toEpochMilli() == instCal.getTimeInMillis()));
// => 与 getTimeInMillis() 表示同一时刻 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#toInstant}}

## 参见

- {{Jref java.util.Calendar#getTimeInMillis}} —— 获取同一时刻的毫秒表示
- {{Jref java.util.Calendar#getTime}} —— 获取同一时刻的 `Date` 表示
- {{Jref java.util.Calendar#setTimeInMillis}} —— 从毫秒值设置时间
- [`Calendar`](../index.md) —— 这个类型的全部成员
