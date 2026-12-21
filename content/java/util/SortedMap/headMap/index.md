---
title: headMap()
compat: java.util.SortedMap#headMap
---

# headMap()

```java
public abstract SortedMap<K, V> headMap(K toKey)
```

## 描述

`SortedMap` 的 **`headMap(K toKey)`** 返回本映射中键**严格小于** `toKey` 的部分的视图。

## 参数

<dl class="api-list">
<dt><code>toKey</code></dt>
<dd>返回映射中键的高端点（不包含），即视图只包含严格小于它的键。</dd>
</dl>

## 返回值

返回一个 `SortedMap<K, V>` 视图，包含本映射中键严格小于 `toKey` 的部分。返回的映射由本映射**支撑**，不是拷贝：在返回映射中的修改会反映到本映射中，反之亦然。它支持本映射支持的所有可选映射操作；但向其中插入范围之外的键时，会抛出 `IllegalArgumentException`。范围是半开的，不包含 `toKey`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `toKey` 与本映射的比较器不兼容（或映射没有比较器而 `toKey` 未实现 `Comparable`）。实现类可以（但不强制）在 `toKey` 无法与映射中现有键比较时抛出 | `ClassCastException` |
| `toKey` 为 `null` 且本映射不允许 `null` 键 | `NullPointerException` |
| 本映射本身已有受限范围，而 `toKey` 落在该范围之外 | `IllegalArgumentException` |

## 示例

**严格小于 toKey 的条目**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#headMap-basic -->
```java
SortedMap<String, Integer> headScores = new TreeMap<>();
headScores.put("carol", 80);
headScores.put("alice", 95);
headScores.put("bob", 70);
headScores.put("dave", 60);
System.out.println("headMap(\"carol\") -> " + headScores.headMap("carol"));
// => headMap("carol") -> {alice=95, bob=70}
System.out.println("不含上界 carol -> " + headScores.headMap("carol").containsKey("carol"));
// => 不含上界 carol -> false
```
<!-- /doctest -->

**视图与原映射双向反映，越界插入被拒绝**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#headMap-backed -->
```java
SortedMap<String, Integer> headSource = new TreeMap<>();
headSource.put("alice", 95);
headSource.put("bob", 70);
headSource.put("carol", 80);
SortedMap<String, Integer> head = headSource.headMap("carol");
head.put("bob", 75);
System.out.println("改视图反映回原 map -> " + headSource);
// => 改视图反映回原 map -> {alice=95, bob=75, carol=80}
headSource.put("aaron", 50);
System.out.println("改原 map 反映到视图 -> " + head);
// => 改原 map 反映到视图 -> {aaron=50, alice=95, bob=75}
try {
    head.put("dave", 60);
} catch (IllegalArgumentException e) {
    System.out.println("向视图插入范围外的 key 抛 -> " + e.getClass().getSimpleName());
// => 向视图插入范围外的 key 抛 -> IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SortedMap#headMap}}

## 参见

- {{Jref java.util.SortedMap#tailMap}} ：键大于或等于下界的视图
- {{Jref java.util.SortedMap#subMap}} ：两端都可指定的范围视图
- [`SortedMap`](../index.md) ：这个类型的全部成员
