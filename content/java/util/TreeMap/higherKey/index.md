---
title: higherKey()
compat: java.util.TreeMap#higherKey
---

# higherKey()

```java
public K higherKey(K key)
```

## 描述

`TreeMap` 的 **`higherKey`** 返回映射中「严格大于给定 key 的最小 key」；不存在这样的 key 时返回 `null`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>查找的基准键；返回值严格大于它。</dd>
</dl>

## 返回值

返回严格大于 `key` 的最小键，类型为 `K`；没有这样的键时返回 `null`。即使映射中存在等于 `key` 的键，也不会返回它。返回的是映射中已有的键对象，不是副本。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 给定的 key 无法与映射中现有 key 比较 | `ClassCastException` |
| 给定 key 为 `null` 且映射使用自然顺序，或其比较器不允许 `null` 键 | `NullPointerException` |

## 示例

**查找严格大于给定键的最小键**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#higherKey-basic -->
```java
TreeMap<Integer, String> higherKeyMap = new TreeMap<>();
higherKeyMap.put(10, "ten");
higherKeyMap.put(20, "twenty");
higherKeyMap.put(30, "thirty");
higherKeyMap.put(40, "forty");
System.out.println("higherKey(20) -> " + higherKeyMap.higherKey(20));
// => higherKey(20) -> 30
System.out.println("higherKey(25) -> " + higherKeyMap.higherKey(25));
// => higherKey(25) -> 30
System.out.println("higherKey(5) -> " + higherKeyMap.higherKey(5));
// => higherKey(5) -> 10
System.out.println("higherKey(40) -> " + higherKeyMap.higherKey(40));
// => higherKey(40) -> null
```
<!-- /doctest -->

**null 键与不可比较的键**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#higherKey-errors -->
```java
TreeMap<Object, Integer> higherKeyMixed = new TreeMap<>();
higherKeyMixed.put("b", 2);
try {
    higherKeyMixed.higherKey(null);
} catch (NullPointerException e) {
    System.out.println("null 键 -> " + e.getClass().getSimpleName());
// => null 键 -> NullPointerException
}
try {
    higherKeyMixed.higherKey(Integer.valueOf(1));
} catch (ClassCastException e) {
    System.out.println("不可比较的键 -> " + e.getClass().getSimpleName());
// => 不可比较的键 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#higherKey}}

## 参见

- {{Jref java.util.TreeMap#higherEntry}} —— 返回完整键值对
- {{Jref java.util.TreeMap#ceilingKey}} —— 找大于或等于的键
- {{Jref java.util.TreeMap#lowerKey}} —— 找严格小于的键
- [`TreeMap`](../index.md) —— 这个类型的全部成员
