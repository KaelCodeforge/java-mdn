---
title: compose()
compat: java.util.function.LongUnaryOperator#compose
generated: true
---

# compose()

先算传入的那个，再算自己

`LongUnaryOperator` 的 `compose` 是实例方法，接收 1 个参数，返回 `LongUnaryOperator`。

```java
public LongUnaryOperator compose(java.util.function.LongUnaryOperator operand)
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

{{Compat java.util.function.LongUnaryOperator#compose}}

## 参见

- {{Jref java.util.function.LongUnaryOperator#andThen}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.function.LongUnaryOperator#applyAsLong}} —— 同类的方法，放在一起看更清楚
- [`LongUnaryOperator`](../index.md) —— 这个类型的全部成员