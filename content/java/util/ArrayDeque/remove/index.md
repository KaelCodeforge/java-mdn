---
title: remove()
compat: java.util.ArrayDeque#remove
generated: true
---

# remove()

`ArrayDeque` 的 `remove` 是实例方法，不接收参数，返回 `E`，共 2 个重载。

```java
public E remove()
public boolean remove(Object obj)
```

> 规范原文：Retrieves and removes the head of the queue represented by this deque. This method differs from poll only in that it throws an exception if this deque is empty. This method is equivalent to #removeFirst

> 其余重载：Removes a single instance of the specified element from this deque. If the deque does not contain the element, it is unchanged. More formally, removes the first element e such that o.equals(e) (if such an element exists). Returns true if this deque contained the specified element (or equivalently, i…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>obj</code></dt>
<dd>element to be removed from this deque, if present</dd>
</dl>

## 返回值

- the head of the queue represented by this deque
- true if this deque contained the specified element

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `NoSuchElementException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ArrayDeque#remove, java.util.ArrayDeque#remove-Object}}

## 参见

- {{Jref java.util.ArrayDeque#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ArrayDeque#addFirst}} —— 同类的方法，放在一起看更清楚
- [`ArrayDeque`](../index.md) —— 这个类型的全部成员