---
title: NavigableMap
compat: java.util.NavigableMap
---

# NavigableMap

**`NavigableMap`** 是在 `SortedMap` 之上增加导航方法的接口：给定一个搜索目标，返回最接近的键或键值对。

```java
public interface NavigableMap<K, V> extends java.util.SortedMap<K, V>
```

## 描述

`NavigableMap` 是对 `SortedMap` 的扩展。`lowerEntry`、`floorEntry`、`ceilingEntry` 和 `higherEntry` 分别返回与「严格小于、小于或等于、大于或等于、严格大于」给定键的键关联的 `Map.Entry` 对象；不存在这样的键时返回 `null`。类似地，`lowerKey`、`floorKey`、`ceilingKey` 和 `higherKey` 只返回对应的键。所有这些方法都是为**定位**而设计，不是用来遍历条目的。

| 想找什么 | 找键 | 找键值对 |
|---|---|---|
| 严格小于给定键的最大键 | {{Jref java.util.NavigableMap#lowerKey}} | {{Jref java.util.NavigableMap#lowerEntry}} |
| 小于或等于给定键的最大键 | {{Jref java.util.NavigableMap#floorKey}} | {{Jref java.util.NavigableMap#floorEntry}} |
| 大于或等于给定键的最小键 | {{Jref java.util.NavigableMap#ceilingKey}} | {{Jref java.util.NavigableMap#ceilingEntry}} |
| 严格大于给定键的最小键 | {{Jref java.util.NavigableMap#higherKey}} | {{Jref java.util.NavigableMap#higherEntry}} |

`NavigableMap` 可以按升序或降序访问和遍历。{{Jref java.util.NavigableMap#descendingMap}} 返回一个「所有关系方法和方向方法的意义都被反转」的视图。升序操作和升序视图的性能通常比降序更好。`subMap`、`headMap` 和 `tailMap` 与 `SortedMap` 中的同名方法不同：它们多了描述上下界是包含还是排除的参数。任何 `NavigableMap` 的子映射（submap）都必须实现 `NavigableMap` 接口。

这个接口还定义了 {{Jref java.util.NavigableMap#firstEntry}}、{{Jref java.util.NavigableMap#pollFirstEntry}}、{{Jref java.util.NavigableMap#lastEntry}} 和 {{Jref java.util.NavigableMap#pollLastEntry}}，用于返回并/或移除最小和最大的映射（如果存在），否则返回 `null`。

返回条目的方法，其实现应当返回表示「产生那一刻映射快照」的 `Map.Entry` 对，因此通常**不支持**可选的 `Entry.setValue` 方法。不过，仍然可以通过 `put` 修改关联 map 中的映射。

`subMap(K, K)`、`headMap(K)` 和 `tailMap(K)` 被规定返回 `SortedMap`，是为了让已有的 `SortedMap` 实现能够兼容地改造成 `NavigableMap`；但建议本接口的扩展与实现覆盖这些方法，使其返回 `NavigableMap`。类似地，`keySet()` 也可以被覆盖为返回 `NavigableSet`。

本接口是 Java Collections Framework 的成员。类型参数 `K` 是此 map 维护的键的类型，`V` 是映射值的类型。

## 示例

**导航查找、逆序视图与范围视图**

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#ceilingEntry -->
```java
NavigableMap<Integer, String> mapCeilingEntry = sample();
System.out.println("ceilingEntry(25) -> " + mapCeilingEntry.ceilingEntry(25));
// => ceilingEntry(25) -> 30=c
System.out.println("ceilingEntry(30) -> " + mapCeilingEntry.ceilingEntry(30));
// => ceilingEntry(30) -> 30=c
System.out.println("ceilingEntry(50) -> " + mapCeilingEntry.ceilingEntry(50));
// => ceilingEntry(50) -> null
```
<!-- /doctest -->

**首尾条目与 `poll`**

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#pollFirstEntry -->
```java
NavigableMap<Integer, String> mapPollFirst = sample();
System.out.println("pollFirstEntry() -> " + mapPollFirst.pollFirstEntry());
// => pollFirstEntry() -> 10=a
System.out.println("poll 之后的 map -> " + mapPollFirst);
// => poll 之后的 map -> {20=b, 30=c, 40=d}
NavigableMap<Integer, String> emptyPollFirst = new TreeMap<>();
System.out.println("空 map 的 pollFirstEntry() -> " + emptyPollFirst.pollFirstEntry());
// => 空 map 的 pollFirstEntry() -> null
```
<!-- /doctest -->

**逆序与范围视图都由原 map 支撑**

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#descendingMap -->
```java
NavigableMap<Integer, String> mapDescending = sample();
NavigableMap<Integer, String> descending = mapDescending.descendingMap();
System.out.println("descendingMap() -> " + descending);
// => descendingMap() -> {40=d, 30=c, 20=b, 10=a}
descending.put(35, "e");
System.out.println("在逆序视图里 put(35, e) 后原 map -> " + mapDescending);
// => 在逆序视图里 put(35, e) 后原 map -> {10=a, 20=b, 30=c, 35=e, 40=d}
System.out.println("连续两次 descendingMap() -> " + mapDescending.descendingMap().descendingMap());
// => 连续两次 descendingMap() -> {10=a, 20=b, 30=c, 35=e, 40=d}
```
<!-- /doctest -->

{{Members java.util.NavigableMap}}

## 版本兼容性

{{Compat java.util.NavigableMap}}

{{MemberCompat java.util.NavigableMap}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`SortedMap`](../SortedMap/index.md) —— 本接口的父接口，约定键的全序与范围视图
- [`TreeMap`](../TreeMap/index.md) —— 基于红黑树的 `NavigableMap` 实现
- [`NavigableSet`](../NavigableSet/index.md) —— 集合版的导航接口，由 `navigableKeySet` / `descendingKeySet` 返回
- [`Map`](../Map/index.md) —— 更一般的映射接口
