---
title: lastIndexOf()
compat: java.util.Vector#lastIndexOf
generated: true
---

# lastIndexOf()

`Vector` 的 `lastIndexOf` 是实例方法，接收 1 个参数，返回 `int`，共 2 个重载。

```java
public int lastIndexOf(Object obj)
public int lastIndexOf(Object obj, int index)
```

> 规范原文：Returns the index of the last occurrence of the specified element in this vector, or -1 if this vector does not contain the element. More formally, returns the highest index i such that (o==null ? get(i)==null : o.equals(get(i))), or -1 if there is no such index

> 其余重载：Returns the index of the last occurrence of the specified element in this vector, searching backwards from index, or returns -1 if the element is not found. More formally, returns the highest index i such that (i = index (o==null ? get(i)==null : o.equals(get(i)))), or -1 if there is no such index

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>obj</code></dt>
<dd>element to search for</dd>
<dt><code>index</code></dt>
<dd>index to start searching backwards from</dd>
</dl>

## 返回值

- the index of the last occurrence of the specified element in this vector, or -1 if this vector does not contain the element
- the index of the last occurrence of the element at position less than or equal to index in this vector; -1 if the element is not found

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified index is greater than or equal to the current size of… | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#lastIndexOf-Object, java.util.Vector#lastIndexOf-Object-int}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员