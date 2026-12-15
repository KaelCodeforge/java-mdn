---
title: addFirst()
compat: java.util.ArrayDeque#addFirst
generated: true
---

# addFirst()

`ArrayDeque` 的 `addFirst` 是实例方法，接收 1 个参数。

```java
public void addFirst(E element)
```

> 规范原文：Inserts the specified element at the front of this deque

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>element</code></dt>
<dd>the element to add</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified element is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ArrayDeque#addFirst}}

## 参见

- {{Jref java.util.ArrayDeque#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ArrayDeque#addLast}} —— 同类的方法，放在一起看更清楚
- [`ArrayDeque`](../index.md) —— 这个类型的全部成员