---
title: andThen()
compat: java.util.stream.Gatherer#andThen
generated: true
---

# andThen()

```java
public Gatherer<T, ?, RR> andThen(java.util.stream.Gatherer<? super R, ?, ? extends RR> that)
```

## 描述

返回把本 Gatherer 的输出接到另一个 Gatherer 输入上的组合 Gatherer

`Gatherer` 的 `andThen` 是实例方法，接收 1 个参数，返回 `Gatherer<T, ?, RR>`。

> 规范原文：Returns a composed Gatherer which connects the output of this Gatherer to the input of that Gatherer

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>that</code></dt>
<dd>the other gatherer</dd>
</dl>

## 返回值

returns a composed Gatherer which connects the output of this Gatherer as input that Gatherer

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the argument is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Gatherer#andThen}}

## 参见

- {{Jref java.util.stream.Gatherer#combiner}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Gatherer#defaultCombiner}} —— 同类的方法，放在一起看更清楚
- [`Gatherer`](../index.md) —— 这个类型的全部成员