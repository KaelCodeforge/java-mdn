---
title: subSet()
compat: java.util.NavigableSet#subSet
generated: true
---

# subSet()

`NavigableSet` 的 `subSet` 是实例方法，接收 2 个参数，返回 `SortedSet<E>`，共 2 个重载。

```java
public abstract SortedSet<E> subSet(E, E)
public abstract NavigableSet<E> subSet(E, boolean, E, boolean)
```

## 返回值

返回 `SortedSet<E>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.NavigableSet#subSet-T-T, java.util.NavigableSet#subSet-T-boolean-T-boolean}}

## 参见

- {{Jref java.util.NavigableSet#ceiling}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.NavigableSet#descendingIterator}} —— 同类的方法，放在一起看更清楚
- [`NavigableSet`](../index.md) —— 这个类型的全部成员