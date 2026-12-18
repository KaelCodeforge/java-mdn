---
title: equals()
compat: java.util.Map#equals
---

# equals()

```java
public abstract boolean equals(Object object)
```

## 描述

`Map` 的 **`equals`** 按“键值对集合”比较这个 map 与另一个对象是否相等：当且仅当给定对象也是一个 map，且两个 map 表示相同的映射时返回 `true`。

形式化地说，两个 map `m1` 和 `m2` 表示相同的映射，当且仅当 `m1.entrySet().equals(m2.entrySet())`。这保证 `equals` 方法在 `Map` 接口的不同实现之间也能正确工作，例如 `HashMap` 与 `TreeMap` 只要包含相同的键值对就彼此相等。比较与迭代顺序无关。

键和值都使用各自的 `equals` 判断相等；`null` 键与 `null` 键匹配，`null` 值与 `null` 值匹配。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与此 map 比较相等性的对象。</dd>
</dl>

## 返回值

如果指定对象也是一个 map 且两个 map 表示相同的映射，返回 `true`；否则返回 `false`。与 `null` 或非 `Map` 对象比较都返回 `false`。

## 示例

<!-- doctest java/util/Map/MapJob044.java#equals-basic -->
```java
Map<String, Integer> hashMap = new HashMap<>();
hashMap.put("a", 1);
hashMap.put("b", 2);
Map<String, Integer> treeMap = new TreeMap<>();
treeMap.put("b", 2);
treeMap.put("a", 1);
System.out.println("不同实现、相同键值对 -> " + hashMap.equals(treeMap));
// => 不同实现、相同键值对 -> true
System.out.println("顺序无关 -> " + new LinkedHashMap<>(treeMap).equals(hashMap));
// => 顺序无关 -> true
Map<String, Integer> diffValue = new HashMap<>(hashMap);
diffValue.put("b", 3);
System.out.println("值不同 -> " + hashMap.equals(diffValue));
// => 值不同 -> false
System.out.println("与非 Map 比较 -> " + hashMap.equals("not a map"));
// => 与非 Map 比较 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#equals}}

## 参见

- {{Jref java.util.Map#hashCode}} —— 与 `equals` 必须保持一致的哈希约定
- {{Jref java.util.Map#entrySet}} —— 比较实际依据的是两个 entrySet 的相等性
- [`Map`](../index.md) —— 这个接口的全部成员
