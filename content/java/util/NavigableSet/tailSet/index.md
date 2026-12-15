---
title: tailSet()
compat: java.util.NavigableSet#tailSet
generated: true
---

# tailSet()

`NavigableSet` 的 `tailSet` 是实例方法，接收 1 个参数，返回 `SortedSet<E>`，共 2 个重载。

```java
public abstract SortedSet<E> tailSet(E fromElement)
public abstract NavigableSet<E> tailSet(E fromElement, boolean inclusive)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>fromElement</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>inclusive</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `SortedSet<E>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.NavigableSet#tailSet-T, java.util.NavigableSet#tailSet-T-boolean}}

## 参见

- {{Jref java.util.NavigableSet#ceiling}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.NavigableSet#descendingIterator}} —— 同类的方法，放在一起看更清楚
- [`NavigableSet`](../index.md) —— 这个类型的全部成员