---
title: and()
compat: java.util.function.DoublePredicate#and
generated: true
---

# and()

两个条件都成立才算过

`DoublePredicate` 的 `and` 是实例方法，接收 1 个参数，返回 `DoublePredicate`。

```java
public DoublePredicate and(java.util.function.DoublePredicate other)
```

> 规范原文：Returns a composed predicate that represents a short-circuiting logical AND of this predicate and another. When evaluating the composed predicate, if this predicate is false, then the other predicate is not evaluated. Any exceptions thrown during evaluation of either predicate are relayed to the caller; if evaluation of this predicate throws an exception, the other predicate will not be evaluated

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>other</code></dt>
<dd>a predicate that will be logically-ANDed with this predicate</dd>
</dl>

## 返回值

a composed predicate that represents the short-circuiting logical AND of this predicate and the other predicate

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if other is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.DoublePredicate#and}}

## 参见

- {{Jref java.util.function.DoublePredicate#negate}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.function.DoublePredicate#or}} —— 同类的方法，放在一起看更清楚
- [`DoublePredicate`](../index.md) —— 这个类型的全部成员