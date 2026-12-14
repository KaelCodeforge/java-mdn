---
title: minBy()
compat: java.util.function.BinaryOperator#minBy
generated: true
---

# minBy()

按给定比较器造一个取较小值的二元运算

`BinaryOperator` 的 `minBy` 是静态方法，接收 1 个参数，返回 `BinaryOperator<T>`。

```java
public static BinaryOperator<T> minBy(java.util.Comparator<? super T>)
```

> 规范原文：Represents an operation upon two operands of the same type, producing a result of the same type as the operands. This is a specialization of BiFunction for the case where the operands and the result are all of the same type. This is a &lt;a href="package-summary.html"&gt;functional interface&lt;/a&gt; whose functional method is Object)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the type of the operands and result of the operator</dd>
</dl>

## 返回值

返回 `BinaryOperator<T>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.BinaryOperator#minBy}}

## 参见

- {{Jref java.util.function.BinaryOperator#maxBy}} —— 同类的方法，放在一起看更清楚
- [`BinaryOperator`](../index.md) —— 这个类型的全部成员