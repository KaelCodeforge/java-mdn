---
title: SequencedSet
compat: java.util.SequencedSet
---

# SequencedSet

**`SequencedSet`** 是同时具有确定遇到顺序与元素唯一性的集合，兼有 `SequencedCollection` 与 `Set` 的契约。

## 描述

```java
public interface SequencedSet<E> extends java.util.SequencedCollection<E>, java.util.Set<E>
```

`SequencedSet` 既可以看作一个**带有确定遇到顺序的 `Set`**，也可以看作一个**元素唯一的 `SequencedCollection`**。它继承了 {{Jref java.util.SequencedCollection#addFirst}} 等两端操作方法，同时遵守 `Set` 对重复元素的约定：同一元素在集合中至多出现一次。

它新增的唯一成员是协变的 {{Jref java.util.SequencedSet#reversed}}：返回类型收窄为 `SequencedSet<E>`，因此对反转视图继续调用 `Set` 上的方法（例如 `contains`）不需要再转型。反转视图的语义与 `SequencedCollection.reversed()` 相同：与原集合共享底层数据，顺序相反，修改写穿到底层集合。

`LinkedHashSet` 与 `TreeSet` 等有序集合实现都实现了这个接口。

{{Members java.util.SequencedSet}}

## 版本兼容性

{{Compat java.util.SequencedSet}}

{{MemberCompat java.util.SequencedSet}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`SequencedCollection`](../SequencedCollection/index.md) —— 父接口：两端操作与反转视图
- [`Set`](../Set/index.md) —— 不允许重复元素的集合
- [`LinkedHashSet`](../LinkedHashSet/index.md) —— 按插入顺序排列的集合
