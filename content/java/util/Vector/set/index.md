---
title: set()
compat: java.util.Vector#set
generated: true
---

# set()

`Vector` 的 `set` 是实例方法，接收 2 个参数，返回 `E`。

```java
public E set(int index, E element)
```

> 规范原文：Replaces the element at the specified position in this Vector with the specified element

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>index</code></dt>
<dd>index of the element to replace</dd>
<dt><code>element</code></dt>
<dd>element to be stored at the specified position</dd>
</dl>

## 返回值

the element previously at the specified position

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the index is out of range (index &lt; 0 || index &gt;= size()) | `ArrayIndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#set}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员