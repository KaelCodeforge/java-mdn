---
title: maxBy()
compat: java.util.function.BinaryOperator#maxBy
generated: true
---

# maxBy()

按给定比较器造一个取较大值的二元运算

`BinaryOperator` 的 `maxBy` 是静态方法，接收 1 个参数，返回 `BinaryOperator<T>`。

```java
public static BinaryOperator<T> maxBy(java.util.Comparator<? super T>)
```

> 规范原文：Returns a BinaryOperator which returns the greater of two elements according to the specified Comparator

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the type of the input arguments of the comparator</dd>
<dt><code>comparator</code></dt>
<dd>a Comparator for comparing the two values</dd>
</dl>

## 返回值

a BinaryOperator which returns the greater of its operands, according to the supplied Comparator

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the argument is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.BinaryOperator#maxBy}}

## 参见

- {{Jref java.util.function.BinaryOperator#minBy}} —— 同类的方法，放在一起看更清楚
- [`BinaryOperator`](../index.md) —— 这个类型的全部成员