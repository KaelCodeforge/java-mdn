---
title: removeAll()
compat: java.util.Vector#removeAll
generated: true
---

# removeAll()

`Vector` 的 `removeAll` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean removeAll(java.util.Collection<?> collection)
```

> 规范原文：Removes from this Vector all of its elements that are contained in the specified Collection

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>a collection of elements to be removed from the Vector</dd>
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

{{Compat java.util.Vector#removeAll}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员