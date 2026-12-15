---
title: remove()
compat: java.util.TreeSet#remove
generated: true
---

# remove()

`TreeSet` 的 `remove` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean remove(Object object)
```

> 规范原文：Removes the specified element from this set if it is present. More formally, removes an element e such that (o==null ? e==null : o.equals(e)), if this set contains such an element. Returns true if this set contained the element (or equivalently, if this set changed as a result of the call). (This set will not contain the element once the call returns.)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>object to be removed from this set, if present</dd>
</dl>

## 返回值

true if this set contained the specified element

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified object cannot be compared with the elements currently… | `ClassCastException` |
| if the specified element is null and this set uses natural ordering, o… | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TreeSet#remove}}

## 参见

- {{Jref java.util.TreeSet#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TreeSet#addAll}} —— 同类的方法，放在一起看更清楚
- [`TreeSet`](../index.md) —— 这个类型的全部成员