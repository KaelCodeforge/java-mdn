---
title: comparing()
compat: java.util.Comparator#comparing
generated: true
---

# comparing()

先用函数取出排序键，再按键比较，最常用的一层

`Comparator` 的 `comparing` 是静态方法，接收 2 个参数，返回 `Comparator<T>`，共 2 个重载。

```java
public static Comparator<T> comparing(java.util.function.Function<? super T, ? extends U>)
public static Comparator<T> comparing(java.util.function.Function<? super T, ? extends U>, java.util.Comparator<? super U>)
```

> 规范原文：Accepts a function that extracts a sort key from a type T, and returns a Comparator&lt;T&gt; that compares by that sort key using the specified Comparator. The returned comparator is serializable if the specified function and comparator are both serializable

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the type of element to be compared</dd>
<dt><code>&lt;U&gt;</code></dt>
<dd>the type of the sort key</dd>
<dt><code>keyExtractor</code></dt>
<dd>the function used to extract the sort key</dd>
<dt><code>keyComparator</code></dt>
<dd>the Comparator used to compare the sort key</dd>
</dl>

## 返回值

a comparator that compares by an extracted key using the specified Comparator

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if either argument is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Comparator#comparing-FunctionsuperT-extendsU, java.util.Comparator#comparing-FunctionsuperT-extendsU-Comparator}}

## 参见

- {{Jref java.util.Comparator#compare}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Comparator#comparingDouble}} —— 同类的方法，放在一起看更清楚
- [`Comparator`](../index.md) —— 这个类型的全部成员