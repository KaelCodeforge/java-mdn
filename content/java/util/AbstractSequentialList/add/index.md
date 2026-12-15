---
title: add()
compat: java.util.AbstractSequentialList#add
generated: true
---

# add()

`AbstractSequentialList` 的 `add` 是实例方法，接收 2 个参数。

```java
public void add(int index, E element)
```

> 规范原文：Inserts the specified element at the specified position in this list (optional operation). Shifts the element currently at that position (if any) and any subsequent elements to the right (adds one to their indices). This implementation first gets a list iterator pointing to the indexed element (with listIterator(index)). Then, it inserts the specified element with ListIterator.add. Note that this…

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>index</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>element</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `UnsupportedOperationException` |
| javadoc 只列了类型，没写条件 | `ClassCastException` |
| javadoc 只列了类型，没写条件 | `NullPointerException` |
| javadoc 只列了类型，没写条件 | `IllegalArgumentException` |
| javadoc 只列了类型，没写条件 | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractSequentialList#add}}

## 参见

- {{Jref java.util.AbstractSequentialList#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractSequentialList#get}} —— 同类的方法，放在一起看更清楚
- [`AbstractSequentialList`](../index.md) —— 这个类型的全部成员