---
title: add()
compat: java.util.AbstractQueue#add
generated: true
---

# add()

`AbstractQueue` 的 `add` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean add(E element)
```

> 规范原文：Inserts the specified element into this queue if it is possible to do so immediately without violating capacity restrictions, returning true upon success and throwing an IllegalStateException if no space is currently available. This implementation returns true if offer succeeds, else throws an IllegalStateException

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>element</code></dt>
<dd>the element to add</dd>
</dl>

## 返回值

true (as specified by Collection#add)

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the element cannot be added at this time due to capacity restrictio… | `IllegalStateException` |
| if the class of the specified element prevents it from being added to… | `ClassCastException` |
| if the specified element is null and this queue does not permit null e… | `NullPointerException` |
| if some property of this element prevents it from being added to this… | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractQueue#add}}

## 参见

- {{Jref java.util.AbstractQueue#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractQueue#clear}} —— 同类的方法，放在一起看更清楚
- [`AbstractQueue`](../index.md) —— 这个类型的全部成员