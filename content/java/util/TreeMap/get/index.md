---
title: get()
compat: java.util.TreeMap#get
---

# get()

```java
public V get(Object key)
```

## 描述

`TreeMap` 的 **`get`** 返回指定键映射到的值；如果映射中没有该键的映射则返回 `null`。

更形式化地说，如果映射中存在从键 `k` 到值 `v` 的映射，且 `key` 按映射的排序规则与 `k` 比较相等，则返回 `v`；否则返回 `null`（这样的映射最多只有一个）。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要查找其映射值的键。</dd>
</dl>

## 返回值

返回指定键映射到的值，类型为 `V`；没有该键的映射时返回 `null`。返回 `null` **不一定**表示映射中没有该键：映射也可能显式地把该键映射到 `null`。可以用 {{Jref java.util.TreeMap#containsKey}} 区分这两种情况。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的键无法与映射中现有的键比较 | `ClassCastException` |
| 指定的键为 `null` 且映射使用自然顺序，或其比较器不允许 `null` 键 | `NullPointerException` |

## 示例

**取值与区分 null 映射**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#get-basic -->
```java
TreeMap<String, Integer> getMap = new TreeMap<>();
getMap.put("apple", 1);
getMap.put("explicitNull", null);
System.out.println("存在 -> " + getMap.get("apple"));
// => 存在 -> 1
System.out.println("不存在 -> " + getMap.get("banana"));
// => 不存在 -> null
System.out.println("显式映射为 null -> " + getMap.get("explicitNull"));
// => 显式映射为 null -> null
System.out.println("containsKey 区分 -> " + getMap.containsKey("explicitNull")
        + " / " + getMap.containsKey("banana"));
// => containsKey 区分 -> true / false
```
<!-- /doctest -->

**非法键**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#get-errors -->
```java
TreeMap<Object, Integer> getMixed = new TreeMap<>();
getMixed.put("a", 1);
try {
    getMixed.get(null);
} catch (NullPointerException e) {
    System.out.println("null 键 -> " + e.getClass().getSimpleName());
// => null 键 -> NullPointerException
}
try {
    getMixed.get(Integer.valueOf(2));
} catch (ClassCastException e) {
    System.out.println("不可比较的键 -> " + e.getClass().getSimpleName());
// => 不可比较的键 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#get}}

## 参见

- {{Jref java.util.TreeMap#containsKey}} —— 区分没有该键与映射到 null
- {{Jref java.util.TreeMap#put}} —— 写入键值映射
- [`TreeMap`](../index.md) —— 这个类型的全部成员
