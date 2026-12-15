---
title: removeElement()
compat: java.util.Vector#removeElement
generated: true
---

# removeElement()

`Vector` 的 `removeElement` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean removeElement(Object object)
```

> 规范原文：Removes the first (lowest-indexed) occurrence of the argument from this vector. If the object is found in this vector, each component in the vector with an index greater or equal to the object's index is shifted downward to have an index one smaller than the value it had previously. This method is identical in functionality to the #remove(Object) method (which is part of the List interface)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>the component to be removed</dd>
</dl>

## 返回值

true if the argument was a component of this vector; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#removeElement}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员