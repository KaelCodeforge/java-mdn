---
title: setMinimalDaysInFirstWeek()
compat: java.util.Calendar#setMinimalDaysInFirstWeek
generated: true
---

# setMinimalDaysInFirstWeek()

`Calendar` 的 `setMinimalDaysInFirstWeek` 是实例方法，接收 1 个参数。

```java
public void setMinimalDaysInFirstWeek(int value)
```

> 规范原文：Sets what the minimal days required in the first week of the year are; For example, if the first week is defined as one that contains the first day of the first month of a year, call this method with value 1. If it must be a full week, use value 7

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the given minimal days required in the first week of the year</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#setMinimalDaysInFirstWeek}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员