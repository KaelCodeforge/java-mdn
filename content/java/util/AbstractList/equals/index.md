---
title: equals()
compat: java.util.AbstractList#equals
generated: true
---

# equals()

`AbstractList` 的 `equals` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean equals(Object object)
```

> 规范原文：Compares the specified object with this list for equality. Returns true if and only if the specified object is also a list, both lists have the same size, and all corresponding pairs of elements in the two lists are equal. (Two elements e1 and e2 are equal if (e1==null ? e2==null : e1.equals(e2)).) In other words, two lists are defined to be equal if they contain the same elements in the same orde…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>the object to be compared for equality with this list</dd>
</dl>

## 返回值

true if the specified object is equal to this list

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractList#equals}}

## 参见

- {{Jref java.util.AbstractList#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractList#addAll}} —— 同类的方法，放在一起看更清楚
- [`AbstractList`](../index.md) —— 这个类型的全部成员