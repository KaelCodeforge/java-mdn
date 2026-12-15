---
title: getAvailableIDs()
compat: java.util.TimeZone#getAvailableIDs
generated: true
---

# getAvailableIDs()

`TimeZone` 的 `getAvailableIDs` 是静态方法，不接收参数，返回 `String[]`，共 2 个重载。

```java
public static String[] getAvailableIDs()
public static String[] getAvailableIDs(int rawOffset)
```

> 规范原文：Gets all the available IDs supported

> 其余重载：Gets the available IDs according to the given time zone offset in milliseconds

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>rawOffset</code></dt>
<dd>the given time zone GMT offset in milliseconds</dd>
</dl>

## 返回值

- an array of IDs
- an array of IDs, where the time zone for that ID has the specified GMT offset. For example, "America/Phoenix" and "America/Denver" both have GMT-07:00, but differ in daylight saving behavior

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TimeZone#getAvailableIDs, java.util.TimeZone#getAvailableIDs-int}}

## 参见

- {{Jref java.util.TimeZone#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TimeZone#getDSTSavings}} —— 同类的方法，放在一起看更清楚
- [`TimeZone`](../index.md) —— 这个类型的全部成员