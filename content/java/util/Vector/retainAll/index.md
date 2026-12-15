---
title: retainAll()
compat: java.util.Vector#retainAll
generated: true
---

# retainAll()

`Vector` 的 `retainAll` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean retainAll(java.util.Collection<?> collection)
```

> 规范原文：Retains only the elements in this Vector that are contained in the specified Collection. In other words, removes from this Vector all of its elements that are not contained in the specified Collection

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>a collection of elements to be retained in this Vector (all other elements are removed)</dd>
</dl>

## 返回值

true if this Vector changed as a result of the call

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the types of one or more elements in this vector are incompatible w… | `ClassCastException` |
| if this vector contains one or more null elements and the specified co… | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#retainAll}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员