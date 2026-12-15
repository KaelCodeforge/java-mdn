---
title: remove()
compat: java.util.LinkedList#remove
generated: true
---

# remove()

`LinkedList` 的 `remove` 是实例方法，不接收参数，返回 `E`，共 3 个重载。

```java
public E remove()
public boolean remove(Object obj)
public E remove(int index)
```

> 规范原文：Retrieves and removes the head (first element) of this list

> 其余重载：Removes the first occurrence of the specified element from this list, if it is present. If this list does not contain the element, it is unchanged. More formally, removes the element with the lowest index i such that (o==null ? get(i)==null : o.equals(get(i))) (if such an element exists). Returns tr…

> 其余重载：Removes the element at the specified position in this list. Shifts any subsequent elements to the left (subtracts one from their indices). Returns the element that was removed from the list

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>obj</code></dt>
<dd>element to be removed from this list, if present</dd>
<dt><code>index</code></dt>
<dd>the index of the element to be removed</dd>
</dl>

## 返回值

- the head of this list
- true if this list contained the specified element
- the element previously at the specified position

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this list is empty | `NoSuchElementException` |
| javadoc 只列了类型，没写条件 | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.LinkedList#remove, java.util.LinkedList#remove-Object, java.util.LinkedList#remove-int}}

## 参见

- {{Jref java.util.LinkedList#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.LinkedList#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`LinkedList`](../index.md) —— 这个类型的全部成员