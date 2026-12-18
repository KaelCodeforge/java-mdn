---
title: lowerKey()
compat: java.util.TreeMap#lowerKey
---

# lowerKey()

```java
public K lowerKey(K key)
```

## 描述

`TreeMap` 的 **`lowerKey(K key)`** 返回**严格小于**给定键的最大键；不存在这样的键时返回 `null`。它与 {{Jref java.util.TreeMap#lowerEntry}} 找的是同一个位置，只是只返回键。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>作为比较基准的键。查找严格小于它的最大键；这个键不必存在于 map 中。</dd>
</dl>

## 返回值

返回类型是 `K`：严格小于 `key` 的最大键；没有更小的键时返回 `null`。返回的是 map 中保存的键对象本身，map 内容不变。

`key` 本身存在于 map 时不会返回它自己；`key` 小于所有键时返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 无法与当前 map 中的键比较 | `ClassCastException` |
| `key` 为 `null`，且 map 使用自然排序或其 `Comparator` 不允许 `null` 键 | `NullPointerException` |

## 示例

取严格小于给定键的最大键：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#lowerKey-basic -->
```java
TreeMap<Integer, String> lowerKeyMap = new TreeMap<Integer, String>();
lowerKeyMap.put(10, "ten");
lowerKeyMap.put(20, "twenty");
lowerKeyMap.put(30, "thirty");
System.out.println("lowerKey(25) -> " + lowerKeyMap.lowerKey(25));
// => lowerKey(25) -> 20
System.out.println("lowerKey(20) -> " + lowerKeyMap.lowerKey(20));
// => lowerKey(20) -> 10
System.out.println("lowerKey(10) -> " + lowerKeyMap.lowerKey(10));
// => lowerKey(10) -> null
```
<!-- /doctest -->

`null` 键与不可比较的键类型：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#lowerKey-exception -->
```java
TreeMap<String, Integer> lowerKeyExMap = new TreeMap<String, Integer>();
lowerKeyExMap.put("b", 2);
try {
    lowerKeyExMap.lowerKey(null);
} catch (NullPointerException ex) {
    System.out.println("自然排序传 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 自然排序传 null -> java.lang.NullPointerException - null
}
try {
    ((TreeMap) lowerKeyExMap).lowerKey(Integer.valueOf(1));
} catch (ClassCastException ex) {
    System.out.println("不可比较的 key 类型 -> " + ex.getClass().getName());
// => 不可比较的 key 类型 -> java.lang.ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#lowerKey}}

## 参见

- {{Jref java.util.TreeMap#lowerEntry}}：同时返回键和值
- {{Jref java.util.TreeMap#floorKey}}：小于**或等于**给定键
- {{Jref java.util.TreeMap#higherKey}}：严格大于给定键
- {{Jref java.util.TreeMap#ceilingKey}}：大于或等于给定键
- [`TreeMap`](../index.md)：这个类型的全部成员
