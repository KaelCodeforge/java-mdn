---
title: andThen()
compat: java.util.function.DoubleUnaryOperator#andThen
generated: true
---

# andThen()

算完再由下一个 DoubleUnaryOperator 接着算

`DoubleUnaryOperator` 的 `andThen` 是实例方法，接收 1 个参数，返回 `DoubleUnaryOperator`。

```java
public DoubleUnaryOperator andThen(java.util.function.DoubleUnaryOperator after)
```

> 规范原文：Returns a composed operator that first applies this operator to its input, and then applies the after operator to the result. If evaluation of either operator throws an exception, it is relayed to the caller of the composed operator

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>after</code></dt>
<dd>the operator to apply after this operator is applied</dd>
</dl>

## 返回值

a composed operator that first applies this operator and then applies the after operator

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if after is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.DoubleUnaryOperator#andThen}}

## 参见

- {{Jref java.util.function.DoubleUnaryOperator#applyAsDouble}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.function.DoubleUnaryOperator#compose}} —— 同类的方法，放在一起看更清楚
- [`DoubleUnaryOperator`](../index.md) —— 这个类型的全部成员