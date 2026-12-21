---
title: higherEntry()
compat: java.util.TreeMap#higherEntry
---

# higherEntry()

```java
public Map.Entry<K, V> higherEntry(K key)
```

## 描述

`TreeMap` 的 **`higherEntry`** 返回与「严格大于给定 key 的最小 key」关联的键值对；不存在这样的 key 时返回 `null`。与 `ceilingEntry` 不同，即使映射中存在等于 `key` 的键，`higherEntry` 也不会返回它，而是继续找更大的键。

返回的条目是产生映射快照的 `Map.Entry`，不支持 `Entry.setValue`，试图修改会抛 `UnsupportedOperationException`；要修改映射请用 `put`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>查找的基准键；返回的条目的键严格大于它。</dd>
</dl>

## 返回值

返回一个 `Map.Entry<K, V>`：键为映射中严格大于 `key` 的最小键；没有这样的键时返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 给定的 key 无法与映射中现有 key 比较 | `ClassCastException` |
| 给定 key 为 `null` 且映射使用自然顺序，或其比较器不允许 `null` 键 | `NullPointerException` |

## 示例

**查找严格大于给定键的条目**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#higherEntry-basic -->
```java
TreeMap<Integer, String> higherMap = new TreeMap<>();
higherMap.put(10, "ten");
higherMap.put(20, "twenty");
higherMap.put(30, "thirty");
higherMap.put(40, "forty");
System.out.println("higherEntry(20) -> " + higherMap.higherEntry(20));
// => higherEntry(20) -> 30=thirty
System.out.println("higherEntry(25) -> " + higherMap.higherEntry(25));
// => higherEntry(25) -> 30=thirty
System.out.println("higherEntry(5) -> " + higherMap.higherEntry(5));
// => higherEntry(5) -> 10=ten
System.out.println("higherEntry(40) -> " + higherMap.higherEntry(40));
// => higherEntry(40) -> null
```
<!-- /doctest -->

**返回的条目是快照**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#higherEntry-snapshot -->
```java
TreeMap<Integer, String> higherSnap = new TreeMap<>();
higherSnap.put(1, "one");
Map.Entry<Integer, String> higherEntry = higherSnap.higherEntry(0);
try {
    higherEntry.setValue("uno");
} catch (UnsupportedOperationException e) {
    System.out.println("返回的 Entry 是快照，setValue -> " + e.getClass().getSimpleName());
// => 返回的 Entry 是快照，setValue -> UnsupportedOperationException
}
System.out.println("原 map 未变 -> " + higherSnap);
// => 原 map 未变 -> {1=one}
```
<!-- /doctest -->

**null 键与不可比较的键**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#higherEntry-errors -->
```java
TreeMap<Object, Integer> higherMixed = new TreeMap<>();
higherMixed.put("b", 2);
try {
    higherMixed.higherEntry(null);
} catch (NullPointerException e) {
    System.out.println("null 键 -> " + e.getClass().getSimpleName());
// => null 键 -> NullPointerException
}
try {
    higherMixed.higherEntry(Integer.valueOf(1));
} catch (ClassCastException e) {
    System.out.println("不可比较的键 -> " + e.getClass().getSimpleName());
// => 不可比较的键 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#higherEntry}}

## 参见

- {{Jref java.util.TreeMap#higherKey}} —— 只返回这个 key，不返回条目
- {{Jref java.util.TreeMap#ceilingEntry}} —— 找大于或等于的条目
- {{Jref java.util.TreeMap#lowerEntry}} —— 找严格小于的条目
- [`TreeMap`](../index.md) —— 这个类型的全部成员
