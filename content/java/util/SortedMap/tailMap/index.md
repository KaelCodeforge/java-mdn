---
title: tailMap()
compat: java.util.SortedMap#tailMap
---

# tailMap()

```java
public abstract SortedMap<K, V> tailMap(K fromKey)
```

## 描述

`SortedMap` 的 **`tailMap(K fromKey)`** 返回本映射中键**大于或等于** `fromKey` 的部分的视图。

视图支持本映射支持的所有可选映射操作；向其中插入范围之外的键时会抛出 `IllegalArgumentException`。与 `headMap` 相反，这里的下界 `fromKey` 是**包含**在视图内的。

## 参数

<dl class="api-list">
<dt><code>fromKey</code></dt>
<dd>返回映射中键的低端点（包含）。</dd>
</dl>

## 返回值

返回一个 `SortedMap<K, V>` 视图，包含本映射中键大于或等于 `fromKey` 的部分。视图由本映射**支撑**，不是拷贝：在返回映射中的修改会反映到本映射中，反之亦然。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromKey` 与本映射的比较器不兼容（或映射没有比较器而 `fromKey` 未实现 `Comparable`）。实现类可以（但不强制）在 `fromKey` 无法与映射中现有键比较时抛出 | `ClassCastException` |
| `fromKey` 为 `null` 且本映射不允许 `null` 键 | `NullPointerException` |
| 本映射本身已有受限范围，而 `fromKey` 落在该范围之外 | `IllegalArgumentException` |

## 示例

**大于或等于 fromKey 的条目**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#tailMap-basic -->
```java
SortedMap<String, Integer> tailScores = new TreeMap<>();
tailScores.put("alice", 95);
tailScores.put("bob", 70);
tailScores.put("carol", 80);
System.out.println("tailMap(\"bob\") -> " + tailScores.tailMap("bob"));
// => tailMap("bob") -> {bob=70, carol=80}
System.out.println("包含下界 bob -> " + tailScores.tailMap("bob").containsKey("bob"));
// => 包含下界 bob -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SortedMap#tailMap}}

## 参见

- {{Jref java.util.SortedMap#headMap}} ：键严格小于上界的视图
- {{Jref java.util.SortedMap#subMap}} ：两端都可指定的范围视图
- [`SortedMap`](../index.md) ：这个类型的全部成员
