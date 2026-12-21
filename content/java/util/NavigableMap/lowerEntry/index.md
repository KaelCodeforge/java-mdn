---
title: lowerEntry()
compat: java.util.NavigableMap#lowerEntry
---

# lowerEntry()

```java
public abstract Map.Entry<K, V> lowerEntry(K key)
```

## 描述

`NavigableMap` 的 **`lowerEntry`** 返回与「严格小于给定键的最大键」关联的键值对条目；没有这样的键时返回 `null`。即使 `key` 本身就在 map 中，也不会返回它自己的条目。

条目是映射在产生那一刻的快照，通常不支持 `Entry.setValue`；要修改映射请直接调用 `put`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>搜索目标键。它不必存在于 map 中，方法按 map 的排序规则查找严格小于它的最大键。</dd>
</dl>

## 返回值

返回键 `< key` 的最大键对应的 `Map.Entry<K, V>`；没有这样的键时返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的键无法与 map 中的键比较 | `ClassCastException` |
| 指定的键为 `null`，且该 map 不允许 `null` 键 | `NullPointerException` |

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#lowerEntry -->
```java
NavigableMap<Integer, String> mapLowerEntry = sample();
System.out.println("lowerEntry(25) -> " + mapLowerEntry.lowerEntry(25));
// => lowerEntry(25) -> 20=b
System.out.println("lowerEntry(20) -> " + mapLowerEntry.lowerEntry(20));
// => lowerEntry(20) -> 10=a
System.out.println("lowerEntry(10) -> " + mapLowerEntry.lowerEntry(10));
// => lowerEntry(10) -> null
```
<!-- /doctest -->

`lowerEntry(20)` 跳过 `20` 取到 `10=a`；允许相等时改用 {{Jref java.util.NavigableMap#floorEntry}}。

## 版本兼容性

{{Compat java.util.NavigableMap#lowerEntry}}

## 参见

- {{Jref java.util.NavigableMap#lowerKey}}：只返回键，不返回键值对
- {{Jref java.util.NavigableMap#floorEntry}}：小于或等于给定键的最大条目
- {{Jref java.util.NavigableMap#higherEntry}}：严格大于给定键的最小条目
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
