---
title: tailMap()
compat: java.util.TreeMap#tailMap
---

# tailMap()

```java
public SortedMap<K, V> tailMap(K fromKey)
public NavigableMap<K, V> tailMap(K fromKey, boolean inclusive)
```

## 描述

`TreeMap` 的 **`tailMap`** 返回键大于（或大于等于）下界的**视图**，不是独立副本：

- `tailMap(K fromKey)`：返回键 `>= fromKey` 的 `SortedMap` 视图，等价于 `tailMap(fromKey, true)`。
- `tailMap(K fromKey, boolean inclusive)`：返回 `NavigableMap` 视图，`inclusive` 决定是否包含 `fromKey` 本身。视图由原 map 支撑，双方的修改互相反映；视图支持当前 map 支持的所有可选操作。往视图里插入小于下界的键，或在视图上切出下界更小的子视图，都会抛 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>fromKey</code></dt>
<dd>视图的下界键。</dd>
<dt><code>inclusive</code></dt>
<dd>为 <code>true</code> 时下界 <code>fromKey</code> 包含在视图内；为 <code>false</code> 时只包含严格大于它的键。</dd>
</dl>

## 返回值

返回类型是 `SortedMap<K, V>`（单参重载）或 `NavigableMap<K, V>`（两参重载）：键值位于下界及以上（或严格大于下界）的视图。

- 单参重载包含 `fromKey`；两参重载由 `inclusive` 决定。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromKey` 为 `null`，且 map 使用自然排序或其 `Comparator` 不允许 `null` 键 | `NullPointerException` |
| `fromKey` 无法按 map 的比较规则比较 | `ClassCastException` |
| 向视图插入范围外的键，或构造范围外的子视图 | `IllegalArgumentException` |

## 示例

默认包含下界、`inclusive` 为 `false` 时排除下界，以及视图联动：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#tailMap-basic -->
```java
TreeMap<Integer, String> tailMapBasic = new TreeMap<Integer, String>();
for (int i = 1; i <= 5; i++) {
    tailMapBasic.put(i, "v" + i);
}
SortedMap<Integer, String> tail3 = tailMapBasic.tailMap(3);
System.out.println("tailMap(3) 从 3 起且包含 3 -> " + tail3);
// => tailMap(3) 从 3 起且包含 3 -> {3=v3, 4=v4, 5=v5}
System.out.println("tailMap(3, false) 不含 3 -> " + tailMapBasic.tailMap(3, false));
// => tailMap(3, false) 不含 3 -> {4=v4, 5=v5}
tail3.remove(4);
System.out.println("从视图删掉 4 后原 map -> " + tailMapBasic);
// => 从视图删掉 4 后原 map -> {1=v1, 2=v2, 3=v3, 5=v5}
```
<!-- /doctest -->

`null` 下界、类型不兼容与越界操作：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#tailMap-exception -->
```java
TreeMap<Integer, String> tailMapEx = new TreeMap<Integer, String>();
for (int i = 1; i <= 5; i++) {
    tailMapEx.put(i, "v" + i);
}
try {
    tailMapEx.tailMap(null);
} catch (NullPointerException ex) {
    System.out.println("自然排序传 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 自然排序传 null -> java.lang.NullPointerException - null
}
try {
    ((TreeMap) tailMapEx).tailMap("x").containsKey(3);
} catch (ClassCastException ex) {
    System.out.println("不可比较的 key 类型 -> " + ex.getClass().getName());
// => 不可比较的 key 类型 -> java.lang.ClassCastException
}
NavigableMap<Integer, String> tailView = tailMapEx.tailMap(3, true);
try {
    tailView.put(2, "v2");
} catch (IllegalArgumentException ex) {
    System.out.println("往视图里放小于下界的 key -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 往视图里放小于下界的 key -> java.lang.IllegalArgumentException - key out of range
}
try {
    tailView.tailMap(2, true);
} catch (IllegalArgumentException ex) {
    System.out.println("在视图上切出更小的下界 -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 在视图上切出更小的下界 -> java.lang.IllegalArgumentException - fromKey out of range
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#tailMap-T, java.util.TreeMap#tailMap-T-boolean}}

## 参见

- {{Jref java.util.TreeMap#subMap}}：同时限定上下界的视图
- {{Jref java.util.TreeMap#headMap}}：只限定上界的视图
- {{Jref java.util.TreeMap#descendingMap}}：反序视图
- {{Jref java.util.TreeMap#firstKey}}：查看视图第一个键时的同类读取
- [`TreeMap`](../index.md)：这个类型的全部成员
