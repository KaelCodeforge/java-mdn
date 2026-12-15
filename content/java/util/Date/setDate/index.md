---
title: setDate()
compat: java.util.Date#setDate
generated: true
---

# setDate()

`Date` 的 `setDate` 是实例方法，接收 1 个参数。

```java
public void setDate(int date)
```

> 规范原文：Sets the day of the month of this Date object to the specified value. This Date object is modified so that it represents a point in time within the specified day of the month, with the year, month, hour, minute, and second the same as before, as interpreted in the local time zone. If the date was April 30, for example, and the date is set to 31, then it will be treated as if it were on May 1, beca…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>date</code></dt>
<dd>the day of the month value between 1-31</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Date#setDate}}

## 参见

- {{Jref java.util.Date#UTC}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Date#after}} —— 同类的方法，放在一起看更清楚
- [`Date`](../index.md) —— 这个类型的全部成员