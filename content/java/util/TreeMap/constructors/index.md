---
title: TreeMap(...)
compat: java.util.TreeMap#constructors
---

# TreeMap(...)

```java
public TreeMap()
public TreeMap(java.util.Comparator<? super K> comparator)
public TreeMap(java.util.Map<? extends K, ? extends V> map)
public TreeMap(java.util.SortedMap<K, ? extends V> map)
```

## 描述

`TreeMap` 的四个构造器：前两个创建空映射，分别按 key 的自然顺序或给定比较器排序；后两个从已有映射复制条目，其中 `SortedMap` 版本还会沿用原映射的排序方式。

- **`TreeMap()`**：构造一个空树映射，按 key 的自然顺序排序。插入的所有 key 都必须实现 `Comparable` 且彼此可比较，否则对应的 `put` 调用会抛 `ClassCastException`。
- **`TreeMap(Comparator)`**：构造一个空树映射，按给定比较器排序。插入的所有 key 在给定比较器下必须彼此可比较；`comparator` 为 `null` 时退回 key 的自然顺序。
- **`TreeMap(Map)`**：构造一个包含给定映射全部条目的树映射，按 key 的自然顺序排序；key 必须实现 `Comparable` 且彼此可比较，运行时间为 n*log(n)。
- **`TreeMap(SortedMap)`**：构造一个包含给定有序映射全部条目、并沿用其排序（及比较器）的树映射，运行时间为线性时间。

## 参数

<dl class="api-list">
<dt><code>comparator</code></dt>
<dd>用来给这个映射排序的比较器；为 <code>null</code> 时使用 key 的自然顺序（仅 <code>TreeMap(Comparator)</code> 有该参数）。</dd>
<dt><code>map</code></dt>
<dd>要复制其条目的源映射；<code>SortedMap</code> 重载同时沿用源映射的比较器。源映射不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `TreeMap(Map)` 中源映射的 key 未实现 `Comparable`，或彼此不可比较 | `ClassCastException` |
| 传给 `TreeMap(Map)` 或 `TreeMap(SortedMap)` 的源映射为 `null` | `NullPointerException` |

## 示例

**自然顺序构造**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#constructors-natural -->
```java
TreeMap<String, Integer> natural = new TreeMap<>();
natural.put("banana", 2);
natural.put("apple", 1);
natural.put("cherry", 3);
System.out.println("自然顺序: " + natural);
// => 自然顺序: {apple=1, banana=2, cherry=3}
```
<!-- /doctest -->

**传入比较器**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#constructors-comparator -->
```java
TreeMap<String, Integer> byLength = new TreeMap<>(Comparator.comparingInt(String::length));
byLength.put("ccc", 3);
byLength.put("a", 1);
byLength.put("bb", 2);
System.out.println("按长度排序: " + byLength);
// => 按长度排序: {a=1, bb=2, ccc=3}
System.out.println("comparator() 非 null -> " + (byLength.comparator() != null));
// => comparator() 非 null -> true
```
<!-- /doctest -->

**从 Map 复制条目**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#constructors-map -->
```java
Map<String, Integer> source = new HashMap<>();
source.put("b", 2);
source.put("a", 1);
source.put("c", 3);
TreeMap<String, Integer> fromMap = new TreeMap<>(source);
System.out.println("从 Map 构造: " + fromMap);
// => 从 Map 构造: {a=1, b=2, c=3}
try {
    new TreeMap<String, Integer>((Map<String, Integer>) null);
} catch (NullPointerException e) {
    System.out.println("源 Map 为 null -> " + e.getClass().getSimpleName());
// => 源 Map 为 null -> NullPointerException
}
Map<Object, String> notComparable = new HashMap<>();
notComparable.put(Integer.valueOf(1), "number");
notComparable.put("two", "string");
try {
    new TreeMap<Object, String>(notComparable);
} catch (ClassCastException e) {
    System.out.println("键彼此不可比较 -> " + e.getClass().getSimpleName());
// => 键彼此不可比较 -> ClassCastException
}
```
<!-- /doctest -->

**从 SortedMap 复制并沿用比较器**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#constructors-sortedmap -->
```java
TreeMap<String, Integer> desc = new TreeMap<>(Collections.reverseOrder());
desc.put("a", 1);
desc.put("c", 3);
desc.put("b", 2);
TreeMap<String, Integer> copy = new TreeMap<>(desc);
System.out.println("保留原有序表的顺序: " + copy);
// => 保留原有序表的顺序: {c=3, b=2, a=1}
System.out.println("沿用同一个比较器 -> " + (copy.comparator() == desc.comparator()));
// => 沿用同一个比较器 -> true
try {
    new TreeMap<String, Integer>((SortedMap<String, Integer>) null);
} catch (NullPointerException e) {
    System.out.println("源 SortedMap 为 null -> " + e.getClass().getSimpleName());
// => 源 SortedMap 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#TreeMap, java.util.TreeMap#TreeMap-Comparator, java.util.TreeMap#TreeMap-MapextendsK-extendsV, java.util.TreeMap#TreeMap-SortedMapK-extendsV}}

## 参见

- {{Jref java.util.TreeMap#comparator}} —— 查看当前映射使用的比较器
- {{Jref java.util.TreeMap#put}} —— 向构造好的映射插入条目
- [`TreeMap`](../index.md) —— 这个类型的全部成员
