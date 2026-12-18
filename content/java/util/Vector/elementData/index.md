---
title: elementData
compat: java.util.Vector#elementData
generated: true
---

# elementData

`Vector` 的 `elementData` 字段，类型 `Object[]`。

```java
protected Object[] elementData
```

> 规范原文：The array buffer into which the components of the vector are stored. The capacity of the vector is the length of this array buffer, and is at least large enough to contain all the vector's elements. Any array elements following the last element in the Vector are null

## 字段值

类型 `Object[]`。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#elementData}}

## 参见

- {{Jref java.util.Vector#capacityIncrement}} —— 同类的字段，放在一起看更清楚
- {{Jref java.util.Vector#elementCount}} —— 同类的字段，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员