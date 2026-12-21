---
title: ceilingKey()
compat: java.util.TreeMap#ceilingKey
---

# ceilingKey()

```java
public K ceilingKey(K key)
```

## 描述

`TreeMap` 的 **`ceilingKey`** 返回映射中「大于或等于给定 key 的最小 key」；不存在这样的 key 时返回 `null`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>查找的基准键；返回值大于或等于它。</dd>
</dl>

## 返回值

返回大于或等于 `key` 的最小键，类型为 `K`；没有这样的键时返回 `null`。精确命中时返回 `key` 本身对应的键。返回的是映射中已有的键对象，不是副本。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 给定的 key 无法与映射中现有 key 比较 | `ClassCastException` |
| 给定 key 为 `null` 且映射使用自然顺序，或其比较器不允许 `null` 键 | `NullPointerException` |

## 示例

**查找不小于给定键的最小键**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#ceilingKey-basic -->
```java
TreeMap<Integer, String> ceilKeyMap = new TreeMap<>();
ceilKeyMap.put(10, "ten");
ceilKeyMap.put(20, "twenty");
ceilKeyMap.put(30, "thirty");
ceilKeyMap.put(40, "forty");
System.out.println("ceilingKey(25) -> " + ceilKeyMap.ceilingKey(25));
// => ceilingKey(25) -> 30
System.out.println("ceilingKey(20) 精确命中 -> " + ceilKeyMap.ceilingKey(20));
// => ceilingKey(20) 精确命中 -> 20
System.out.println("ceilingKey(5) -> " + ceilKeyMap.ceilingKey(5));
// => ceilingKey(5) -> 10
System.out.println("ceilingKey(50) -> " + ceilKeyMap.ceilingKey(50));
// => ceilingKey(50) -> null
```
<!-- /doctest -->

**null 键与不可比较的键**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#ceilingKey-errors -->
```java
TreeMap<Object, Integer> ceilKeyMixed = new TreeMap<>();
ceilKeyMixed.put("b", 2);
try {
    ceilKeyMixed.ceilingKey(null);
} catch (NullPointerException e) {
    System.out.println("null 键 -> " + e.getClass().getSimpleName());
// => null 键 -> NullPointerException
}
try {
    ceilKeyMixed.ceilingKey(Integer.valueOf(1));
} catch (ClassCastException e) {
    System.out.println("不可比较的键 -> " + e.getClass().getSimpleName());
// => 不可比较的键 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#ceilingKey}}

## 参见

- {{Jref java.util.TreeMap#ceilingEntry}} —— 返回完整键值对
- {{Jref java.util.TreeMap#floorKey}} —— 找小于或等于的键
- {{Jref java.util.TreeMap#higherKey}} —— 找严格大于的键
- [`TreeMap`](../index.md) —— 这个类型的全部成员
