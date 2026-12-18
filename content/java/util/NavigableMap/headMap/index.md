---
title: headMap()
compat: java.util.NavigableMap#headMap
---

# headMap()

```java
public abstract SortedMap<K, V> headMap(K toKey)
public abstract NavigableMap<K, V> headMap(K toKey, boolean inclusive)
```

## 描述

`NavigableMap` 的 **`headMap`** 返回键值某上界的视图：键严格小于 `toKey`，或在 `inclusive` 为 `true` 时小于或等于 `toKey`（因此包含 `toKey`）。

- `headMap(K toKey)`：等价于 `headMap(toKey, false)`，返回类型为 `SortedMap<K, V>`。
- `headMap(K toKey, boolean inclusive)`：返回类型为 `NavigableMap<K, V>`，上界的开闭由 `inclusive` 决定。

返回的视图**由原 map 支撑**，对视图的修改会反映到原 map，反之亦然；视图支持原 map 支持的全部可选操作，但试图插入范围外的键会抛 `IllegalArgumentException`。对受限子范围再取范围时，端点越界也抛 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>toKey</code></dt>
<dd>返回视图的键上界。单参数版本把它当作<strong>不包含</strong>的上界；双参数版本由 <code>inclusive</code> 决定是否包含它。</dd>
<dt><code>inclusive</code></dt>
<dd><code>true</code> 时上界 <code>toKey</code> 本身包含在视图内；<code>false</code> 时视图只包含严格小于 <code>toKey</code> 的键。</dd>
</dl>

## 返回值

返回 map 的头部范围视图：单参数重载返回 `SortedMap<K, V>`，双参数重载返回 `NavigableMap<K, V>`，上界的开闭由 `inclusive` 决定。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `toKey` 无法与 map 的比较器兼容（或 map 无比较器且 `toKey` 未实现 `Comparable`） | `ClassCastException` |
| `toKey` 为 `null`，且该 map 不允许 `null` 键 | `NullPointerException` |
| map 本身已有受限范围，而 `toKey` 落在该范围之外 | `IllegalArgumentException` |

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#headMap -->
```java
NavigableMap<Integer, String> mapHead = sample();
System.out.println("headMap(30) -> " + mapHead.headMap(30));
// => headMap(30) -> {10=a, 20=b}
System.out.println("headMap(30, false) -> " + mapHead.headMap(30, false));
// => headMap(30, false) -> {10=a, 20=b}
System.out.println("headMap(30, true) -> " + mapHead.headMap(30, true));
// => headMap(30, true) -> {10=a, 20=b, 30=c}
System.out.println("headMap(10, false) -> " + mapHead.headMap(10, false));
// => headMap(10, false) -> {}
mapHead.headMap(30).put(5, "e");
System.out.println("通过 headMap 视图 put(5, e) 后原 map -> " + mapHead);
// => 通过 headMap 视图 put(5, e) 后原 map -> {5=e, 10=a, 20=b, 30=c, 40=d}
try {
    mapHead.headMap(30).put(30, "x");
} catch (IllegalArgumentException ex) {
    System.out.println("headMap 视图拒绝越界写入 -> " + ex.getClass().getSimpleName());
// => headMap 视图拒绝越界写入 -> IllegalArgumentException
}
try {
    mapHead.headMap(30).headMap(35);
} catch (IllegalArgumentException ex) {
    System.out.println("受限视图再取越界 headMap -> " + ex.getClass().getSimpleName());
// => 受限视图再取越界 headMap -> IllegalArgumentException
}
```
<!-- /doctest -->

`headMap(30)` 不包含 `30`，`headMap(30, true)` 才包含；视图是活的，越界写入会被拒绝。

## 版本兼容性

{{Compat java.util.NavigableMap#headMap-T, java.util.NavigableMap#headMap-T-boolean}}

## 参见

- {{Jref java.util.NavigableMap#tailMap}}：对称的尾部范围视图
- {{Jref java.util.NavigableMap#subMap}}：同时指定上下界的范围视图
- {{Jref java.util.NavigableMap#descendingMap}}：逆序视图上的 `headMap` 对应原 map 的尾部
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
