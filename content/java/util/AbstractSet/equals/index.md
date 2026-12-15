---
title: equals()
compat: java.util.AbstractSet#equals
generated: true
---

# equals()

`AbstractSet` 的 `equals` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean equals(Object object)
```

> 规范原文：Compares the specified object with this set for equality. Returns true if the given object is also a set, the two sets have the same size, and every member of the given set is contained in this set. This ensures that the equals method works properly across different implementations of the Set interface. This implementation first checks if the specified object is this set; if so it returns true. Th…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>object to be compared for equality with this set</dd>
</dl>

## 返回值

true if the specified object is equal to this set

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractSet#equals}}

## 参见

- {{Jref java.util.AbstractSet#hashCode}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractSet#removeAll}} —— 同类的方法，放在一起看更清楚
- [`AbstractSet`](../index.md) —— 这个类型的全部成员