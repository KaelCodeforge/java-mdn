---
title: SortedMap
compat: java.util.SortedMap
---

# SortedMap

**`SortedMap`** 是进一步为其键提供**全序**的 `Map`：键按自然顺序或创建时提供的 `Comparator` 排列，并能按范围切出子图。

## 描述

`SortedMap` 是一个对其键保持全序的映射。排序依据是键的自然顺序（实现 `Comparable`），或者通常在创建有序映射时提供的 `Comparator`。遍历有序映射的集合视图（`entrySet`、`keySet` 和 `values` 返回的视图）时，迭代顺序就体现这种排序。接口还提供了若干利用排序的额外操作。它是 `SortedSet` 在映射上的对应物。

```java
public interface SortedMap<K, V> extends java.util.Map<K, V>
```

### 键的比较约束

插入到有序映射中的所有键都必须实现 `Comparable` 接口（或被指定的比较器接受）。此外，这些键必须**彼此可比较**：对于映射中的任意两个键 `k1` 和 `k2`，`k1.compareTo(k2)`（或 `comparator.compare(k1, k2)`）都不能抛出 `ClassCastException`。违反这一限制时，引发问题的方法或构造器调用就会抛出 `ClassCastException`。

有序映射维护的顺序（无论是否提供了显式比较器）为了正确实现 `Map` 接口，都必须**与 `equals` 一致**（`Comparable` 或 `Comparator` 接口给出了「与 equals 一致」的精确定义）。原因在于 `Map` 接口是按 `equals` 操作定义的，而有序映射比较所有键时使用 `compareTo`（或 `compare`），所以在这个方法看来相等的两个键，对有序映射来说就是相等的。即使排序与 `equals` 不一致，树映射的行为仍然是良定义的，只是它不再遵守 `Map` 接口的一般约定。

### 标准构造器

所有通用有序映射实现类都应提供四个「标准」构造器。接口无法规定必须存在的构造器，因此这只是一条建议：

1. 无参构造器：创建一个空的有序映射，按键的自然顺序排序。
2. 只接收一个 `Comparator` 参数的构造器：创建一个空的有序映射，按指定比较器排序。
3. 只接收一个 `Map` 参数的构造器：创建一个具有与参数相同键值映射的新映射，按键的自然顺序排序。
4. 只接收一个 `SortedMap` 参数的构造器：创建一个具有与输入有序映射相同的键值映射和排序方式的新有序映射。

### 范围视图是半开区间

几个方法返回键范围受限的子映射。这些范围都是**半开**的：包含低端点，不包含高端点（在适用的地方）。如果需要**闭区间**（两端都包含），并且键类型可以计算给定键的后继，只需把子范围请求为从 `lowEndpoint` 到 `successor(highEndpoint)`。例如，假设 `m` 是键为字符串的映射，下面的写法可以得到包含 `m` 中键介于 `low` 与 `high`（含两端）的所有映射条目的视图：

```java
SortedMap<String, V> sub = m.subMap(low, high + "\0");
```

类似的技术也可以生成**开区间**（两端都不包含）。下面的写法得到包含 `m` 中键严格介于 `low` 与 `high` 之间的所有映射条目的视图：

```java
SortedMap<String, V> sub = m.subMap(low + "\0", high);
```

### 类型参数与成员速览

- `K`：此映射维护的键的类型。
- `V`：映射值的类型。

| 想做的事 | 方法 |
|---|---|
| 查看排序依据 | {{Jref java.util.SortedMap#comparator}} |
| 按范围取子映射 | {{Jref java.util.SortedMap#subMap}}、{{Jref java.util.SortedMap#headMap}}、{{Jref java.util.SortedMap#tailMap}} |
| 取首尾键 | {{Jref java.util.SortedMap#firstKey}}、{{Jref java.util.SortedMap#lastKey}} |
| 遍历有序视图 | {{Jref java.util.SortedMap#keySet}}、{{Jref java.util.SortedMap#values}}、{{Jref java.util.SortedMap#entrySet}} |

本接口是 Java Collections Framework 的成员。常见的通用实现是 [`TreeMap`](../TreeMap/index.md)。

## 示例

**按键排序的映射与范围视图**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#class-overview -->
```java
SortedMap<String, Integer> overview = new TreeMap<>();
overview.put("carol", 80);
overview.put("alice", 95);
overview.put("bob", 70);
System.out.println("按 key 自然排序 -> " + overview);
// => 按 key 自然排序 -> {alice=95, bob=70, carol=80}
System.out.println("firstKey / lastKey -> " + overview.firstKey() + " / " + overview.lastKey());
// => firstKey / lastKey -> alice / carol
```
<!-- /doctest -->

`TreeMap` 不按插入顺序保存条目，而是按键的自然顺序排列，因此 `firstKey` / `lastKey` 总是最小键和最大键。

{{Members java.util.SortedMap}}

## 版本兼容性

{{Compat java.util.SortedMap}}

{{MemberCompat java.util.SortedMap}}

## 参见

- [`java.util`](../index.md) ：本包全部类型
- [`TreeMap`](../TreeMap/index.md) ：基于红黑树的通用 `SortedMap` 实现
- [`NavigableMap`](../NavigableMap/index.md) ：扩展了 `SortedMap`，增加上下界查找与逆序视图
- [`SortedSet`](../SortedSet/index.md) ：接口在集合上的对应物
- [`Comparator`](../Comparator/index.md) ：创建有序映射时可指定的自定义排序依据
- [`Comparable`](../../lang/Comparable/index.md) ：键的自然顺序来源
