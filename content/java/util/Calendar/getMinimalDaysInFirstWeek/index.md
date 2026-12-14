---
title: getMinimalDaysInFirstWeek()
compat: java.util.Calendar#getMinimalDaysInFirstWeek
generated: true
---

# getMinimalDaysInFirstWeek()

`Calendar` 的 `getMinimalDaysInFirstWeek` 是实例方法，不接收参数，返回 `int`。

```java
public int getMinimalDaysInFirstWeek()
```

> 规范原文：Gets what the minimal days required in the first week of the year are; e.g., if the first week is defined as one that contains the first day of the first month of a year, this method returns 1. If the minimal days required must be a full week, this method returns 7

## 返回值

the minimal days required in the first week of the year

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#getMinimalDaysInFirstWeek}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员