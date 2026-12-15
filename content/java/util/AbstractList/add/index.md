---
title: add()
compat: java.util.AbstractList#add
generated: true
---

# add()

`AbstractList` 的 `add` 是实例方法，共 2 个重载。

```java
public boolean add(E element)
public void add(int index, E element)
```

> 规范原文：Appends the specified element to the end of this list (optional operation). Lists that support this operation may place limitations on what elements may be added to this list. In particular, some lists will refuse to add null elements, and others will impose restrictions on the type of elements that may be added. List classes should clearly specify in their documentation any restrictions on what e…

> 其余重载：This implementation always throws an UnsupportedOperationException

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>element</code></dt>
<dd>element to be appended to this list</dd>
<dt><code>index</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

`add(E)` 返回 `boolean`：true (as specified by Collection#add)；`add(int, E)` 是 `void`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the add operation is not supported by this list | `UnsupportedOperationException` |
| if the class of the specified element prevents it from being added to… | `ClassCastException` |
| if the specified element is null and this list does not permit null el… | `NullPointerException` |
| if some property of this element prevents it from being added to this… | `IllegalArgumentException` |
| javadoc 只列了类型，没写条件 | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractList#add-T, java.util.AbstractList#add-int-T}}

## 参见

- {{Jref java.util.AbstractList#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractList#clear}} —— 同类的方法，放在一起看更清楚
- [`AbstractList`](../index.md) —— 这个类型的全部成员