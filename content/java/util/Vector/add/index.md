---
title: add()
compat: java.util.Vector#add
generated: true
---

# add()

`Vector` 的 `add` 是实例方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public boolean add(E)
public void add(int, E)
```

> 规范原文：Appends the specified element to the end of this Vector

> 其余重载：Inserts the specified element at the specified position in this Vector. Shifts the element currently at that position (if any) and any subsequent elements to the right (adds one to their indices)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>e</code></dt>
<dd>element to be appended to this Vector</dd>
<dt><code>index</code></dt>
<dd>index at which the specified element is to be inserted</dd>
<dt><code>element</code></dt>
<dd>element to be inserted</dd>
</dl>

## 返回值

true (as specified by Collection#add)

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the index is out of range (index &lt; 0 || index &gt; size()) | `ArrayIndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#add-T, java.util.Vector#add-int-T}}

## 参见

- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addElement}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员