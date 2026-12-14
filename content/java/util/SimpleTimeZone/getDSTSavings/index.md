---
title: getDSTSavings()
compat: java.util.SimpleTimeZone#getDSTSavings
generated: true
---

# getDSTSavings()

`SimpleTimeZone` 的 `getDSTSavings` 是实例方法，不接收参数，返回 `int`。

```java
public int getDSTSavings()
```

> 规范原文：Returns the amount of time in milliseconds that the clock is advanced during daylight saving time

## 返回值

the number of milliseconds the time is advanced with respect to standard time when the daylight saving rules are in effect, or 0 (zero) if this time zone doesn't observe daylight saving time

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SimpleTimeZone#getDSTSavings}}

## 参见

- {{Jref java.util.SimpleTimeZone#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SimpleTimeZone#equals}} —— 同类的方法，放在一起看更清楚
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员