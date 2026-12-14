---
title: getTime()
compat: java.util.Calendar#getTime
generated: true
---

# getTime()

`Calendar` 的 `getTime` 是实例方法，不接收参数，返回 `Date`。

```java
public Date getTime()
```

> 规范原文：Converts the current millisecond time value #time to calendar field values in fields[]. This allows you to sync up the calendar field values with a new time that is set for the calendar. The time is not recomputed first; to recompute the time, then the fields, call the #complete() method

## 返回值

返回 `Date`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#getTime}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员