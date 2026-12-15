---
title: subList()
compat: java.util.Vector#subList
generated: true
---

# subList()

`Vector` 的 `subList` 是实例方法，接收 2 个参数，返回 `List<E>`。

```java
public List<E> subList(int fromIndex, int toIndex)
```

> 规范原文：Returns a view of the portion of this List between fromIndex, inclusive, and toIndex, exclusive. (If fromIndex and toIndex are equal, the returned List is empty.) The returned List is backed by this List, so changes in the returned List are reflected in this List, and vice-versa. The returned List supports all of the optional List operations supported by this List. This method eliminates the need…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>fromIndex</code></dt>
<dd>low endpoint (inclusive) of the subList</dd>
<dt><code>toIndex</code></dt>
<dd>high endpoint (exclusive) of the subList</dd>
</dl>

## 返回值

a view of the specified range within this List

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if an endpoint index value is out of range (fromIndex &lt; 0 || toInde… | `IndexOutOfBoundsException` |
| if the endpoint indices are out of order (fromIndex &gt; toIndex) | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#subList}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员