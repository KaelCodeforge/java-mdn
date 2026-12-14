---
title: remove()
compat: java.util.AbstractSequentialList#remove
generated: true
---

# remove()

`AbstractSequentialList` 的 `remove` 是实例方法，接收 1 个参数，返回 `E`。

```java
public E remove(int)
```

> 规范原文：Removes the element at the specified position in this list (optional operation). Shifts any subsequent elements to the left (subtracts one from their indices). Returns the element that was removed from the list. This implementation first gets a list iterator pointing to the indexed element (with listIterator(index)). Then, it removes the element with ListIterator.remove. Note that this implementat…

## 返回值

返回 `E`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `UnsupportedOperationException` |
| javadoc 只列了类型，没写条件 | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractSequentialList#remove}}

## 参见

- {{Jref java.util.AbstractSequentialList#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractSequentialList#addAll}} —— 同类的方法，放在一起看更清楚
- [`AbstractSequentialList`](../index.md) —— 这个类型的全部成员