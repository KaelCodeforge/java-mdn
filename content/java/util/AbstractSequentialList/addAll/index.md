---
title: addAll()
compat: java.util.AbstractSequentialList#addAll
generated: true
---

# addAll()

`AbstractSequentialList` 的 `addAll` 是实例方法，接收 2 个参数，返回 `boolean`。

```java
public boolean addAll(int, java.util.Collection<? extends E>)
```

> 规范原文：Inserts all of the elements in the specified collection into this list at the specified position (optional operation). Shifts the element currently at that position (if any) and any subsequent elements to the right (increases their indices). The new elements will appear in this list in the order that they are returned by the specified collection's iterator. The behavior of this operation is undefi…

## 返回值

返回 `boolean`。javadoc 没单独写 `@return`，语义见上面的规范原文。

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

{{Compat java.util.AbstractSequentialList#addAll}}

## 参见

- {{Jref java.util.AbstractSequentialList#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractSequentialList#get}} —— 同类的方法，放在一起看更清楚
- [`AbstractSequentialList`](../index.md) —— 这个类型的全部成员