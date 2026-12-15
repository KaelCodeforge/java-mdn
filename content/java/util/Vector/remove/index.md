---
title: remove()
compat: java.util.Vector#remove
generated: true
---

# remove()

`Vector` 的 `remove` 是实例方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public boolean remove(Object obj)
public E remove(int index)
```

> 规范原文：Removes the first occurrence of the specified element in this Vector If the Vector does not contain the element, it is unchanged. More formally, removes the element with the lowest index i such that (o==null ? get(i)==null : o.equals(get(i))) (if such an element exists)

> 其余重载：Removes the element at the specified position in this Vector. Shifts any subsequent elements to the left (subtracts one from their indices). Returns the element that was removed from the Vector

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>obj</code></dt>
<dd>element to be removed from this Vector, if present</dd>
<dt><code>index</code></dt>
<dd>the index of the element to be removed</dd>
</dl>

## 返回值

- true if the Vector contained the specified element
- element that was removed

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the index is out of range (index &lt; 0 || index &gt;= size()) | `ArrayIndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#remove-Object, java.util.Vector#remove-int}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员