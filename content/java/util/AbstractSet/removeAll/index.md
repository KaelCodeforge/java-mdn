---
title: removeAll()
compat: java.util.AbstractSet#removeAll
generated: true
---

# removeAll()

`AbstractSet` 的 `removeAll` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean removeAll(java.util.Collection<?> collection)
```

> 规范原文：Removes from this set all of its elements that are contained in the specified collection (optional operation). If the specified collection is also a set, this operation effectively modifies this set so that its value is the asymmetric set difference of the two sets. This implementation determines which is the smaller of this set and the specified collection, by invoking the size method on each. If…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>collection containing elements to be removed from this set</dd>
</dl>

## 返回值

true if this set changed as a result of the call

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the removeAll operation is not supported by this set | `UnsupportedOperationException` |
| if the class of an element of this set is incompatible with the specif… | `ClassCastException` |
| if this set contains a null element and the specified collection does… | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractSet#removeAll}}

## 参见

- {{Jref java.util.AbstractSet#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractSet#hashCode}} —— 同类的方法，放在一起看更清楚
- [`AbstractSet`](../index.md) —— 这个类型的全部成员