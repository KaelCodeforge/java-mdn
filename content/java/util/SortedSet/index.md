---
title: SortedSet
compat: java.util.SortedSet
---

# SortedSet

**`SortedSet`** 是保证元素按**全序**排列的 `Set`：元素要么按自身的自然顺序比较，要么按创建集合时提供的 `Comparator` 比较，迭代器按键值升序遍历。

## 描述

`SortedSet` 是 `Set` 在有序场景下的对应物，和 `SortedMap` 互为镜像。它要求集合中的元素满足以下条件：

- 所有插入的元素都必须实现 `Comparable` 接口，或者能被指定的比较器接受；
- 所有元素必须**互相可比较**：对集合中任意两个元素 `e1`、`e2`，`e1.compareTo(e2)`（或 `comparator.compare(e1, e2)`）都不能抛出 `ClassCastException`。违反这条限制的调用会在插入元素或构造集合时抛出 `ClassCastException`。

排序所用的比较方式必须**与 `equals` 一致**，集合才能正确履行 `Set` 契约。原因在于 `Set` 用 `equals` 定义成员，而有序集合的所有比较都走 `compareTo`（或 `compare`）：被比较方法判为相等的两个元素，在有序集合看来就是同一个元素。即使顺序与 `equals` 不一致，有序集合的行为依然是明确定义的，只是不再遵守 `Set` 接口的一般契约。

所有通用的有序集合实现类都应当提供四个「标准」构造器：

1. 无参构造器，创建按元素自然顺序排序的空集合；
2. 接收一个 `Comparator` 的构造器，创建按指定比较器排序的空集合；
3. 接收一个 `Collection` 的构造器，复制其中的元素并按自然顺序排序；
4. 接收一个 `SortedSet` 的构造器，复制其中的元素并沿用其排序方式。

接口本身不能声明构造器，所以这只是约定，无法强制。

本接口有多个方法返回**限定范围**的子集视图，范围都是**半开**的：包含低端点，不包含高端点。需要闭区间时，如果元素类型能算出给定值的后继，只要把高端点换成 `successor(highEndpoint)` 即可。例如，对字符串有序集合 `s`，下面这一行得到从 `low` 到 `high` 两端都包含的子集：

```java
SortedSet<String> sub = s.subSet(low, high + "\0");
```

类似地，下面这一行得到两端都不包含的开区间：

```java
SortedSet<String> sub = s.subSet(low + "\0", high);
```

与其他集合接口一样，`SortedSet` 的具体实现决定元素的存储方式；常用的实现是 [`TreeSet`](../../TreeSet/index.md)，它基于红黑树，绝大多数操作是 O(log n)。

{{Members java.util.SortedSet}}

## 示例

用 `TreeSet` 观察自然排序、首尾元素和范围视图：

<!-- doctest java/util/SortedSet/SortedSetJob081.java#class-overview -->
```java
SortedSet<String> names = new TreeSet<>(Arrays.asList("carol", "alice", "bob"));
System.out.println("TreeSet 自然排序 -> " + names);
// => TreeSet 自然排序 -> [alice, bob, carol]
System.out.println("first() -> " + names.first() + "，last() -> " + names.last());
// => first() -> alice，last() -> carol
System.out.println("headSet(\"bob\") -> " + names.headSet("bob"));
// => headSet("bob") -> [alice]
System.out.println("tailSet(\"bob\") -> " + names.tailSet("bob"));
// => tailSet("bob") -> [bob, carol]
System.out.println("subSet(\"alice\", \"carol\") -> " + names.subSet("alice", "carol"));
// => subSet("alice", "carol") -> [alice, bob]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SortedSet}}

{{MemberCompat java.util.SortedSet}}

## 参见

- [`TreeSet`](../../TreeSet/index.md) —— 基于红黑树的通用实现
- [`SortedMap`](../../SortedMap/index.md) —— 接口的映射版对应物
- [`NavigableSet`](../../NavigableSet/index.md) —— 在有序集合上增加导航查找
- [`java.util`](../index.md) —— 本包全部类型
