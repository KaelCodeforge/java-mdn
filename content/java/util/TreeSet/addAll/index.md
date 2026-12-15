---
title: addAll()
compat: java.util.TreeSet#addAll
generated: true
---

# addAll()

`TreeSet` 的 `addAll` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean addAll(java.util.Collection<? extends E> collection)
```

> 规范原文：Adds all of the elements in the specified collection to this set

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>collection containing elements to be added to this set</dd>
</dl>

## 返回值

true if this set changed as a result of the call

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the elements provided cannot be compared with the elements currentl… | `ClassCastException` |
| if the specified collection is null or if any element is null and this… | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TreeSet#addAll}}

## 参见

- {{Jref java.util.TreeSet#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TreeSet#ceiling}} —— 同类的方法，放在一起看更清楚
- [`TreeSet`](../index.md) —— 这个类型的全部成员