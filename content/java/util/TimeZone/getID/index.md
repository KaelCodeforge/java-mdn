---
title: getID()
compat: java.util.TimeZone#getID
generated: true
---

# getID()

`TimeZone` 的 `getID` 是实例方法，不接收参数，返回 `String`。

```java
public String getID()
```

> 规范原文：Returns the amount of time in milliseconds to add to UTC to get standard time in this time zone. Because this value is not affected by daylight saving time, it is called &lt;I&gt;raw offset&lt;/I&gt;. If an underlying TimeZone implementation subclass supports historical GMT offset changes, the method returns the raw offset value of the current date. In Honolulu, for example, its raw offset changed…

## 返回值

the amount of raw offset time in milliseconds to add to UTC

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TimeZone#getID}}

## 参见

- {{Jref java.util.TimeZone#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TimeZone#getAvailableIDs}} —— 同类的方法，放在一起看更清楚
- [`TimeZone`](../index.md) —— 这个类型的全部成员