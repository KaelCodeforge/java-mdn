---
title: subList()
compat: java.util.AbstractList#subList
generated: true
---

# subList()

`AbstractList` 的 `subList` 是实例方法，接收 2 个参数，返回 `List<E>`。

```java
public List<E> subList(int fromIndex, int toIndex)
```

> 规范原文：This implementation returns a list that subclasses AbstractList. The subclass stores, in private fields, the offset of the subList within the backing list, the size of the subList (which can change over its lifetime), and the expected modCount value of the backing list. There are two variants of the subclass, one of which implements RandomAccess. If this list implements RandomAccess the returned l…

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>fromIndex</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>toIndex</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `List<E>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if an endpoint index value is out of range (fromIndex &lt; 0 || toInde… | `IndexOutOfBoundsException` |
| if the endpoint indices are out of order (fromIndex &gt; toIndex) | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractList#subList}}

## 参见

- {{Jref java.util.AbstractList#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractList#addAll}} —— 同类的方法，放在一起看更清楚
- [`AbstractList`](../index.md) —— 这个类型的全部成员