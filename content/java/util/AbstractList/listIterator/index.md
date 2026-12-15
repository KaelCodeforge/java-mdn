---
title: listIterator()
compat: java.util.AbstractList#listIterator
generated: true
---

# listIterator()

`AbstractList` 的 `listIterator` 是实例方法，不接收参数，返回 `ListIterator<E>`，共 2 个重载。

```java
public ListIterator<E> listIterator()
public ListIterator<E> listIterator(int index)
```

> 规范原文：This implementation returns listIterator(0)

> 其余重载：This implementation returns a straightforward implementation of the ListIterator interface that extends the implementation of the Iterator interface returned by the iterator() method. The ListIterator implementation relies on the backing list's get(int), set(int, E), add(int, E) and remove(int) meth…

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>index</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `ListIterator<E>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractList#listIterator, java.util.AbstractList#listIterator-int}}

## 参见

- {{Jref java.util.AbstractList#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractList#addAll}} —— 同类的方法，放在一起看更清楚
- [`AbstractList`](../index.md) —— 这个类型的全部成员