---
title: compareTo()
compat: java.util.Date#compareTo
generated: true
---

# compareTo()

`Date` 的 `compareTo` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int compareTo(java.util.Date anotherDate)
```

> 规范原文：Compares two Dates for ordering

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>anotherDate</code></dt>
<dd>the Date to be compared</dd>
</dl>

## 返回值

the value 0 if the argument Date is equal to this Date; a value less than 0 if this Date is before the Date argument; and a value greater than 0 if this Date is after the Date argument

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Date#compareTo}}

## 参见

- {{Jref java.util.Date#UTC}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Date#after}} —— 同类的方法，放在一起看更清楚
- [`Date`](../index.md) —— 这个类型的全部成员