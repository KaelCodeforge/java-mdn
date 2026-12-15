---
title: setSeconds()
compat: java.util.Date#setSeconds
generated: true
---

# setSeconds()

`Date` 的 `setSeconds` 是实例方法，接收 1 个参数。

```java
public void setSeconds(int seconds)
```

> 规范原文：Sets the seconds of this Date to the specified value. This Date object is modified so that it represents a point in time within the specified second of the minute, with the year, month, date, hour, and minute the same as before, as interpreted in the local time zone

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>seconds</code></dt>
<dd>the seconds value</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Date#setSeconds}}

## 参见

- {{Jref java.util.Date#UTC}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Date#after}} —— 同类的方法，放在一起看更清楚
- [`Date`](../index.md) —— 这个类型的全部成员