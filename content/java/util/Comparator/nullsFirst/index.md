---
title: nullsFirst()
compat: java.util.Comparator#nullsFirst
generated: true
---

# nullsFirst()

把 null 排在前面，非 null 交给给定比较器

`Comparator` 的 `nullsFirst` 是静态方法，接收 1 个参数，返回 `Comparator<T>`。

```java
public static Comparator<T> nullsFirst(java.util.Comparator<? super T>)
```

> 规范原文：Returns a null-friendly comparator that considers null to be less than non-null. When both are null, they are considered equal. If both are non-null, the specified Comparator is used to determine the order. If the specified comparator is null, then the returned comparator considers all non-null values to be equal. The returned comparator is serializable if the specified comparator is serializable

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the type of the elements to be compared</dd>
<dt><code>comparator</code></dt>
<dd>a Comparator for comparing non-null values</dd>
</dl>

## 返回值

a comparator that considers null to be less than non-null, and compares non-null objects with the supplied Comparator

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Comparator#nullsFirst}}

## 参见

- {{Jref java.util.Comparator#compare}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Comparator#comparing-FunctionsuperT-extendsU}} —— 同类的方法，放在一起看更清楚
- [`Comparator`](../index.md) —— 这个类型的全部成员