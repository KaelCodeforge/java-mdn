---
title: setMonth()
compat: java.util.Date#setMonth
generated: true
---

# setMonth()

`Date` 的 `setMonth` 是实例方法，接收 1 个参数。

```java
public void setMonth(int month)
```

> 规范原文：Sets the month of this date to the specified value. This Date object is modified so that it represents a point in time within the specified month, with the year, date, hour, minute, and second the same as before, as interpreted in the local time zone. If the date was October 31, for example, and the month is set to June, then the new date will be treated as if it were on July 1, because June has o…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>month</code></dt>
<dd>the month value between 0-11</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Date#setMonth}}

## 参见

- {{Jref java.util.Date#UTC}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Date#after}} —— 同类的方法，放在一起看更清楚
- [`Date`](../index.md) —— 这个类型的全部成员