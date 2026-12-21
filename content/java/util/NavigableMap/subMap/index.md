---
title: subMap()
compat: java.util.NavigableMap#subMap
---

# subMap()

```java
public abstract SortedMap<K, V> subMap(K fromKey, K toKey)
public abstract NavigableMap<K, V> subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive)
```

## 描述

`NavigableMap` 的 **`subMap`** 返回键落在 `fromKey` 与 `toKey` 之间（两端是否包含可指定）的范围视图。

- `subMap(K fromKey, K toKey)`：等价于 `subMap(fromKey, true, toKey, false)`（下界包含、上界不包含），返回类型为 `SortedMap<K, V>`。
- `subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive)`：返回类型为 `NavigableMap<K, V>`，端点开闭由参数决定。

如果 `fromKey` 与 `toKey` 相等，返回的 map 为空，除非 `fromInclusive` 和 `toInclusive` 同时为 `true`（此时只包含该键这一个映射）。

返回的视图**由原 map 支撑**，对视图的修改会反映到原 map，反之亦然；视图支持原 map 支持的全部可选操作，但试图插入范围外的键会抛 `IllegalArgumentException`；在受限视图上再构造端点越界的子范围也会抛 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>fromKey</code></dt>
<dd>视图的键下界。单参数对版本的 <code>fromKey</code> 默认<strong>包含</strong>；四参数版本由 <code>fromInclusive</code> 决定。</dd>
<dt><code>toKey</code></dt>
<dd>视图的键上界。单参数对版本的 <code>toKey</code> 默认<strong>不包含</strong>；四参数版本由 <code>toInclusive</code> 决定。</dd>
<dt><code>fromInclusive</code></dt>
<dd><code>true</code> 时下界 <code>fromKey</code> 本身包含在视图内；<code>false</code> 时视图只包含严格大于 <code>fromKey</code> 的键。</dd>
<dt><code>toInclusive</code></dt>
<dd><code>true</code> 时上界 <code>toKey</code> 本身包含在视图内；<code>false</code> 时视图只包含严格小于 <code>toKey</code> 的键。</dd>
</dl>

## 返回值

返回键位于 `[fromKey, toKey]` 区间（端点开闭由参数决定）的视图：两参数重载返回 `SortedMap<K, V>`，四参数重载返回 `NavigableMap<K, V>`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromKey` 与 `toKey` 无法用 map 的比较器（或自然顺序）互相比较 | `ClassCastException` |
| `fromKey` 或 `toKey` 为 `null`，且该 map 不允许 `null` 键 | `NullPointerException` |
| `fromKey` 大于 `toKey`；或 map 本身已有受限范围，而 `fromKey` 或 `toKey` 落在范围之外 | `IllegalArgumentException` |

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#subMap -->
```java
NavigableMap<Integer, String> mapSub = sample();
System.out.println("subMap(15, 35) -> " + mapSub.subMap(15, 35));
// => subMap(15, 35) -> {20=b, 30=c}
System.out.println("subMap(20, true, 30, true) -> " + mapSub.subMap(20, true, 30, true));
// => subMap(20, true, 30, true) -> {20=b, 30=c}
System.out.println("subMap(20, false, 30, false) -> " + mapSub.subMap(20, false, 30, false));
// => subMap(20, false, 30, false) -> {}
System.out.println("subMap(20, true, 20, true) -> " + mapSub.subMap(20, true, 20, true));
// => subMap(20, true, 20, true) -> {20=b}
System.out.println("subMap(20, true, 20, false) -> " + mapSub.subMap(20, true, 20, false));
// => subMap(20, true, 20, false) -> {}
mapSub.subMap(15, 35).put(25, "e");
System.out.println("通过 subMap 视图 put(25, e) 后原 map -> " + mapSub);
// => 通过 subMap 视图 put(25, e) 后原 map -> {10=a, 20=b, 25=e, 30=c, 40=d}
try {
    mapSub.subMap(30, 10);
} catch (IllegalArgumentException ex) {
    System.out.println("fromKey > toKey 的 subMap -> " + ex.getClass().getSimpleName());
// => fromKey > toKey 的 subMap -> IllegalArgumentException
}
try {
    mapSub.subMap(15, 35).put(5, "x");
} catch (IllegalArgumentException ex) {
    System.out.println("subMap 视图拒绝越界写入 -> " + ex.getClass().getSimpleName());
// => subMap 视图拒绝越界写入 -> IllegalArgumentException
}
```
<!-- /doctest -->

两参数版本是「左闭右开」；需要闭区间时用四参数版本。`fromKey > toKey` 会直接抛异常，不是返回空视图。

## 版本兼容性

{{Compat java.util.NavigableMap#subMap-T-T, java.util.NavigableMap#subMap-T-boolean-T-boolean}}

## 参见

- {{Jref java.util.NavigableMap#headMap}}：只有上界的范围视图
- {{Jref java.util.NavigableMap#tailMap}}：只有下界的范围视图
- {{Jref java.util.NavigableMap#descendingMap}}：逆序视图
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
