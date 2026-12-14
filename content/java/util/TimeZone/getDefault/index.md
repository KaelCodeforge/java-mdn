---
title: getDefault()
compat: java.util.TimeZone#getDefault
generated: true
---

# getDefault()

`TimeZone` 的 `getDefault` 是静态方法，不接收参数，返回 `TimeZone`。

```java
public static TimeZone getDefault()
```

> 规范原文：Gets the default TimeZone of the Java virtual machine. If the cached default TimeZone is available, its clone is returned. Otherwise, the method takes the following steps to determine the default time zone. &lt;ul&gt; &lt;li&gt;Use the user.timezone property value as the default time zone ID if it's available.&lt;/li&gt; &lt;li&gt;Detect the platform time zone ID. The source of the platform time z…

## 返回值

the default TimeZone

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TimeZone#getDefault}}

## 参见

- {{Jref java.util.TimeZone#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TimeZone#getAvailableIDs}} —— 同类的方法，放在一起看更清楚
- [`TimeZone`](../index.md) —— 这个类型的全部成员