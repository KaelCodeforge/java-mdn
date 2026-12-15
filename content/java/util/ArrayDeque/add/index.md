---
title: add()
compat: java.util.ArrayDeque#add
generated: true
---

# add()

`ArrayDeque` 的 `add` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean add(E element)
```

> 规范原文：Inserts the specified element at the end of this deque. This method is equivalent to #addLast

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>element</code></dt>
<dd>the element to add</dd>
</dl>

## 返回值

true (as specified by Collection#add)

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified element is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ArrayDeque#add}}

## 参见

- {{Jref java.util.ArrayDeque#addFirst}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ArrayDeque#addLast}} —— 同类的方法，放在一起看更清楚
- [`ArrayDeque`](../index.md) —— 这个类型的全部成员