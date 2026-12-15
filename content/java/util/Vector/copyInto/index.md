---
title: copyInto()
compat: java.util.Vector#copyInto
generated: true
---

# copyInto()

`Vector` 的 `copyInto` 是实例方法，接收 1 个参数。

```java
public void copyInto(Object[] anArray)
```

> 规范原文：Copies the components of this vector into the specified array. The item at index k in this vector is copied into component k of anArray

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>anArray</code></dt>
<dd>the array into which the components get copied</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the given array is null | `NullPointerException` |
| if the specified array is not large enough to hold all the components… | `IndexOutOfBoundsException` |
| if a component of this vector is not of a runtime type that can be sto… | `ArrayStoreException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#copyInto}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员