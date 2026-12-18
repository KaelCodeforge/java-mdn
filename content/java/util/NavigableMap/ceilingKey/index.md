---
title: ceilingKey()
compat: java.util.NavigableMap#ceilingKey
---

# ceilingKey()

```java
public abstract K ceilingKey(K key)
```

## 描述

`NavigableMap` 的 **`ceilingKey`** 返回大于或等于给定键的最小键；没有这样的键时返回 `null`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>搜索目标键。它不必存在于 map 中，方法按 map 的排序规则查找大于或等于它的最小键。</dd>
</dl>

## 返回值

返回类型为 `K` 的键本身（不是 `Map.Entry`），即 map 中 `>= key` 的最小键；不存在这样的键时返回 `null`。`key` 本身就在 map 中时返回该键。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的键无法与 map 中的键比较 | `ClassCastException` |
| 指定的键为 `null`，且该 map 不允许 `null` 键 | `NullPointerException` |

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#ceilingKey -->
```java
NavigableMap<Integer, String> mapCeilingKey = sample();
System.out.println("ceilingKey(25) -> " + mapCeilingKey.ceilingKey(25));
// => ceilingKey(25) -> 30
System.out.println("ceilingKey(30) -> " + mapCeilingKey.ceilingKey(30));
// => ceilingKey(30) -> 30
System.out.println("ceilingKey(50) -> " + mapCeilingKey.ceilingKey(50));
// => ceilingKey(50) -> null
```
<!-- /doctest -->

只要键、不要值时用本方法；查找规则与 {{Jref java.util.NavigableMap#ceilingEntry}} 相同。

## 版本兼容性

{{Compat java.util.NavigableMap#ceilingKey}}

## 参见

- {{Jref java.util.NavigableMap#ceilingEntry}}：返回对应条目与值
- {{Jref java.util.NavigableMap#higherKey}}：严格大于给定键的最小键
- {{Jref java.util.NavigableMap#floorKey}}：小于或等于给定键的最大键
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
