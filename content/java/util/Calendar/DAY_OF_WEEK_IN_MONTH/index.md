---
title: DAY_OF_WEEK_IN_MONTH
compat: java.util.Calendar#DAY_OF_WEEK_IN_MONTH
generated: true
---

# DAY_OF_WEEK_IN_MONTH

`Calendar` 的 `DAY_OF_WEEK_IN_MONTH` 字段，类型 `int`，不可变，属于类本身。

```java
public static final int DAY_OF_WEEK_IN_MONTH
```

> 规范原文：Field number for get and set indicating the ordinal number of the day of the week within the current month. Together with the DAY_OF_WEEK field, this uniquely specifies a day within a month. Unlike WEEK_OF_MONTH and WEEK_OF_YEAR, this field's value does not depend on getFirstDayOfWeek() or getMinimalDaysInFirstWeek(). DAY_OF_MONTH 1 through 7 always correspond to DAY_OF_WEEK_IN_MONTH 1; 8 through…

## 字段值

类型 `int`。标记为 `final`，赋值后不再改变。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#DAY_OF_WEEK_IN_MONTH}}

## 参见

- {{Jref java.util.Calendar#ALL_STYLES}} —— 同类的字段，放在一起看更清楚
- {{Jref java.util.Calendar#AM}} —— 同类的字段，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员