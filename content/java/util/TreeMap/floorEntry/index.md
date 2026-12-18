---
title: floorEntry()
compat: java.util.TreeMap#floorEntry
---

# floorEntry()

```java
public Map.Entry<K, V> floorEntry(K key)
```

## 描述

`TreeMap` 的 **`floorEntry`** 返回与「小于或等于给定 key 的最大 key」关联的键值对；不存在这样的 key 时返回 `null`。

返回的条目是产生映射快照的 `Map.Entry`，不支持 `Entry.setValue`，试图修改会抛 `UnsupportedOperationException`；要修改映射请用 `put`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>查找的基准键；返回的条目的键小于或等于它。</dd>
</dl>

## 返回值

返回一个 `Map.Entry<K, V>`：键为映射中小于或等于 `key` 的最大键；没有这样的键时返回 `null`。精确命中 `key` 时返回该键对应的条目。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 给定的 key 无法与映射中现有 key 比较 | `ClassCastException` |
| 给定 key 为 `null` 且映射使用自然顺序，或其比较器不允许 `null` 键 | `NullPointerException` |

## 示例

**查找最接近且不大于的条目**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#floorEntry-basic -->
```java
TreeMap<Integer, String> floorMap = new TreeMap<>();
floorMap.put(10, "ten");
floorMap.put(20, "twenty");
floorMap.put(30, "thirty");
floorMap.put(40, "forty");
System.out.println("floorEntry(25) -> " + floorMap.floorEntry(25));
// => floorEntry(25) -> 20=twenty
System.out.println("floorEntry(20) 精确命中 -> " + floorMap.floorEntry(20));
// => floorEntry(20) 精确命中 -> 20=twenty
System.out.println("floorEntry(5) -> " + floorMap.floorEntry(5));
// => floorEntry(5) -> null
System.out.println("floorEntry(100) -> " + floorMap.floorEntry(100));
// => floorEntry(100) -> 40=forty
```
<!-- /doctest -->

**返回的条目是快照**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#floorEntry-snapshot -->
```java
TreeMap<Integer, String> floorSnap = new TreeMap<>();
floorSnap.put(1, "one");
Map.Entry<Integer, String> floorEntry = floorSnap.floorEntry(1);
try {
    floorEntry.setValue("uno");
} catch (UnsupportedOperationException e) {
    System.out.println("返回的 Entry 是快照，setValue -> " + e.getClass().getSimpleName());
// => 返回的 Entry 是快照，setValue -> UnsupportedOperationException
}
System.out.println("原 map 未变 -> " + floorSnap);
// => 原 map 未变 -> {1=one}
```
<!-- /doctest -->

**null 键与不可比较的键**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#floorEntry-errors -->
```java
TreeMap<Object, Integer> floorMixed = new TreeMap<>();
floorMixed.put("b", 2);
try {
    floorMixed.floorEntry(null);
} catch (NullPointerException e) {
    System.out.println("null 键 -> " + e.getClass().getSimpleName());
// => null 键 -> NullPointerException
}
try {
    floorMixed.floorEntry(Integer.valueOf(1));
} catch (ClassCastException e) {
    System.out.println("不可比较的键 -> " + e.getClass().getSimpleName());
// => 不可比较的键 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#floorEntry}}

## 参见

- {{Jref java.util.TreeMap#floorKey}} —— 只返回这个 key，不返回条目
- {{Jref java.util.TreeMap#ceilingEntry}} —— 找大于或等于的条目
- {{Jref java.util.TreeMap#lowerEntry}} —— 找严格小于的条目
- [`TreeMap`](../index.md) —— 这个类型的全部成员
