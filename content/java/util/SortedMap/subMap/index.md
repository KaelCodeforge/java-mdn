---
title: subMap()
compat: java.util.SortedMap#subMap
---

# subMap()

```java
public abstract SortedMap<K, V> subMap(K fromKey, K toKey)
```

## 描述

`SortedMap` 的 **`subMap(K fromKey, K toKey)`** 返回本映射中键介于 `fromKey`（包含）到 `toKey`（不包含）之间的部分的视图；两个端点相等时返回空映射。

视图支持本映射支持的所有可选映射操作；向其中插入范围之外的键时会抛出 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>fromKey</code></dt>
<dd>返回映射中键的低端点（包含）。</dd>
<dt><code>toKey</code></dt>
<dd>返回映射中键的高端点（不包含）。</dd>
</dl>

## 返回值

返回一个 `SortedMap<K, V>` 视图，包含本映射中键从 `fromKey`（包含）到 `toKey`（不包含）的部分。若 `fromKey` 与 `toKey` 相等，返回的映射为空。视图由本映射**支撑**，不是拷贝：在返回映射中的修改会反映到本映射中，反之亦然。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromKey` 与 `toKey` 无法使用本映射的比较器（或没有比较器时的自然顺序）相互比较。实现类可以（但不强制）在任一端点无法与映射中现有键比较时抛出 | `ClassCastException` |
| `fromKey` 或 `toKey` 为 `null` 且本映射不允许 `null` 键 | `NullPointerException` |
| `fromKey` 大于 `toKey`；或本映射本身已有受限范围，而 `fromKey` 或 `toKey` 落在该范围之外 | `IllegalArgumentException` |

## 示例

**半开区间：包含 fromKey，不包含 toKey**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#subMap-basic -->
```java
SortedMap<String, Integer> subScores = new TreeMap<>();
subScores.put("alice", 95);
subScores.put("bob", 70);
subScores.put("carol", 80);
subScores.put("dave", 60);
System.out.println("subMap(\"bob\", \"dave\") -> " + subScores.subMap("bob", "dave"));
// => subMap("bob", "dave") -> {bob=70, carol=80}
System.out.println("两端相等得到空视图 -> " + subScores.subMap("bob", "bob"));
// => 两端相等得到空视图 -> {}
```
<!-- /doctest -->

**非法范围与越界插入**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#subMap-exception -->
```java
SortedMap<String, Integer> subSource = new TreeMap<>();
subSource.put("alice", 95);
subSource.put("bob", 70);
try {
    subSource.subMap("carol", "alice");
} catch (IllegalArgumentException e) {
    System.out.println("fromKey > toKey 抛 -> " + e.getClass().getSimpleName());
// => fromKey > toKey 抛 -> IllegalArgumentException
}
SortedMap<String, Integer> sub = subSource.subMap("bob", "carol");
try {
    sub.put("dave", 60);
} catch (IllegalArgumentException e) {
    System.out.println("插入范围外的 key 抛 -> " + e.getClass().getSimpleName());
// => 插入范围外的 key 抛 -> IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SortedMap#subMap}}

## 参见

- {{Jref java.util.SortedMap#headMap}} ：只指定高端点的视图
- {{Jref java.util.SortedMap#tailMap}} ：只指定低端点的视图
- [`SortedMap`](../index.md) ：这个类型的全部成员
