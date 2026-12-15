---
title: setElementAt()
compat: java.util.Vector#setElementAt
generated: true
---

# setElementAt()

`Vector` 的 `setElementAt` 是实例方法，接收 2 个参数。

```java
public void setElementAt(E obj, int index)
```

> 规范原文：Sets the component at the specified index of this vector to be the specified object. The previous component at that position is discarded. The index must be a value greater than or equal to 0 and less than the current size of the vector. This method is identical in functionality to the E) method (which is part of the List interface). Note that the set method reverses the order of the parameters, t…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>obj</code></dt>
<dd>what the component is to be set to</dd>
<dt><code>index</code></dt>
<dd>the specified index</dd>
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

{{Compat java.util.Vector#setElementAt}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员