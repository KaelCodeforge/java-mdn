---
title: disjoint()
compat: java.util.Collections#disjoint
generated: true
---

# disjoint()

`Collections` 的 `disjoint` 是静态方法，接收 2 个参数，返回 `boolean`。

```java
public static boolean disjoint(java.util.Collection<?> collection, java.util.Collection<?> otherCollection)
```

> 规范原文：Returns true if the two specified collections have no elements in common. Care must be exercised if this method is used on collections that do not comply with the general contract for Collection. Implementations may elect to iterate over either collection and test for containment in the other collection (or to perform any equivalent computation). If either collection uses a nonstandard equality te…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>a collection</dd>
<dt><code>otherCollection</code></dt>
<dd>a collection</dd>
</dl>

## 返回值

true if the two specified collections have no elements in common

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if either collection is null | `NullPointerException` |
| if one collection contains an element that is of a type which is ineli… | `ClassCastException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#disjoint}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员