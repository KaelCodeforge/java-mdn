---
title: equals()
compat: java.util.Calendar#equals
generated: true
---

# equals()

`Calendar` 的 `equals` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean equals(Object object)
```

> 规范原文：Compares this Calendar to the specified Object. The result is true if and only if the argument is a Calendar object of the same calendar system that represents the same time value (millisecond offset from the &lt;a href="#Epoch"&gt;Epoch&lt;/a&gt;) under the same Calendar parameters as this object. The Calendar parameters are the values represented by the isLenient, getFirstDayOfWeek, getMinimalDa…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>the object to compare with</dd>
</dl>

## 返回值

true if this object is equal to obj; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#equals}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员