---
title: contains()
compat: java.util.TreeSet#contains
generated: true
---

# contains()

`TreeSet` 的 `contains` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean contains(Object object)
```

> 规范原文：Returns true if this set contains the specified element. More formally, returns true if and only if this set contains an element e such that (o==null ? e==null : o.equals(e))

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>object to be checked for containment in this set</dd>
</dl>

## 返回值

true if this set contains the specified element

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified object cannot be compared with the elements currently… | `ClassCastException` |
| if the specified element is null and this set uses natural ordering, o… | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TreeSet#contains}}

## 参见

- {{Jref java.util.TreeSet#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TreeSet#addAll}} —— 同类的方法，放在一起看更清楚
- [`TreeSet`](../index.md) —— 这个类型的全部成员