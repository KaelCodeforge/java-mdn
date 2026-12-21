---
title: TreeMap
compat: java.util.TreeMap
---

# TreeMap

**`TreeMap`** 是基于红黑树的 `NavigableMap` 实现：键始终有序，可按自然顺序或自定义比较器排序，查找、插入、删除都有对数时间复杂度，还能直接找「最接近给定键」的条目。

## 描述

这是一个基于红黑树的 [`NavigableMap`](../NavigableMap/index.md) 实现。映射按其键的**自然顺序**（`Comparable`）排序，或者在创建映射时由传入的 `Comparator` 决定排序方式，取决于使用的是哪个构造器。

```java
public class TreeMap<K, V> extends java.util.AbstractMap<K, V> implements java.util.NavigableMap<K, V>, Cloneable, java.io.Serializable
```

本实现保证 `containsKey`、`get`、`put` 和 `remove` 操作具有 **log(n)** 的时间开销。算法改编自 Cormen、Leiserson 和 Rivest 的《Introduction to Algorithms》。

正如任何有序映射一样，树映射维护的顺序（无论是否提供了显式的比较器）为了正确实现 `Map` 接口，必须与 `equals` **保持一致**（「与 equals 一致」的精确定义见 `Comparable` 或 `Comparator`）。之所以如此，是因为 `Map` 接口是按 `equals` 操作定义的，而有序映射所有键的比较都使用 `compareTo`（或 `compare`）方法，所以在这个方法看来相等的两个键，对有序映射而言就是相等的。即使排序与 `equals` 不一致，有序映射的行为仍然是良定义的，只是它不再遵守 `Map` 接口的一般约定。

**注意本实现不是同步的。** 多个线程并发访问映射，且至少一个线程在结构上修改了映射时，必须外部同步。结构修改指任何添加或删除一个或多个映射的操作；仅修改已有键关联的值不属于结构修改。通常通过同步在某个自然封装该映射的对象上来实现。如果不存在这样的对象，应该在创建时用 `Collections.synchronizedSortedMap` 包装映射，以避免意外的非同步访问：

```java
SortedMap<K, V> m = Collections.synchronizedSortedMap(new TreeMap<K, V>(...));
```

本类所有「集合视图方法」返回的集合，其迭代器都是**快速失败**的：在迭代器创建之后，如果映射以任何方式被结构修改（迭代器自身的 `remove` 方法除外），迭代器将抛出 `ConcurrentModificationException`。这样，面对并发修改，迭代器会迅速、干净地失败，而不是在未来某个不确定的时间冒任意、不确定行为的风险。

需要注意，快速失败行为不能被保证。一般来说，在存在非同步并发修改时不可能做出任何硬性保证。快速失败迭代器只是尽最大努力抛出 `ConcurrentModificationException`。因此，依赖这个异常来保证程序正确性是错误的：**快速失败行为只应用于检测 bug。**

本类及其视图的方法返回的所有 `Map.Entry` 对都表示产生它们时的映射快照，**不支持** `Entry.setValue` 方法。（不过，仍可以通过 `put` 修改关联映射中的映射关系。）

这个类是 Java Collections Framework 的成员。类型参数 `K` 是映射维护的键的类型，`V` 是映射的值的类型。

常用导航查找方法：

| 想找什么 | 键 | 键值对 |
|---|---|---|
| 小于给定键的最大键 | {{Jref java.util.TreeMap#lowerKey}} | {{Jref java.util.TreeMap#lowerEntry}} |
| 小于或等于给定键的最大键 | {{Jref java.util.TreeMap#floorKey}} | {{Jref java.util.TreeMap#floorEntry}} |
| 大于或等于给定键的最小键 | {{Jref java.util.TreeMap#ceilingKey}} | {{Jref java.util.TreeMap#ceilingEntry}} |
| 严格大于给定键的最小键 | {{Jref java.util.TreeMap#higherKey}} | {{Jref java.util.TreeMap#higherEntry}} |

## 示例

**按键排序与导航查找**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#class-basic -->
```java
TreeMap<String, Integer> scores = new TreeMap<>();
scores.put("carol", 80);
scores.put("alice", 95);
scores.put("bob", 70);
System.out.println("按 key 排序 -> " + scores);
// => 按 key 排序 -> {alice=95, bob=70, carol=80}
System.out.println("最小/最大键 -> " + scores.firstKey() + " / " + scores.lastKey());
// => 最小/最大键 -> alice / carol
System.out.println("ceilingKey(\"bob\") -> " + scores.ceilingKey("bob"));
// => ceilingKey("bob") -> bob
System.out.println("headMap(\"carol\") -> " + scores.headMap("carol"));
// => headMap("carol") -> {alice=95, bob=70}
```
<!-- /doctest -->

{{Members java.util.TreeMap}}

## 版本兼容性

{{Compat java.util.TreeMap}}

{{MemberCompat java.util.TreeMap}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`HashMap`](../HashMap/index.md) —— 不保证顺序、按哈希以常数时间查找的映射；需要有序遍历或范围查找时才选 `TreeMap`
- [`TreeSet`](../TreeSet/index.md) —— 基于同样的有序树结构实现的集合
- [`NavigableMap`](../NavigableMap/index.md) —— 本类实现的接口，定义了下界、上界与逆序视图等导航方法
- [`SortedMap`](../SortedMap/index.md) —— 本类实现的父接口，约定键的全序与范围视图
