---
title: setSize()
compat: java.util.Vector#setSize
generated: true
---

# setSize()

`Vector` 的 `setSize` 是实例方法，接收 1 个参数。

```java
public void setSize(int newSize)
```

> 规范原文：Sets the size of this vector. If the new size is greater than the current size, new null items are added to the end of the vector. If the new size is less than the current size, all components at index newSize and greater are discarded

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>newSize</code></dt>
<dd>the new size of this vector</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the new size is negative | `ArrayIndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#setSize}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员