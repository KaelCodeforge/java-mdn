---
title: lastElement()
compat: java.util.Vector#lastElement
generated: true
---

# lastElement()

`Vector` 的 `lastElement` 是实例方法，不接收参数，返回 `E`。

```java
public E lastElement()
```

> 规范原文：Returns the last component of the vector

## 返回值

the last component of the vector, i.e., the component at index size() - 1

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this vector is empty | `NoSuchElementException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#lastElement}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员