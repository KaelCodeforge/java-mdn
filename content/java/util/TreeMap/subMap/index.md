---
title: subMap()
compat: java.util.TreeMap#subMap
---

# subMap()

```java
public SortedMap<K, V> subMap(K fromKey, K toKey)
public NavigableMap<K, V> subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive)
```

## 描述

`TreeMap` 的 **`subMap`** 返回键落在某个区间内的**视图**，不是独立副本：

- `subMap(K fromKey, K toKey)`：返回键范围 `[fromKey, toKey)` 的 `SortedMap` 视图，等价于 `subMap(fromKey, true, toKey, false)`。
- `subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive)`：返回 `NavigableMap` 视图，两个端点是否包含分别由布尔参数控制。视图由原 map 支撑，在任一方的修改都会反映到另一方；视图支持当前 map 支持的所有可选操作。往视图里插入范围之外的键，或在视图上再切出端点落在范围之外的子视图，都会抛 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>fromKey</code></dt>
<dd>范围的下界键。</dd>
<dt><code>toKey</code></dt>
<dd>范围的上界键。</dd>
<dt><code>fromInclusive</code></dt>
<dd>为 <code>true</code> 时下界 <code>fromKey</code> 包含在视图内；为 <code>false</code> 时排除。</dd>
<dt><code>toInclusive</code></dt>
<dd>为 <code>true</code> 时上界 <code>toKey</code> 包含在视图内；为 <code>false</code> 时排除。</dd>
</dl>

## 返回值

返回类型是 `SortedMap<K, V>`（两参重载）或 `NavigableMap<K, V>`（四参重载）：键值位于指定范围内的视图。

- 两参重载含下界、不含上界；四参重载的包含关系由 `fromInclusive`、`toInclusive` 决定。
- 若 `fromKey` 与 `toKey` 相等，只有两个端点都包含时视图才包含这一个键，否则为空。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromKey` 大于 `toKey` | `IllegalArgumentException` |
| `fromKey` 或 `toKey` 为 `null`，且 map 使用自然排序或其 `Comparator` 不允许 `null` 键 | `NullPointerException` |
| 端点类型无法按 map 的比较规则比较 | `ClassCastException` |
| 向视图插入范围外的键，或构造范围外的子视图 | `IllegalArgumentException` |

## 示例

两参重载的含头不含尾与双向视图：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#subMap-basic -->
```java
TreeMap<Integer, String> subMapBasic = new TreeMap<Integer, String>();
for (int i = 1; i <= 5; i++) {
    subMapBasic.put(i, "v" + i);
}
SortedMap<Integer, String> sub23 = subMapBasic.subMap(2, 4);
System.out.println("subMap(2, 4) 含头不含尾 -> " + sub23);
// => subMap(2, 4) 含头不含尾 -> {2=v2, 3=v3}
System.out.println("subMap 是视图，原 map 加了 3 也看得到 -> " + sub23.containsKey(3));
// => subMap 是视图，原 map 加了 3 也看得到 -> true
sub23.put(3, "changed");
System.out.println("改视图也改回原 map -> " + subMapBasic);
// => 改视图也改回原 map -> {1=v1, 2=v2, 3=changed, 4=v4, 5=v5}
```
<!-- /doctest -->

四参重载控制端点开闭：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#subMap-inclusive -->
```java
TreeMap<Integer, String> subMapInc = new TreeMap<Integer, String>();
for (int i = 1; i <= 5; i++) {
    subMapInc.put(i, "v" + i);
}
System.out.println("subMap(2, false, 4, true) -> " + subMapInc.subMap(2, false, 4, true));
// => subMap(2, false, 4, true) -> {3=v3, 4=v4}
System.out.println("subMap(2, true, 4, true) -> " + subMapInc.subMap(2, true, 4, true));
// => subMap(2, true, 4, true) -> {2=v2, 3=v3, 4=v4}
System.out.println("端点相等且都包含 -> " + subMapInc.subMap(3, true, 3, true));
// => 端点相等且都包含 -> {3=v3}
System.out.println("端点相等但左开 -> " + subMapInc.subMap(3, false, 3, true));
// => 端点相等但左开 -> {}
```
<!-- /doctest -->

非法范围、`null`、类型不兼容与越界写入：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#subMap-exception -->
```java
TreeMap<Integer, String> subMapEx = new TreeMap<Integer, String>();
for (int i = 1; i <= 5; i++) {
    subMapEx.put(i, "v" + i);
}
try {
    subMapEx.subMap(4, 2);
} catch (IllegalArgumentException ex) {
    System.out.println("fromKey > toKey -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => fromKey > toKey -> java.lang.IllegalArgumentException - fromKey > toKey
}
try {
    subMapEx.subMap(null, 2);
} catch (NullPointerException ex) {
    System.out.println("自然排序传 null 端点 -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 自然排序传 null 端点 -> java.lang.NullPointerException - null
}
try {
    ((TreeMap) subMapEx).subMap(Integer.valueOf(1), "x");
} catch (ClassCastException ex) {
    System.out.println("端点类型不可比较 -> " + ex.getClass().getName());
// => 端点类型不可比较 -> java.lang.ClassCastException
}
NavigableMap<Integer, String> restricted = subMapEx.subMap(2, true, 4, true);
try {
    restricted.put(5, "v5");
} catch (IllegalArgumentException ex) {
    System.out.println("往视图里放范围外的 key -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 往视图里放范围外的 key -> java.lang.IllegalArgumentException - key out of range
}
try {
    restricted.subMap(3, true, 5, true);
} catch (IllegalArgumentException ex) {
    System.out.println("在视图上再切出范围外子视图 -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 在视图上再切出范围外子视图 -> java.lang.IllegalArgumentException - toKey out of range
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#subMap-T-T, java.util.TreeMap#subMap-T-boolean-T-boolean}}

## 参见

- {{Jref java.util.TreeMap#tailMap}}：只限定下界的视图
- {{Jref java.util.TreeMap#headMap}}：只限定上界的视图
- {{Jref java.util.TreeMap#descendingMap}}：反序视图
- {{Jref java.util.TreeMap#comparator}}：决定端点比较规则的比较器
- [`TreeMap`](../index.md)：这个类型的全部成员
