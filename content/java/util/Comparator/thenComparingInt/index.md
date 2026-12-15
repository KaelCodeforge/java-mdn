---
title: thenComparingInt()
compat: java.util.Comparator#thenComparingInt
generated: true
---

# thenComparingInt()

前一档相等时再按 int 键比

`Comparator` 的 `thenComparingInt` 是实例方法，接收 1 个参数，返回 `Comparator<T>`。

```java
public Comparator<T> thenComparingInt(java.util.function.ToIntFunction<? super T> keyExtractor)
```

> 规范原文：Returns a lexicographic-order comparator with a function that extracts a int sort key

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>keyExtractor</code></dt>
<dd>the function used to extract the integer sort key</dd>
</dl>

## 返回值

a lexicographic-order comparator composed of this and then the int sort key

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the argument is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Comparator#thenComparingInt}}

## 参见

- {{Jref java.util.Comparator#compare}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Comparator#comparing-FunctionsuperT-extendsU}} —— 同类的方法，放在一起看更清楚
- [`Comparator`](../index.md) —— 这个类型的全部成员