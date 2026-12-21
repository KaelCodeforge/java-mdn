---
title: ceilingEntry()
compat: java.util.TreeMap#ceilingEntry
---

# ceilingEntry()

```java
public Map.Entry<K, V> ceilingEntry(K key)
```

## 描述

`TreeMap` 的 **`ceilingEntry`** 返回与「大于或等于给定 key 的最小 key」关联的键值对；不存在这样的 key 时返回 `null`。它是 `NavigableMap` 的导航查找方法，用于定位而不是遍历。

返回的条目是产生映射快照的 `Map.Entry`，不支持 `Entry.setValue`，试图修改会抛 `UnsupportedOperationException`；要修改映射请用 `put`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>查找的基准键；返回的条目的键大于或等于它。</dd>
</dl>

## 返回值

返回一个 `Map.Entry<K, V>`：键为映射中大于或等于 `key` 的最小键；如果没有这样的键则返回 `null`。精确命中 `key` 时返回该键对应的条目。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 给定的 key 无法与映射中现有 key 比较 | `ClassCastException` |
| 给定 key 为 `null` 且映射使用自然顺序，或其比较器不允许 `null` 键 | `NullPointerException` |

## 示例

**查找最接近且不小于的条目**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#ceilingEntry-basic -->
```java
TreeMap<Integer, String> ceilMap = new TreeMap<>();
ceilMap.put(10, "ten");
ceilMap.put(20, "twenty");
ceilMap.put(30, "thirty");
ceilMap.put(40, "forty");
System.out.println("ceilingEntry(25) -> " + ceilMap.ceilingEntry(25));
// => ceilingEntry(25) -> 30=thirty
System.out.println("ceilingEntry(20) 精确命中 -> " + ceilMap.ceilingEntry(20));
// => ceilingEntry(20) 精确命中 -> 20=twenty
System.out.println("ceilingEntry(5) -> " + ceilMap.ceilingEntry(5));
// => ceilingEntry(5) -> 10=ten
System.out.println("ceilingEntry(40) -> " + ceilMap.ceilingEntry(40));
// => ceilingEntry(40) -> 40=forty
System.out.println("ceilingEntry(50) -> " + ceilMap.ceilingEntry(50));
// => ceilingEntry(50) -> null
```
<!-- /doctest -->

**返回的条目是快照**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#ceilingEntry-snapshot -->
```java
TreeMap<Integer, String> ceilSnap = new TreeMap<>();
ceilSnap.put(1, "one");
Map.Entry<Integer, String> ceilEntry = ceilSnap.ceilingEntry(1);
try {
    ceilEntry.setValue("uno");
} catch (UnsupportedOperationException e) {
    System.out.println("返回的 Entry 是快照，setValue -> " + e.getClass().getSimpleName());
// => 返回的 Entry 是快照，setValue -> UnsupportedOperationException
}
System.out.println("原 map 未变: " + ceilSnap);
// => 原 map 未变: {1=one}
```
<!-- /doctest -->

**null 键与不可比较的键**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#ceilingEntry-errors -->
```java
TreeMap<Object, Integer> ceilMixed = new TreeMap<>();
ceilMixed.put("b", 2);
try {
    ceilMixed.ceilingEntry(null);
} catch (NullPointerException e) {
    System.out.println("null 键 -> " + e.getClass().getSimpleName());
// => null 键 -> NullPointerException
}
try {
    ceilMixed.ceilingEntry(Integer.valueOf(1));
} catch (ClassCastException e) {
    System.out.println("不可比较的键 -> " + e.getClass().getSimpleName());
// => 不可比较的键 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#ceilingEntry}}

## 参见

- {{Jref java.util.TreeMap#ceilingKey}} —— 只返回这个 key，不返回条目
- {{Jref java.util.TreeMap#floorEntry}} —— 找小于或等于的条目
- {{Jref java.util.TreeMap#higherEntry}} —— 找严格大于的条目
- [`TreeMap`](../index.md) —— 这个类型的全部成员
