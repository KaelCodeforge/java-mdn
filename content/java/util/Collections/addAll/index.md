---
title: addAll()
compat: java.util.Collections#addAll
generated: true
---

# addAll()

`Collections` 的 `addAll` 是静态方法，接收 2 个参数，返回 `boolean`。

```java
public static boolean addAll(java.util.Collection<? super T>, T[])
```

> 规范原文：Adds all of the specified elements to the specified collection. Elements to be added may be specified individually or as an array. The behavior of this convenience method is identical to that of c.addAll(Arrays.asList(elements)), but this method is likely to run significantly faster under most implementations. When elements are specified individually, this method provides a convenient way to add a…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the elements to add and of the collection</dd>
<dt><code>c</code></dt>
<dd>the collection into which elements are to be inserted</dd>
<dt><code>elements</code></dt>
<dd>the elements to insert into c</dd>
</dl>

## 返回值

true if the collection changed as a result of the call

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if c does not support the add operation | `UnsupportedOperationException` |
| if elements contains one or more null values and c does not permit nul… | `NullPointerException` |
| if some property of a value in elements prevents it from being added t… | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#addAll}}

## 参见

- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#binarySearch-Comparable-T}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员