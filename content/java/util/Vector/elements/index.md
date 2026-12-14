---
title: elements()
compat: java.util.Vector#elements
generated: true
---

# elements()

`Vector` 的 `elements` 是实例方法，不接收参数，返回 `Enumeration<E>`。

```java
public Enumeration<E> elements()
```

> 规范原文：Returns an enumeration of the components of this vector. The returned Enumeration object will generate all items in this vector. The first item generated is the item at index 0, then the item at index 1, and so on

## 返回值

an enumeration of the components of this vector

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#elements}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员