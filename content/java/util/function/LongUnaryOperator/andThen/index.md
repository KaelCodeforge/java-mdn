---
title: andThen()
compat: java.util.function.LongUnaryOperator#andThen
generated: true
---

# andThen()

算完再由下一个 LongUnaryOperator 接着算

`LongUnaryOperator` 的 `andThen` 是实例方法，接收 1 个参数，返回 `LongUnaryOperator`。

```java
public LongUnaryOperator andThen(java.util.function.LongUnaryOperator after)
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

{{Compat java.util.function.LongUnaryOperator#andThen}}

## 参见

- {{Jref java.util.function.LongUnaryOperator#applyAsLong}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.function.LongUnaryOperator#compose}} —— 同类的方法，放在一起看更清楚
- [`LongUnaryOperator`](../index.md) —— 这个类型的全部成员