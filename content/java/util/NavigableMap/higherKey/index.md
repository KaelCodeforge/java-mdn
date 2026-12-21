---
title: higherKey()
compat: java.util.NavigableMap#higherKey
---

# higherKey()

```java
public abstract K higherKey(K key)
```

## 描述

`NavigableMap` 的 **`higherKey`** 返回严格大于给定键的最小键；没有这样的键时返回 `null`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>搜索目标键。它不必存在于 map 中，方法按 map 的排序规则查找严格大于它的最小键。</dd>
</dl>

## 返回值

返回类型为 `K` 的键本身，即 map 中 `> key` 的最小键；没有这样的键时返回 `null`。`key` 本身存在于 map 中时也会被跳过。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的键无法与 map 中的键比较 | `ClassCastException` |
| 指定的键为 `null`，且该 map 不允许 `null` 键 | `NullPointerException` |

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#higherKey -->
```java
NavigableMap<Integer, String> mapHigherKey = sample();
System.out.println("higherKey(25) -> " + mapHigherKey.higherKey(25));
// => higherKey(25) -> 30
System.out.println("higherKey(30) -> " + mapHigherKey.higherKey(30));
// => higherKey(30) -> 40
System.out.println("higherKey(40) -> " + mapHigherKey.higherKey(40));
// => higherKey(40) -> null
```
<!-- /doctest -->

只取键、不取值时用本方法；查找规则与 {{Jref java.util.NavigableMap#higherEntry}} 相同。

## 版本兼容性

{{Compat java.util.NavigableMap#higherKey}}

## 参见

- {{Jref java.util.NavigableMap#higherEntry}}：返回对应条目与值
- {{Jref java.util.NavigableMap#ceilingKey}}：大于或等于给定键的最小键
- {{Jref java.util.NavigableMap#lowerKey}}：严格小于给定键的最大键
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
