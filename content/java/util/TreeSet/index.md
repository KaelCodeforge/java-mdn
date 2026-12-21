---
title: TreeSet
compat: java.util.TreeSet
---

# TreeSet

**`TreeSet`** 是基于 `TreeMap` 的 `NavigableSet` 实现：元素始终按顺序排列，支持查找最近的元素、取得有序视图和双向迭代，代价是每次操作都需要排序比较。

## 描述

`TreeSet` 是一个基于红黑树的 `NavigableSet` 实现，底层由一个 `TreeMap` 支撑。元素的顺序由元素的**自然顺序**（实现 `Comparable`）决定，或者由创建集合时提供的 `Comparator` 决定，具体取决于使用哪个构造器：

```java
public class TreeSet<E> extends java.util.AbstractSet<E> implements java.util.NavigableSet<E>, Cloneable, java.io.Serializable
```

类型参数 `E` 是该集合维护的元素类型。

这个实现保证基本操作（`add`、`remove`、`contains`）的时间复杂度为 `O(log n)`。由于元素有序，它额外提供了 `first`、`last`、`lower`、`floor`、`ceiling`、`higher`、`pollFirst`、`pollLast`，以及 `headSet`、`tailSet`、`subSet` 等范围视图。

### 排序必须与 equals 一致

集合维护的顺序（无论是否提供了显式比较器）必须**与 `equals` 一致**，才能正确实现 `Set` 接口（「与 equals 一致」的精确定义见 `Comparable` 或 `Comparator`）。`Set` 接口的约定建立在 `equals` 之上，而 `TreeSet` 实例在做所有元素比较时用的是 `compareTo`（或 `compare`）方法，因此被比较方法判定为相等的两个元素，从这个集合的角度看就是相等的。即使排序与 `equals` 不一致，集合的行为仍然是明确的，只是它不再遵守 `Set` 接口的一般约定。

换一句话说：往 `TreeSet` 里放两个 `compareTo` 返回 0 但 `equals` 返回 `false` 的对象，后放的那个会被当作重复元素，不会被存进去。把自定义类型放进 `TreeSet` 时，应当让 `compareTo` 的判定与 `equals` 保持一致。

### 非线程安全

这个实现**不是同步的**。如果多个线程并发访问一个树集合，并且至少有一个线程修改了集合，就必须在外部进行同步。通常的做法是在某个天然封装了该集合的对象上同步；如果没有这样的对象，应当在创建时用 `Collections.synchronizedSortedSet` 包装：`SortedSet s = Collections.synchronizedSortedSet(new TreeSet(...));`。

### 迭代器的 fail-fast 行为

本类的 `iterator` 方法返回的迭代器是 **fail-fast** 的：迭代器创建之后，如果集合被以任何方式修改（除了通过迭代器自己的 `remove` 方法），迭代器将抛出 `ConcurrentModificationException`。所以面对并发修改时，迭代器会快速而干净地失败，而不是在将来某个不确定的时刻冒险表现出任意、不确定的行为。

需要注意，迭代器的 fail-fast 行为无法被保证。一般来说，在存在非同步并发修改的情况下，不可能做出任何硬性保证。fail-fast 迭代器只是尽最大努力抛出 `ConcurrentModificationException`，因此依赖这一异常来保证程序正确性是错误的：fail-fast 行为应当只用来检测 bug。

这个类是 Java Collections Framework 的一员。

### 常用操作速览

| 想做的事 | 方法 |
|---|---|
| 按自然顺序或自定义规则排序 | [TreeSet(...)](./constructors/)、{{Jref java.util.TreeSet#comparator}} |
| 加入、判断、移除单个元素 | {{Jref java.util.TreeSet#add}}、{{Jref java.util.TreeSet#contains}}、{{Jref java.util.TreeSet#remove}} |
| 取最大 / 最小元素 | {{Jref java.util.TreeSet#first}}、{{Jref java.util.TreeSet#last}}、{{Jref java.util.TreeSet#pollFirst}}、{{Jref java.util.TreeSet#pollLast}} |
| 按值找最近元素 | {{Jref java.util.TreeSet#lower}}、{{Jref java.util.TreeSet#floor}}、{{Jref java.util.TreeSet#ceiling}}、{{Jref java.util.TreeSet#higher}} |
| 截取子范围视图 | {{Jref java.util.TreeSet#headSet}}、{{Jref java.util.TreeSet#tailSet}}、{{Jref java.util.TreeSet#subSet}} |
| 正向 / 反向遍历 | {{Jref java.util.TreeSet#iterator}}、{{Jref java.util.TreeSet#descendingIterator}}、{{Jref java.util.TreeSet#descendingSet}} |

## 示例

**自动去重并保持有序**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#class-overview -->
```java
TreeSet<String> overview = new TreeSet<>();
overview.add("pear");
overview.add("apple");
overview.add("banana");
overview.add("apple");
System.out.println("自动去重并升序 -> " + overview);
// => 自动去重并升序 -> [apple, banana, pear]
System.out.println("first -> " + overview.first() + "，last -> " + overview.last() + "，size -> " + overview.size());
// => first -> apple，last -> pear，size -> 3
System.out.println("contains(\"pear\") -> " + overview.contains("pear"));
// => contains("pear") -> true
```
<!-- /doctest -->

{{Members java.util.TreeSet}}

## 版本兼容性

{{Compat java.util.TreeSet}}

{{MemberCompat java.util.TreeSet}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [TreeMap](../TreeMap/index.md) —— `TreeSet` 底层的映射实现
- [`java.util.NavigableSet`](../../lang/index.md) —— 导航集合接口
