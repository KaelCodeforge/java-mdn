---
title: floorEntry()
compat: java.util.NavigableMap#floorEntry
---

# floorEntry()

```java
public abstract Map.Entry<K, V> floorEntry(K key)
```

## 描述

`NavigableMap` 的 **`floorEntry`** 返回与「小于或等于给定键的最大键」关联的键值对条目；没有这样的键时返回 `null`。

条目是映射在产生那一刻的快照，通常不支持 `Entry.setValue`；要修改映射请直接调用 `put`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>搜索目标键。它不必存在于 map 中，方法按 map 的排序规则向下查找。</dd>
</dl>

## 返回值

返回键 `<= key` 的最大键对应的 `Map.Entry<K, V>`；没有这样的键时返回 `null`。键恰好等于 `key` 时返回该键自己的条目。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的键无法与 map 中的键比较 | `ClassCastException` |
| 指定的键为 `null`，且该 map 不允许 `null` 键 | `NullPointerException` |

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#floorEntry -->
```java
NavigableMap<Integer, String> mapFloorEntry = sample();
System.out.println("floorEntry(25) -> " + mapFloorEntry.floorEntry(25));
// => floorEntry(25) -> 20=b
System.out.println("floorEntry(20) -> " + mapFloorEntry.floorEntry(20));
// => floorEntry(20) -> 20=b
System.out.println("floorEntry(5) -> " + mapFloorEntry.floorEntry(5));
// => floorEntry(5) -> null
```
<!-- /doctest -->

`floorEntry(25)` 向下取到 `20=b`；它允许键相等，严格小于给定键的最大条目见 {{Jref java.util.NavigableMap#lowerEntry}}，向大的一侧找见 {{Jref java.util.NavigableMap#ceilingEntry}}。

## 版本兼容性

{{Compat java.util.NavigableMap#floorEntry}}

## 参见

- {{Jref java.util.NavigableMap#floorKey}}：只返回键，不返回键值对
- {{Jref java.util.NavigableMap#lowerEntry}}：严格小于给定键的最大条目
- {{Jref java.util.NavigableMap#ceilingEntry}}：大于或等于给定键的最小条目
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
