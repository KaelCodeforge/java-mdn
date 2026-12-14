---
title: comparingDouble()
compat: java.util.Comparator#comparingDouble
generated: true
---

# comparingDouble()

用 double 键比较，省掉装箱

`Comparator` 的 `comparingDouble` 是静态方法，接收 1 个参数，返回 `Comparator<T>`。

```java
public static Comparator<T> comparingDouble(java.util.function.ToDoubleFunction<? super T>)
```

> 规范原文：Accepts a function that extracts a double sort key from a type T, and returns a Comparator&lt;T&gt; that compares by that sort key. The returned comparator is serializable if the specified function is also serializable

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the type of element to be compared</dd>
<dt><code>keyExtractor</code></dt>
<dd>the function used to extract the double sort key</dd>
</dl>

## 返回值

a comparator that compares by an extracted key

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the argument is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Comparator#comparingDouble}}

## 参见

- {{Jref java.util.Comparator#compare}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Comparator#comparing-FunctionsuperT-extendsU}} —— 同类的方法，放在一起看更清楚
- [`Comparator`](../index.md) —— 这个类型的全部成员