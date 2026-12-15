---
title: getActualMinimum()
compat: java.util.Calendar#getActualMinimum
generated: true
---

# getActualMinimum()

`Calendar` 的 `getActualMinimum` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int getActualMinimum(int field)
```

> 规范原文：Returns the minimum value that the specified calendar field could have, given the time value of this Calendar. The default implementation of this method uses an iterative algorithm to determine the actual minimum value for the calendar field. Subclasses should, if possible, override this with a more efficient implementation - in many cases, they can simply return getMinimum()

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>field</code></dt>
<dd>the calendar field</dd>
</dl>

## 返回值

the minimum of the given calendar field for the time value of this Calendar

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#getActualMinimum}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员