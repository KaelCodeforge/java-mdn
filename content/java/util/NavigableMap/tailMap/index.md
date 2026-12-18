---
title: tailMap()
compat: java.util.NavigableMap#tailMap
---

# tailMap()

```java
public abstract SortedMap<K, V> tailMap(K fromKey)
public abstract NavigableMap<K, V> tailMap(K fromKey, boolean inclusive)
```

## 描述

`NavigableMap` 的 **`tailMap`** 返回键值某下界的视图：键大于或等于 `fromKey`，或在 `inclusive` 为 `false` 时严格大于 `fromKey`。

- `tailMap(K fromKey)`：等价于 `tailMap(fromKey, true)`，返回类型为 `SortedMap<K, V>`。
- `tailMap(K fromKey, boolean inclusive)`：返回类型为 `NavigableMap<K, V>`，下界的开闭由 `inclusive` 决定。

返回的视图**由原 map 支撑**，对视图的修改会反映到原 map，反之亦然；视图支持原 map 支持的全部可选操作，但试图插入范围外的键会抛 `IllegalArgumentException`。对受限子范围再取范围时，端点越界也抛 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>fromKey</code></dt>
<dd>返回视图的键下界。单参数版本把它当作<strong>包含</strong>的下界；双参数版本由 <code>inclusive</code> 决定是否包含它。</dd>
<dt><code>inclusive</code></dt>
<dd><code>true</code> 时下界 <code>fromKey</code> 本身包含在视图内；<code>false</code> 时视图只包含严格大于 <code>fromKey</code> 的键。</dd>
</dl>

## 返回值

返回 map 的尾部范围视图：单参数重载返回 `SortedMap<K, V>`，双参数重载返回 `NavigableMap<K, V>`，下界的开闭由 `inclusive` 决定。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromKey` 无法与 map 的比较器兼容（或 map 无比较器且 `fromKey` 未实现 `Comparable`） | `ClassCastException` |
| `fromKey` 为 `null`，且该 map 不允许 `null` 键 | `NullPointerException` |
| map 本身已有受限范围，而 `fromKey` 落在该范围之外 | `IllegalArgumentException` |

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#tailMap -->
```java
NavigableMap<Integer, String> mapTail = sample();
System.out.println("tailMap(20) -> " + mapTail.tailMap(20));
// => tailMap(20) -> {20=b, 30=c, 40=d}
System.out.println("tailMap(20, true) -> " + mapTail.tailMap(20, true));
// => tailMap(20, true) -> {20=b, 30=c, 40=d}
System.out.println("tailMap(20, false) -> " + mapTail.tailMap(20, false));
// => tailMap(20, false) -> {30=c, 40=d}
System.out.println("tailMap(50) -> " + mapTail.tailMap(50));
// => tailMap(50) -> {}
mapTail.tailMap(20).put(45, "e");
System.out.println("通过 tailMap 视图 put(45, e) 后原 map -> " + mapTail);
// => 通过 tailMap 视图 put(45, e) 后原 map -> {10=a, 20=b, 30=c, 40=d, 45=e}
try {
    mapTail.tailMap(20).put(10, "x");
} catch (IllegalArgumentException ex) {
    System.out.println("tailMap 视图拒绝越界写入 -> " + ex.getClass().getSimpleName());
// => tailMap 视图拒绝越界写入 -> IllegalArgumentException
}
try {
    mapTail.tailMap(20).tailMap(10);
} catch (IllegalArgumentException ex) {
    System.out.println("受限视图再取越界 tailMap -> " + ex.getClass().getSimpleName());
// => 受限视图再取越界 tailMap -> IllegalArgumentException
}
```
<!-- /doctest -->

`tailMap(20)` 包含 `20`，`tailMap(20, false)` 不包含；视图是活的，越界写入会被拒绝。

## 版本兼容性

{{Compat java.util.NavigableMap#tailMap-T, java.util.NavigableMap#tailMap-T-boolean}}

## 参见

- {{Jref java.util.NavigableMap#headMap}}：对称的头部范围视图
- {{Jref java.util.NavigableMap#subMap}}：同时指定上下界的范围视图
- {{Jref java.util.NavigableMap#descendingMap}}：逆序视图上的 `tailMap` 对应原 map 的头部
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
