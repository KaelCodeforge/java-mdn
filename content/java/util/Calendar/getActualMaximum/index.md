---
title: getActualMaximum()
compat: java.util.Calendar#getActualMaximum
generated: true
---

# getActualMaximum()

`Calendar` 的 `getActualMaximum` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int getActualMaximum(int field)
```

> 规范原文：Returns the maximum value that the specified calendar field could have, given the time value of this Calendar. For example, the actual maximum value of the MONTH field is 12 in some years, and 13 in other years in the Hebrew calendar system. The default implementation of this method uses an iterative algorithm to determine the actual maximum value for the calendar field. Subclasses should, if poss…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>field</code></dt>
<dd>the calendar field</dd>
</dl>

## 返回值

the maximum of the given calendar field for the time value of this Calendar

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#getActualMaximum}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员