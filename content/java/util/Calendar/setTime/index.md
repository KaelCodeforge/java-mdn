---
title: setTime()
compat: java.util.Calendar#setTime
generated: true
---

# setTime()

`Calendar` 的 `setTime` 是实例方法，接收 1 个参数。

```java
public void setTime(java.util.Date date)
```

> 规范原文：Sets this Calendar's time with the given Date. Note: Calling setTime() with Date(Long.MAX_VALUE) or Date(Long.MIN_VALUE) may yield incorrect field values from get()

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>date</code></dt>
<dd>the given Date</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#setTime}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员