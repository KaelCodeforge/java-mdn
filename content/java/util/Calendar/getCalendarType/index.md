---
title: getCalendarType()
compat: java.util.Calendar#getCalendarType
generated: true
---

# getCalendarType()

`Calendar` 的 `getCalendarType` 是实例方法，不接收参数，返回 `String`。

```java
public String getCalendarType()
```

> 规范原文：Returns the calendar type of this Calendar. Calendar types are defined by the Unicode Locale Data Markup Language (LDML) specification. The default implementation of this method returns the class name of this Calendar instance. Any subclasses that implement LDML-defined calendar systems should override this method to return appropriate calendar types

## 返回值

the LDML-defined calendar type or the class name of this Calendar instance

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#getCalendarType}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员