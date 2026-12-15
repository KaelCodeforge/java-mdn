---
title: removeFirstOccurrence()
compat: java.util.ArrayDeque#removeFirstOccurrence
generated: true
---

# removeFirstOccurrence()

`ArrayDeque` 的 `removeFirstOccurrence` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean removeFirstOccurrence(Object object)
```

> 规范原文：Removes the first occurrence of the specified element in this deque (when traversing the deque from head to tail). If the deque does not contain the element, it is unchanged. More formally, removes the first element e such that o.equals(e) (if such an element exists). Returns true if this deque contained the specified element (or equivalently, if this deque changed as a result of the call)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>element to be removed from this deque, if present</dd>
</dl>

## 返回值

true if the deque contained the specified element

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ArrayDeque#removeFirstOccurrence}}

## 参见

- {{Jref java.util.ArrayDeque#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ArrayDeque#addFirst}} —— 同类的方法，放在一起看更清楚
- [`ArrayDeque`](../index.md) —— 这个类型的全部成员