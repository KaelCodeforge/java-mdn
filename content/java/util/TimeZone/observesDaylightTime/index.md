---
title: observesDaylightTime()
compat: java.util.TimeZone#observesDaylightTime
generated: true
---

# observesDaylightTime()

`TimeZone` 的 `observesDaylightTime` 是实例方法，不接收参数，返回 `boolean`。

```java
public boolean observesDaylightTime()
```

> 规范原文：Returns true if this TimeZone is currently in Daylight Saving Time, or if a transition from Standard Time to Daylight Saving Time occurs at any future time. The default implementation returns true if useDaylightTime() or inDaylightTime(new Date()) returns true

## 返回值

true if this TimeZone is currently in Daylight Saving Time, or if a transition from Standard Time to Daylight Saving Time occurs at any future time; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TimeZone#observesDaylightTime}}

## 参见

- {{Jref java.util.TimeZone#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TimeZone#getAvailableIDs}} —— 同类的方法，放在一起看更清楚
- [`TimeZone`](../index.md) —— 这个类型的全部成员