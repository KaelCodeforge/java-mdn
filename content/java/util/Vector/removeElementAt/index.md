---
title: removeElementAt()
compat: java.util.Vector#removeElementAt
generated: true
---

# removeElementAt()

`Vector` 的 `removeElementAt` 是实例方法，接收 1 个参数。

```java
public void removeElementAt(int index)
```

> 规范原文：Deletes the component at the specified index. Each component in this vector with an index greater or equal to the specified index is shifted downward to have an index one smaller than the value it had previously. The size of this vector is decreased by 1. The index must be a value greater than or equal to 0 and less than the current size of the vector. This method is identical in functionality to…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>index</code></dt>
<dd>the index of the object to remove</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the index is out of range (index &lt; 0 || index &gt;= size()) | `ArrayIndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#removeElementAt}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员