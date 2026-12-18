---
title: higherEntry()
compat: java.util.NavigableMap#higherEntry
---

# higherEntry()

```java
public abstract Map.Entry<K, V> higherEntry(K key)
```

## 描述

`NavigableMap` 的 **`higherEntry`** 返回与「严格大于给定键的最小键」关联的键值对条目；没有这样的键时返回 `null`。即使 `key` 本身就在 map 中，也不会返回它自己的条目。

条目是映射在产生那一刻的快照，通常不支持 `Entry.setValue`；要修改映射请直接调用 `put`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>搜索目标键。它不必存在于 map 中，方法按 map 的排序规则查找严格大于它的最小键。</dd>
</dl>

## 返回值

返回键 `> key` 的最小键对应的 `Map.Entry<K, V>`；没有这样的键时返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的键无法与 map 中的键比较 | `ClassCastException` |
| 指定的键为 `null`，且该 map 不允许 `null` 键 | `NullPointerException` |

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#higherEntry -->
```java
NavigableMap<Integer, String> mapHigherEntry = sample();
System.out.println("higherEntry(25) -> " + mapHigherEntry.higherEntry(25));
// => higherEntry(25) -> 30=c
System.out.println("higherEntry(30) -> " + mapHigherEntry.higherEntry(30));
// => higherEntry(30) -> 40=d
System.out.println("higherEntry(40) -> " + mapHigherEntry.higherEntry(40));
// => higherEntry(40) -> null
```
<!-- /doctest -->

与 {{Jref java.util.NavigableMap#ceilingEntry}} 的差别只在「是否允许相等」：`higherEntry(30)` 跳过 `30` 取到 `40=d`。

## 版本兼容性

{{Compat java.util.NavigableMap#higherEntry}}

## 参见

- {{Jref java.util.NavigableMap#higherKey}}：只返回键，不返回键值对
- {{Jref java.util.NavigableMap#ceilingEntry}}：大于或等于给定键的最小条目
- {{Jref java.util.NavigableMap#lowerEntry}}：严格小于给定键的最大条目
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
