---
title: NavigableSet
compat: java.util.NavigableSet
---

# NavigableSet

**`NavigableSet`** 是在 `SortedSet` 之上增加导航方法的接口：给定搜索目标，返回小于、小于或等于、大于或等于、大于目标的最接近元素。

```java
public interface NavigableSet<E> extends java.util.SortedSet<E>
```

## 描述

`NavigableSet` 是对 `SortedSet` 的扩展。{{Jref java.util.NavigableSet#lower}}、{{Jref java.util.NavigableSet#floor}}、{{Jref java.util.NavigableSet#ceiling}} 和 {{Jref java.util.NavigableSet#higher}} 分别返回与「严格小于、小于或等于、大于或等于、严格大于」给定元素对应的元素；不存在这样的元素时返回 `null`。

`NavigableSet` 可以按升序或降序访问和遍历。{{Jref java.util.NavigableSet#descendingSet}} 返回一个「所有关系方法和方向方法的意义都被反转」的视图；升序操作和升序视图的性能通常比降序更好。本接口还定义了 {{Jref java.util.NavigableSet#pollFirst}} 和 {{Jref java.util.NavigableSet#pollLast}}，用于返回并移除最小和最大的元素（如果存在），否则返回 `null`。

| 想找什么 | 方法 |
|---|---|
| 严格小于目标的最大元素 | {{Jref java.util.NavigableSet#lower}} |
| 小于或等于目标的最大元素 | {{Jref java.util.NavigableSet#floor}} |
| 大于或等于目标的最小元素 | {{Jref java.util.NavigableSet#ceiling}} |
| 严格大于目标的最小元素 | {{Jref java.util.NavigableSet#higher}} |
| 取出并移除最小 / 最大元素 | {{Jref java.util.NavigableSet#pollFirst}} / {{Jref java.util.NavigableSet#pollLast}} |

{{Jref java.util.NavigableSet#subSet}}、{{Jref java.util.NavigableSet#headSet}} 和 {{Jref java.util.NavigableSet#tailSet}} 与 `SortedSet` 中的同名方法不同：它们多了描述上下界是包含还是排除的参数（双参数、单参数重载则保持了 `SortedSet` 原有的包含/排除约定）。任何 `NavigableSet` 的子集都必须实现 `NavigableSet` 接口。

### 关于 `null` 元素

在允许 `null` 元素的实现里，导航方法的返回值可能产生歧义：返回 `null` 究竟表示「没有这样的元素」还是「找到的元素就是 `null`」？这种情况可以用 `contains(null)` 来区分。为了避免这类问题，建议实现类**不要**允许插入 `null` 元素。注意，由 `Comparable` 元素组成的排序集合天然不允许 `null`。

### 与 `SortedSet` 的兼容

{{Jref java.util.NavigableSet#subSet}}、{{Jref java.util.NavigableSet#headSet}} 和 {{Jref java.util.NavigableSet#tailSet}} 的单参数/双参数重载被规定返回 `SortedSet`，是为了让已有的 `SortedSet` 实现能够兼容地改造成 `NavigableSet`；但建议本接口的扩展与实现覆盖这些方法，使其返回 `NavigableSet`。

本接口是 Java Collections Framework 的成员。类型参数 `E` 是本集合所维护元素的类型。

## 示例

**导航查找、逆序视图与范围视图**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#class-overview -->
```java
NavigableSet<Integer> scores = new TreeSet<>(Arrays.asList(55, 70, 85, 92));
System.out.println("scores -> " + scores);
// => scores -> [55, 70, 85, 92]
System.out.println("ceiling(75) -> " + scores.ceiling(75) + "，floor(75) -> " + scores.floor(75));
// => ceiling(75) -> 85，floor(75) -> 70
System.out.println("higher(85) -> " + scores.higher(85) + "，lower(85) -> " + scores.lower(85));
// => higher(85) -> 92，lower(85) -> 70
System.out.println("descendingSet() -> " + scores.descendingSet());
// => descendingSet() -> [92, 85, 70, 55]
System.out.println("headSet(85) -> " + scores.headSet(85) + "，tailSet(85) -> " + scores.tailSet(85));
// => headSet(85) -> [55, 70]，tailSet(85) -> [85, 92]
System.out.println("pollFirst() -> " + scores.pollFirst() + "，pollLast() -> " + scores.pollLast());
// => pollFirst() -> 55，pollLast() -> 92
System.out.println("剩余 -> " + scores);
// => 剩余 -> [70, 85]
```
<!-- /doctest -->

{{Members java.util.NavigableSet}}

## 版本兼容性

{{Compat java.util.NavigableSet}}

{{MemberCompat java.util.NavigableSet}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [SortedSet](../SortedSet/index.md) —— 本接口的父接口，提供有序集合的基本约定
- [TreeSet](../TreeSet/index.md) —— 常用的 `NavigableSet` 实现
- [NavigableMap](../NavigableMap/index.md) —— 对应的映射接口
