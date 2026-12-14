---
title: subSet()
compat: java.util.TreeSet#subSet
generated: true
---

# subSet()

`TreeSet` 的 `subSet` 是实例方法，接收 2 个参数，返回 `SortedSet<E>`，共 2 个重载。

```java
public SortedSet<E> subSet(E, E)
public NavigableSet<E> subSet(E, boolean, E, boolean)
```

## 返回值

返回 `SortedSet<E>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `ClassCastException` |
| if fromElement or toElement is null and this set uses natural ordering… | `NullPointerException` |
| javadoc 只列了类型，没写条件 | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TreeSet#subSet-T-T, java.util.TreeSet#subSet-T-boolean-T-boolean}}

## 参见

- {{Jref java.util.TreeSet#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TreeSet#addAll}} —— 同类的方法，放在一起看更清楚
- [`TreeSet`](../index.md) —— 这个类型的全部成员