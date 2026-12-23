---
title: scan()
compat: java.util.stream.Gatherers#scan
generated: true
---

# scan()

```java
public static Gatherer<T, ?, R> scan(java.util.function.Supplier<R> initial, java.util.function.BiFunction<? super R, ? super T, ? extends R> scanner)
```

## 描述

对元素做前缀扫描：每处理一个元素就输出一次当前累积值

`Gatherers` 的 `scan` 是静态方法，接收 2 个参数，返回 `Gatherer<T, ?, R>`。

> 规范原文：Returns a Gatherer that performs a Prefix Scan -- an incremental accumulation -- using the provided functions. Starting with an initial value obtained from the Supplier, each subsequent value is obtained by applying the BiFunction to the current value and the next input element, after which the resulting value is produced downstream. Example: lang = java: // will contain: ["1", "12", "123", "1234"…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>initial</code></dt>
<dd>the supplier of the initial value for the scanner</dd>
<dt><code>scanner</code></dt>
<dd>the function to apply for each element</dd>
</dl>

## 返回值

a new Gatherer which performs a prefix scan

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if any of the parameters are null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Gatherers#scan}}

## 参见

- {{Jref java.util.stream.Gatherers#fold}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Gatherers#mapConcurrent}} —— 同类的方法，放在一起看更清楚
- [`Gatherers`](../index.md) —— 这个类型的全部成员