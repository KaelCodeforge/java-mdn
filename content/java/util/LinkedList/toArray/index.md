---
title: toArray()
compat: java.util.LinkedList#toArray
generated: true
---

# toArray()

`LinkedList` 的 `toArray` 是实例方法，不接收参数，返回 `Object[]`，共 2 个重载。

```java
public Object[] toArray()
public T[] toArray(T[] array)
```

> 规范原文：Returns an array containing all of the elements in this list in proper sequence (from first to last element). The returned array will be "safe" in that no references to it are maintained by this list. (In other words, this method must allocate a new array). The caller is thus free to modify the returned array. This method acts as bridge between array-based and collection-based APIs

> 其余重载：Returns an array containing all of the elements in this list in proper sequence (from first to last element); the runtime type of the returned array is that of the specified array. If the list fits in the specified array, it is returned therein. Otherwise, a new array is allocated with the runtime t…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>array</code></dt>
<dd>the array into which the elements of the list are to be stored, if it is big enough; other…</dd>
</dl>

## 返回值

- an array containing all of the elements in this list in proper sequence
- an array containing the elements of the list

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the runtime type of the specified array is not a supertype of the r… | `ArrayStoreException` |
| if the specified array is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.LinkedList#toArray, java.util.LinkedList#toArray-T}}

## 参见

- {{Jref java.util.LinkedList#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.LinkedList#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`LinkedList`](../index.md) —— 这个类型的全部成员