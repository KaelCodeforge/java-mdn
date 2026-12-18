---
title: lowerKey()
compat: java.util.NavigableMap#lowerKey
---

# lowerKey()

```java
public abstract K lowerKey(K key)
```

## 描述

`NavigableMap` 的 **`lowerKey`** 返回严格小于给定键的最大键；没有这样的键时返回 `null`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>搜索目标键。它不必存在于 map 中，方法按 map 的排序规则查找严格小于它的最大键。</dd>
</dl>

## 返回值

返回类型为 `K` 的键本身，即 map 中 `< key` 的最大键；没有这样的键时返回 `null`。`key` 本身存在于 map 中时也会被跳过。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的键无法与 map 中的键比较 | `ClassCastException` |
| 指定的键为 `null`，且该 map 不允许 `null` 键 | `NullPointerException` |

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#lowerKey -->
```java
NavigableMap<Integer, String> mapLowerKey = sample();
System.out.println("lowerKey(25) -> " + mapLowerKey.lowerKey(25));
// => lowerKey(25) -> 20
System.out.println("lowerKey(20) -> " + mapLowerKey.lowerKey(20));
// => lowerKey(20) -> 10
System.out.println("lowerKey(10) -> " + mapLowerKey.lowerKey(10));
// => lowerKey(10) -> null
```
<!-- /doctest -->

只取键、不取值时用本方法；查找规则与 {{Jref java.util.NavigableMap#lowerEntry}} 相同。

## 版本兼容性

{{Compat java.util.NavigableMap#lowerKey}}

## 参见

- {{Jref java.util.NavigableMap#lowerEntry}}：返回对应条目与值
- {{Jref java.util.NavigableMap#floorKey}}：小于或等于给定键的最大键
- {{Jref java.util.NavigableMap#higherKey}}：严格大于给定键的最小键
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
