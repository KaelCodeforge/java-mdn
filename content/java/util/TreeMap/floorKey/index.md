---
title: floorKey()
compat: java.util.TreeMap#floorKey
---

# floorKey()

```java
public K floorKey(K key)
```

## 描述

`TreeMap` 的 **`floorKey`** 返回映射中「小于或等于给定 key 的最大 key」；不存在这样的 key 时返回 `null`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>查找的基准键；返回值小于或等于它。</dd>
</dl>

## 返回值

返回小于或等于 `key` 的最大键，类型为 `K`；没有这样的键时返回 `null`。精确命中时返回 `key` 对应的键。返回的是映射中已有的键对象，不是副本。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 给定的 key 无法与映射中现有 key 比较 | `ClassCastException` |
| 给定 key 为 `null` 且映射使用自然顺序，或其比较器不允许 `null` 键 | `NullPointerException` |

## 示例

**查找不大于给定键的最大键**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#floorKey-basic -->
```java
TreeMap<Integer, String> floorKeyMap = new TreeMap<>();
floorKeyMap.put(10, "ten");
floorKeyMap.put(20, "twenty");
floorKeyMap.put(30, "thirty");
floorKeyMap.put(40, "forty");
System.out.println("floorKey(25) -> " + floorKeyMap.floorKey(25));
// => floorKey(25) -> 20
System.out.println("floorKey(20) 精确命中 -> " + floorKeyMap.floorKey(20));
// => floorKey(20) 精确命中 -> 20
System.out.println("floorKey(5) -> " + floorKeyMap.floorKey(5));
// => floorKey(5) -> null
System.out.println("floorKey(100) -> " + floorKeyMap.floorKey(100));
// => floorKey(100) -> 40
```
<!-- /doctest -->

**null 键与不可比较的键**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#floorKey-errors -->
```java
TreeMap<Object, Integer> floorKeyMixed = new TreeMap<>();
floorKeyMixed.put("b", 2);
try {
    floorKeyMixed.floorKey(null);
} catch (NullPointerException e) {
    System.out.println("null 键 -> " + e.getClass().getSimpleName());
// => null 键 -> NullPointerException
}
try {
    floorKeyMixed.floorKey(Integer.valueOf(1));
} catch (ClassCastException e) {
    System.out.println("不可比较的键 -> " + e.getClass().getSimpleName());
// => 不可比较的键 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#floorKey}}

## 参见

- {{Jref java.util.TreeMap#floorEntry}} —— 返回完整键值对
- {{Jref java.util.TreeMap#ceilingKey}} —— 找大于或等于的键
- {{Jref java.util.TreeMap#lowerKey}} —— 找严格小于的键
- [`TreeMap`](../index.md) —— 这个类型的全部成员
