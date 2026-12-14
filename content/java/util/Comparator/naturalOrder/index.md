---
title: naturalOrder()
compat: java.util.Comparator#naturalOrder
generated: true
---

# naturalOrder()

按元素自己实现的 Comparable 顺序排

`Comparator` 的 `naturalOrder` 是静态方法，不接收参数，返回 `Comparator<T>`。

```java
public static Comparator<T> naturalOrder()
```

> 规范原文：Returns a comparator that compares Comparable objects in natural order. The returned comparator is serializable and throws NullPointerException when comparing null

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the Comparable type of element to be compared</dd>
</dl>

## 返回值

a comparator that imposes the natural ordering on Comparable objects

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Comparator#naturalOrder}}

## 参见

- {{Jref java.util.Comparator#compare}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Comparator#comparing-FunctionsuperT-extendsU}} —— 同类的方法，放在一起看更清楚
- [`Comparator`](../index.md) —— 这个类型的全部成员