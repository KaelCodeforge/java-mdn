---
title: getDSTSavings()
compat: java.util.TimeZone#getDSTSavings
generated: true
---

# getDSTSavings()

`TimeZone` 的 `getDSTSavings` 是实例方法，不接收参数，返回 `int`。

```java
public int getDSTSavings()
```

> 规范原文：Returns the amount of time to be added to local standard time to get local wall clock time. The default implementation returns 3600000 milliseconds (i.e., one hour) if a call to #useDaylightTime() returns true. Otherwise, 0 (zero) is returned. If an underlying TimeZone implementation subclass supports historical and future Daylight Saving Time schedule changes, this method returns the amount of sa…

## 返回值

the amount of saving time in milliseconds

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TimeZone#getDSTSavings}}

## 参见

- {{Jref java.util.TimeZone#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TimeZone#getAvailableIDs}} —— 同类的方法，放在一起看更清楚
- [`TimeZone`](../index.md) —— 这个类型的全部成员