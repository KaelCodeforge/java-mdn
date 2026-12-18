---
title: headMap()
compat: java.util.TreeMap#headMap
---

# headMap()

`TreeMap` 的 **`headMap`** 返回这个映射中键小于（或等于，取决于 `inclusive`）`toKey` 的那部分视图。返回的映射由原映射支撑，因此对返回映射的修改会反映到原映射上，反之亦然；返回映射支持原映射支持的所有可选操作。

```java
public SortedMap<K, V> headMap(K toKey)
public NavigableMap<K, V> headMap(K toKey, boolean inclusive)
```

单参数调用等价于 `headMap(toKey, false)`，即上界不含 `toKey`；双参数版本用 `inclusive` 决定是否把 `toKey` 包含在视图中。试图向返回的映射插入范围外的键时，会抛 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>toKey</code></dt>
<dd>返回映射中键的上界。</dd>
<dt><code>inclusive</code></dt>
<dd>为 <code>true</code> 时把上界 <code>toKey</code> 本身包含在返回视图中；仅双参数重载有该参数。</dd>
</dl>

## 返回值

返回键范围受限的映射视图：单参数重载返回 `SortedMap<K, V>`，双参数重载返回 `NavigableMap<K, V>`。它是由原映射支撑的视图而不是副本，不复制条目。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `toKey` 与映射的比较器不兼容（或映射没有比较器而 `toKey` 未实现 `Comparable`） | `ClassCastException` |
| `toKey` 为 `null` 且映射使用自然顺序，或其比较器不允许 `null` 键 | `NullPointerException` |
| 这个映射本身已有范围限制，而 `toKey` 落在这个范围之外 | `IllegalArgumentException` |

## 示例

**取头部范围视图**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#headMap-basic -->
```java
TreeMap<Integer, String> headSrc = new TreeMap<>();
headSrc.put(10, "ten");
headSrc.put(20, "twenty");
headSrc.put(30, "thirty");
headSrc.put(40, "forty");
SortedMap<Integer, String> lessThan30 = headSrc.headMap(30);
System.out.println("headMap(30) 不含 30 -> " + lessThan30);
// => headMap(30) 不含 30 -> {10=ten, 20=twenty}
NavigableMap<Integer, String> upTo20 = headSrc.headMap(20, true);
System.out.println("headMap(20, true) 包含 20 -> " + upTo20);
// => headMap(20, true) 包含 20 -> {10=ten, 20=twenty}
System.out.println("headMap(20) 等价于 headMap(20, false) -> "
        + headSrc.headMap(20).equals(headSrc.headMap(20, false)));
// => headMap(20) 等价于 headMap(20, false) -> true
System.out.println("端点是当前最小键时为空 -> " + headSrc.headMap(10));
// => 端点是当前最小键时为空 -> {}
```
<!-- /doctest -->

**视图与映射双向同步、越界写入**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#headMap-backed -->
```java
TreeMap<Integer, String> headBacked = new TreeMap<>();
headBacked.put(10, "ten");
headBacked.put(20, "twenty");
headBacked.put(30, "thirty");
NavigableMap<Integer, String> head = headBacked.headMap(20, true);
head.put(15, "fifteen");
head.put(20, "TWENTY");
System.out.println("通过视图修改后原 map -> " + headBacked);
// => 通过视图修改后原 map -> {10=ten, 15=fifteen, 20=TWENTY, 30=thirty}
headBacked.put(5, "five");
System.out.println("原 map 修改后视图 -> " + head);
// => 原 map 修改后视图 -> {5=five, 10=ten, 15=fifteen, 20=TWENTY}
try {
    head.put(25, "twenty-five");
} catch (IllegalArgumentException e) {
    System.out.println("越界写入 -> " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => 越界写入 -> IllegalArgumentException，消息 key out of range
}
```
<!-- /doctest -->

**null 端点与受限范围视图的端点**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#headMap-errors -->
```java
TreeMap<Integer, String> headErrMap = new TreeMap<>();
headErrMap.put(10, "ten");
try {
    headErrMap.headMap(null);
} catch (NullPointerException e) {
    System.out.println("toKey 为 null -> " + e.getClass().getSimpleName());
// => toKey 为 null -> NullPointerException
}
SortedMap<Integer, String> bounded = headErrMap.headMap(30);
try {
    bounded.headMap(40);
} catch (IllegalArgumentException e) {
    System.out.println("新端点超出该视图范围 -> " + e.getClass().getSimpleName()
            + "，消息 " + e.getMessage());
// => 新端点超出该视图范围 -> IllegalArgumentException，消息 toKey out of range
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#headMap-T, java.util.TreeMap#headMap-T-boolean}}

## 参见

- {{Jref java.util.TreeMap#tailMap}} —— 取大于等于某键的尾部视图
- {{Jref java.util.TreeMap#subMap}} —— 取两端都有界的范围视图
- [`TreeMap`](../index.md) —— 这个类型的全部成员
