---
title: floorKey()
compat: java.util.NavigableMap#floorKey
---

# floorKey()

```java
public abstract K floorKey(K key)
```

## 描述

`NavigableMap` 的 **`floorKey`** 返回小于或等于给定键的最大键；没有这样的键时返回 `null`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>搜索目标键。它不必存在于 map 中，方法按 map 的排序规则向下查找小于或等于它的最大键。</dd>
</dl>

## 返回值

返回类型为 `K` 的键本身，即 map 中 `<= key` 的最大键；不存在这样的键时返回 `null`。`key` 本身就在 map 中时返回该键。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的键无法与 map 中的键比较 | `ClassCastException` |
| 指定的键为 `null`，且该 map 不允许 `null` 键 | `NullPointerException` |

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#floorKey -->
```java
NavigableMap<Integer, String> mapFloorKey = sample();
System.out.println("floorKey(25) -> " + mapFloorKey.floorKey(25));
// => floorKey(25) -> 20
System.out.println("floorKey(20) -> " + mapFloorKey.floorKey(20));
// => floorKey(20) -> 20
System.out.println("floorKey(5) -> " + mapFloorKey.floorKey(5));
// => floorKey(5) -> null
```
<!-- /doctest -->

只取键、不取值时用本方法；查找规则与 {{Jref java.util.NavigableMap#floorEntry}} 相同。

## 版本兼容性

{{Compat java.util.NavigableMap#floorKey}}

## 参见

- {{Jref java.util.NavigableMap#floorEntry}}：返回对应条目与值
- {{Jref java.util.NavigableMap#lowerKey}}：严格小于给定键的最大键
- {{Jref java.util.NavigableMap#ceilingKey}}：大于或等于给定键的最小键
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
