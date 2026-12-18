---
title: ceilingEntry()
compat: java.util.NavigableMap#ceilingEntry
---

# ceilingEntry()

```java
public abstract Map.Entry<K, V> ceilingEntry(K key)
```

## 描述

`NavigableMap` 的 **`ceilingEntry`** 返回与「大于或等于给定键的最小键」关联的键值对条目；没有这样的键时返回 `null`。键恰好等于 `key` 时返回该键自己的条目。

条目是映射在产生那一刻的快照，通常不支持 `Entry.setValue`；要修改映射请直接调用 `put`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>搜索目标键。它不必存在于 map 中，方法按 map 的排序规则查找最接近的键。</dd>
</dl>

## 返回值

返回键 `>= key` 的最小键对应的 `Map.Entry<K, V>`；map 中不存在这样的键时返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的键无法与 map 中的键比较 | `ClassCastException` |
| 指定的键为 `null`，且该 map 不允许 `null` 键 | `NullPointerException` |

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#ceilingEntry -->
```java
NavigableMap<Integer, String> mapCeilingEntry = sample();
System.out.println("ceilingEntry(25) -> " + mapCeilingEntry.ceilingEntry(25));
// => ceilingEntry(25) -> 30=c
System.out.println("ceilingEntry(30) -> " + mapCeilingEntry.ceilingEntry(30));
// => ceilingEntry(30) -> 30=c
System.out.println("ceilingEntry(50) -> " + mapCeilingEntry.ceilingEntry(50));
// => ceilingEntry(50) -> null
```
<!-- /doctest -->

键相等时算命中（`ceilingEntry(30)` 返回 `30=c`）；想排除相等的键、只找严格更大的键，见 {{Jref java.util.NavigableMap#higherEntry}}；往小的一侧找，见 {{Jref java.util.NavigableMap#floorEntry}}。

## 版本兼容性

{{Compat java.util.NavigableMap#ceilingEntry}}

## 参见

- {{Jref java.util.NavigableMap#ceilingKey}}：只返回键，不返回键值对
- {{Jref java.util.NavigableMap#higherEntry}}：严格大于给定键的最小条目
- {{Jref java.util.NavigableMap#floorEntry}}：小于或等于给定键的最大条目
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
