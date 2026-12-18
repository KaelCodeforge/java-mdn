---
title: removeRange()
compat: java.util.AbstractList#removeRange
generated: true
---

# removeRange()

`AbstractList` 的 `removeRange` 是实例方法，接收 2 个参数。

```java
protected void removeRange(int fromIndex, int toIndex)
```

> 规范原文：Removes from this list all of the elements whose index is between fromIndex, inclusive, and toIndex, exclusive. Shifts any succeeding elements to the left (reduces their index). This call shortens the list by (toIndex - fromIndex) elements. (If toIndex==fromIndex, this operation has no effect.) This method is called by the clear operation on this list and its subLists. Overriding this method to ta…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>fromIndex</code></dt>
<dd>index of first element to be removed</dd>
<dt><code>toIndex</code></dt>
<dd>index after last element to be removed</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractList#removeRange}}

## 参见

- {{Jref java.util.AbstractList#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractList#addAll}} —— 同类的方法，放在一起看更清楚
- [`AbstractList`](../index.md) —— 这个类型的全部成员