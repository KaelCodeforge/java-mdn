---
title: compareTo()
compat: java.util.Calendar#compareTo
generated: true
---

# compareTo()

`Calendar` 的 `compareTo` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int compareTo(java.util.Calendar anotherCalendar)
```

> 规范原文：Compares the time values (millisecond offsets from the &lt;a href="#Epoch"&gt;Epoch&lt;/a&gt;) represented by two Calendar objects

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>anotherCalendar</code></dt>
<dd>the Calendar to be compared</dd>
</dl>

## 返回值

the value 0 if the time represented by the argument is equal to the time represented by this Calendar; a value less than 0 if the time of this Calendar is before the time represented by the argument; and a value greater than 0 if the time of this Calendar is after the time represented by the argumen…

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#compareTo}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员