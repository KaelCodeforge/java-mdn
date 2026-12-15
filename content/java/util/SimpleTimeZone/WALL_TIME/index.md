---
title: WALL_TIME
compat: java.util.SimpleTimeZone#WALL_TIME
generated: true
---

# WALL_TIME

`SimpleTimeZone` 的 `WALL_TIME` 字段，类型 `int`，不可变，属于类本身。

```java
public static final int WALL_TIME
```

> 规范原文：Sets the daylight saving time start rule. For example, if daylight saving time starts on the first Sunday in April at 2 am in local wall clock time, you can set the start rule by calling: &lt;pre&gt;setStartRule(Calendar.APRIL, 1, Calendar.SUNDAY, 2*60*60*1000);&lt;/pre&gt;

## 字段值

类型 `int`。标记为 `final`，赋值后不再改变。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SimpleTimeZone#WALL_TIME}}

## 参见

- {{Jref java.util.SimpleTimeZone#STANDARD_TIME}} —— 同类的字段，放在一起看更清楚
- {{Jref java.util.SimpleTimeZone#UTC_TIME}} —— 同类的字段，放在一起看更清楚
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员