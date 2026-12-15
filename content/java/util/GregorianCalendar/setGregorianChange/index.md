---
title: setGregorianChange()
compat: java.util.GregorianCalendar#setGregorianChange
generated: true
---

# setGregorianChange()

`GregorianCalendar` 的 `setGregorianChange` 是实例方法，接收 1 个参数。

```java
public void setGregorianChange(java.util.Date date)
```

> 规范原文：Sets the GregorianCalendar change date. This is the point when the switch from Julian dates to Gregorian dates occurred. Default is October 15, 1582 (Gregorian). Previous to this, dates will be in the Julian calendar. To obtain a pure Julian calendar, set the change date to Date(Long.MAX_VALUE). To obtain a pure Gregorian calendar, set the change date to Date(Long.MIN_VALUE)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>date</code></dt>
<dd>the given Gregorian cutover date</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.GregorianCalendar#setGregorianChange}}

## 参见

- {{Jref java.util.GregorianCalendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.GregorianCalendar#clone}} —— 同类的方法，放在一起看更清楚
- [`GregorianCalendar`](../index.md) —— 这个类型的全部成员