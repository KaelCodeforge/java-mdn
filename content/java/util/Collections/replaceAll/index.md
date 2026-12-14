---
title: replaceAll()
compat: java.util.Collections#replaceAll
generated: true
---

# replaceAll()

`Collections` 的 `replaceAll` 是静态方法，接收 3 个参数，返回 `boolean`。

```java
public static boolean replaceAll(java.util.List<T>, T, T)
```

> 规范原文：Replaces all occurrences of one specified value in a list with another. More formally, replaces with newVal each element e in list such that (oldVal==null ? e==null : oldVal.equals(e)). (This method has no effect on the size of the list.)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the list</dd>
<dt><code>list</code></dt>
<dd>the list in which replacement is to occur</dd>
<dt><code>oldVal</code></dt>
<dd>the old value to be replaced</dd>
<dt><code>newVal</code></dt>
<dd>the new value with which oldVal is to be replaced</dd>
</dl>

## 返回值

true if list contained one or more elements e such that (oldVal==null ? e==null : oldVal.equals(e))

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified list or its list-iterator does not support the set op… | `UnsupportedOperationException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#replaceAll}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员