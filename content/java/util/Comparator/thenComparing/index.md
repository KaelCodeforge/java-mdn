---
title: thenComparing()
compat: java.util.Comparator#thenComparing
generated: true
---

# thenComparing()

前一档比出相等时再用后一档比，多级排序就这么串

`Comparator` 的 `thenComparing` 是实例方法，接收 1 个参数，返回 `Comparator<T>`，共 3 个重载。

```java
public Comparator<T> thenComparing(java.util.Comparator<? super T>)
public Comparator<T> thenComparing(java.util.function.Function<? super T, ? extends U>)
public Comparator<T> thenComparing(java.util.function.Function<? super T, ? extends U>, java.util.Comparator<? super U>)
```

> 规范原文：Returns a lexicographic-order comparator with another comparator. If this Comparator considers two elements equal, i.e. compare(a, b) == 0, other is used to determine the order. The returned comparator is serializable if the specified comparator is also serializable

> 其余重载：Returns a lexicographic-order comparator with a function that extracts a key to be compared with the given Comparator

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>other</code></dt>
<dd>the other comparator to be used when this comparator compares two objects that are equal</dd>
<dt><code>&lt;U&gt;</code></dt>
<dd>the type of the sort key</dd>
<dt><code>keyExtractor</code></dt>
<dd>the function used to extract the sort key</dd>
<dt><code>keyComparator</code></dt>
<dd>the Comparator used to compare the sort key</dd>
</dl>

## 返回值

- a lexicographic-order comparator composed of this and then the other comparator
- a lexicographic-order comparator composed of this comparator and then comparing on the key extracted by the keyExtractor function

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the argument is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Comparator#thenComparing-Comparator, java.util.Comparator#thenComparing-FunctionsuperT-extendsU, java.util.Comparator#thenComparing-FunctionsuperT-extendsU-Comparator}}

## 参见

- {{Jref java.util.Comparator#compare}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Comparator#comparing-FunctionsuperT-extendsU}} —— 同类的方法，放在一起看更清楚
- [`Comparator`](../index.md) —— 这个类型的全部成员