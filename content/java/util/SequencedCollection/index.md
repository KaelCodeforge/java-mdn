---
title: SequencedCollection
compat: java.util.SequencedCollection
---

# SequencedCollection

**`SequencedCollection`** 是有确定遇到顺序、支持两端操作且可以反转的集合。

## 描述

```java
public interface SequencedCollection<E> extends java.util.Collection<E>
```

`SequencedCollection` 的元素具有**遇到顺序**（encounter order）：概念上元素从第一个到最后一个排成一条线性序列。它继承自 `Collection`，并在此基础上补充三组能力：

- **两端查看**：{{Jref java.util.SequencedCollection#getFirst}} 与 {{Jref java.util.SequencedCollection#getLast}} 分别返回第一个和最后一个元素；集合为空时抛出 `NoSuchElementException`。
- **两端增删**：{{Jref java.util.SequencedCollection#addFirst}} 与 {{Jref java.util.SequencedCollection#addLast}} 把元素放到最前或最后；{{Jref java.util.SequencedCollection#removeFirst}} 与 {{Jref java.util.SequencedCollection#removeLast}} 移除并返回第一个或最后一个元素，为空时抛出 `NoSuchElementException`。增删操作都是可选操作，不支持时实现抛出 `UnsupportedOperationException`。
- **反转视图**：{{Jref java.util.SequencedCollection#reversed}} 返回一个遇到顺序相反的**视图**。

### 反转视图

`reversed()` 返回的视图与原集合共享底层数据：视图的遇到顺序是原集合的逆序，所有对顺序敏感的操作（包括对视图自己的 `reversed()`）都按逆序进行。如果实现允许修改视图，修改会**写穿**到底层集合；反过来，对底层集合的修改是否在反转视图中可见，取决于具体实现。

反转视图通常只支持有限的修改操作：例如 `addFirst` 作用于反转视图等价于在原集合末尾添加，某些实现不允许这类操作时会抛出 `UnsupportedOperationException`。

### 谁实现了它

`List`、`Deque` 以及有序的 `Set` 实现（如 `LinkedHashSet`、`TreeSet` 所实现的 `NavigableSet`/`SortedSet` 链）都扩展了 `SequencedCollection`；数组、链表等实现因此自动获得了 `getFirst()`、`getLast()`、`reversed()` 等统一的方法。

{{Members java.util.SequencedCollection}}

## 版本兼容性

{{Compat java.util.SequencedCollection}}

{{MemberCompat java.util.SequencedCollection}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`SequencedSet`](../SequencedSet/index.md) —— 兼有遇到顺序与唯一性的集合
- [`SequencedMap`](../SequencedMap/index.md) —— 有序映射的对应接口
- [`Collection`](../Collection/index.md) —— 父接口
