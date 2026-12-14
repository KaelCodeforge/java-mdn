---
title: firstElement()
compat: java.util.Vector#firstElement
generated: true
---

# firstElement()

`Vector` 的 `firstElement` 是实例方法，不接收参数，返回 `E`。

```java
public E firstElement()
```

> 规范原文：Returns the first component (the item at index 0) of this vector

## 返回值

the first component of this vector

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this vector has no components | `NoSuchElementException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#firstElement}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员