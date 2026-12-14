---
title: clear()
compat: java.util.AbstractCollection#clear
generated: true
---

# clear()

`AbstractCollection` 的 `clear` 是实例方法，不接收参数。

```java
public void clear()
```

> 规范原文：This implementation iterates over this collection, removing each element using the Iterator.remove operation. Most implementations will probably choose to override this method for efficiency. Note that this implementation will throw an UnsupportedOperationException if the iterator returned by this collection's iterator method does not implement the remove method and this collection is non-empty

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `UnsupportedOperationException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractCollection#clear}}

## 参见

- {{Jref java.util.AbstractCollection#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractCollection#addAll}} —— 同类的方法，放在一起看更清楚
- [`AbstractCollection`](../index.md) —— 这个类型的全部成员