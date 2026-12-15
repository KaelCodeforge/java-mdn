---
title: compose()
compat: java.util.function.IntUnaryOperator#compose
generated: true
---

# compose()

先算传入的那个，再算自己

`IntUnaryOperator` 的 `compose` 是实例方法，接收 1 个参数，返回 `IntUnaryOperator`。

```java
public IntUnaryOperator compose(java.util.function.IntUnaryOperator operand)
```

> 规范原文：Applies this operator to the given operand

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>operand</code></dt>
<dd>the operand</dd>
</dl>

## 返回值

the operator result

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.IntUnaryOperator#compose}}

## 参见

- {{Jref java.util.function.IntUnaryOperator#andThen}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.function.IntUnaryOperator#applyAsInt}} —— 同类的方法，放在一起看更清楚
- [`IntUnaryOperator`](../index.md) —— 这个类型的全部成员