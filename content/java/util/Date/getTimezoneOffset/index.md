---
title: getTimezoneOffset()
compat: java.util.Date#getTimezoneOffset
generated: true
---

# getTimezoneOffset()

`Date` 的 `getTimezoneOffset` 是实例方法，不接收参数，返回 `int`。

```java
public int getTimezoneOffset()
```

> 规范原文：Returns the offset, measured in minutes, for the local time zone relative to UTC that is appropriate for the time represented by this Date object. For example, in Massachusetts, five time zones west of Greenwich: &lt;blockquote&gt;&lt;pre&gt; new Date(96, 1, 14).getTimezoneOffset() returns 300&lt;/pre&gt;&lt;/blockquote&gt; because on February 14, 1996, standard time (Eastern Standard Time) is in…

## 返回值

the time-zone offset, in minutes, for the current time zone

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Date#getTimezoneOffset}}

## 参见

- {{Jref java.util.Date#UTC}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Date#after}} —— 同类的方法，放在一起看更清楚
- [`Date`](../index.md) —— 这个类型的全部成员