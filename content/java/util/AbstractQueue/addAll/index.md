---
title: addAll()
compat: java.util.AbstractQueue#addAll
generated: true
---

# addAll()

`AbstractQueue` 的 `addAll` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean addAll(java.util.Collection<? extends E> collection)
```

> 规范原文：Adds all of the elements in the specified collection to this queue. Attempts to addAll of a queue to itself result in IllegalArgumentException. Further, the behavior of this operation is undefined if the specified collection is modified while the operation is in progress. This implementation iterates over the specified collection, and adds each element returned by the iterator to this queue, in tu…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>collection containing elements to be added to this queue</dd>
</dl>

## 返回值

true if this queue changed as a result of the call

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the class of an element of the specified collection prevents it fro… | `ClassCastException` |
| if the specified collection contains a null element and this queue doe… | `NullPointerException` |
| if some property of an element of the specified collection prevents it… | `IllegalArgumentException` |
| if not all the elements can be added at this time due to insertion res… | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractQueue#addAll}}

## 参见

- {{Jref java.util.AbstractQueue#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractQueue#clear}} —— 同类的方法，放在一起看更清楚
- [`AbstractQueue`](../index.md) —— 这个类型的全部成员