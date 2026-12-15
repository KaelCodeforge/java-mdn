---
title: indexOf()
compat: java.util.Vector#indexOf
generated: true
---

# indexOf()

`Vector` 的 `indexOf` 是实例方法，返回 `int`，共 2 个重载。

```java
public int indexOf(Object object)
public int indexOf(Object object, int index)
```

> 规范原文：Returns the index of the first occurrence of the specified element in this vector, or -1 if this vector does not contain the element. More formally, returns the lowest index i such that (o==null ? get(i)==null : o.equals(get(i))), or -1 if there is no such index

> 其余重载：Returns the index of the first occurrence of the specified element in this vector, searching forwards from index, or returns -1 if the element is not found. More formally, returns the lowest index i such that (i = index (o==null ? get(i)==null : o.equals(get(i)))), or -1 if there is no such index

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>element to search for</dd>
<dt><code>index</code></dt>
<dd>index to start searching from</dd>
</dl>

## 返回值

- the index of the first occurrence of the specified element in this vector, or -1 if this vector does not contain the element
- the index of the first occurrence of the element in this vector at position index or later in the vector; -1 if the element is not found

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified index is negative | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#indexOf-Object, java.util.Vector#indexOf-Object-int}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员