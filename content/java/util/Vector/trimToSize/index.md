---
title: trimToSize()
compat: java.util.Vector#trimToSize
generated: true
---

# trimToSize()

`Vector` 的 `trimToSize` 是实例方法，不接收参数。

```java
public void trimToSize()
```

> 规范原文：Trims the capacity of this vector to be the vector's current size. If the capacity of this vector is larger than its current size, then the capacity is changed to equal the size by replacing its internal data array, kept in the field elementData, with a smaller one. An application can use this operation to minimize the storage of a vector

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#trimToSize}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员