---
title: insertElementAt()
compat: java.util.Vector#insertElementAt
generated: true
---

# insertElementAt()

`Vector` 的 `insertElementAt` 是实例方法，接收 2 个参数。

```java
public void insertElementAt(E obj, int index)
```

> 规范原文：Inserts the specified object as a component in this vector at the specified index. Each component in this vector with an index greater or equal to the specified index is shifted upward to have an index one greater than the value it had previously. The index must be a value greater than or equal to 0 and less than or equal to the current size of the vector. (If the index is equal to the current siz…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>obj</code></dt>
<dd>the component to insert</dd>
<dt><code>index</code></dt>
<dd>where to insert the new component</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the index is out of range (index &lt; 0 || index &gt; size()) | `ArrayIndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#insertElementAt}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员