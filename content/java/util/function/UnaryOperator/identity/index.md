---
title: identity()
compat: java.util.function.UnaryOperator#identity
generated: true
---

# identity()

原样返回输入的恒等函数，比写 x -> x 更明确

`UnaryOperator` 的 `identity` 是静态方法，不接收参数，返回 `UnaryOperator<T>`。

```java
public static UnaryOperator<T> identity()
```

> 规范原文：Represents an operation on a single operand that produces a result of the same type as its operand. This is a specialization of Function for the case where the operand and result are of the same type. This is a &lt;a href="package-summary.html"&gt;functional interface&lt;/a&gt; whose functional method is #apply(Object)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the type of the operand and result of the operator</dd>
</dl>

## 返回值

返回 `UnaryOperator<T>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.UnaryOperator#identity}}

## 参见

- [`UnaryOperator`](../index.md) —— 这个类型的全部成员