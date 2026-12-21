---
title: toInstant()
compat: java.util.Date#toInstant
---

# toInstant()

```java
public Instant toInstant()
```

## 描述

`Date` 的 **`toInstant()`** 方法把此 `Date` 对象转换为 `Instant`，得到的 `Instant` 与原对象在时间线上表示同一时刻。

转换以毫秒为单位，因此结果的小数部分只能是毫秒精度；`getTime()` 返回的值就是 `Instant.toEpochMilli()` 的值。

## 返回值

返回与此 `Date` 对象在时间线上表示同一时刻的 `Instant`，从不返回 `null`。

## 示例

**转成 Instant 并往返验证**

<!-- doctest java/util/Date/DateJob036Methods.java#toInstant-basic -->
```java
Date d = new Date(1234567890123L);
Instant instant = d.toInstant();
System.out.println("new Date(1234567890123L).toInstant() -> " + instant);
// => new Date(1234567890123L).toInstant() -> 2009-02-13T23:31:30.123Z
System.out.println("同一时刻 -> " + (instant.toEpochMilli() == d.getTime()));
// => 同一时刻 -> true
System.out.println("new Date(0L).toInstant() -> " + new Date(0L).toInstant());
// => new Date(0L).toInstant() -> 1970-01-01T00:00:00Z
System.out.println("new Date(-1L).toInstant() -> " + new Date(-1L).toInstant());
// => new Date(-1L).toInstant() -> 1969-12-31T23:59:59.999Z
Date roundTrip = Date.from(instant);
System.out.println("再经 Date.from 往返相等 -> " + roundTrip.equals(d));
// => 再经 Date.from 往返相等 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#toInstant}}

## 参见

- {{Jref java.util.Date#getTime}} —— 读取毫秒时间戳
- {{Jref java.util.Date#from}} —— 从 `Instant` 构造 `Date`
- [`Date`](../index.md) —— 这个类型的全部成员
