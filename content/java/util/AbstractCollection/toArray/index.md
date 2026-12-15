---
title: toArray()
compat: java.util.AbstractCollection#toArray
generated: true
---

# toArray()

`AbstractCollection` 的 `toArray` 是实例方法，不接收参数，返回 `Object[]`，共 2 个重载。

```java
public Object[] toArray()
public T[] toArray(T[] array)
```

> 规范原文：This implementation returns an array containing all the elements returned by this collection's iterator, in the same order, stored in consecutive elements of the array, starting with index 0. The length of the returned array is equal to the number of elements returned by the iterator, even if the size of this collection changes during iteration, as might happen if the collection permits concurrent…

> 其余重载：This implementation returns an array containing all the elements returned by this collection's iterator in the same order, stored in consecutive elements of the array, starting with index 0. If the number of elements returned by the iterator is too large to fit into the specified array, then the ele…

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>array</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `Object[]`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `ArrayStoreException` |
| javadoc 只列了类型，没写条件 | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractCollection#toArray, java.util.AbstractCollection#toArray-T}}

## 参见

- {{Jref java.util.AbstractCollection#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractCollection#addAll}} —— 同类的方法，放在一起看更清楚
- [`AbstractCollection`](../index.md) —— 这个类型的全部成员