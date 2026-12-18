---
title: lowerEntry()
compat: java.util.TreeMap#lowerEntry
---

# lowerEntry()

```java
public Map.Entry<K, V> lowerEntry(K key)
```

## 描述

`TreeMap` 的 **`lowerEntry(K key)`** 返回**严格小于**给定键的最大键所对应的 `Map.Entry`；如果没有更小的键，返回 `null`。它是导航方法：用来定位前一个条目，而不是遍历整张表。

返回的条目是查询时刻的**快照**，不支持 `setValue`，如需修改映射请对 map 调用 {{Jref java.util.TreeMap#put}}。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>作为比较基准的键。查找键值严格小于它的最大条目；不要求这个键一定存在于 map 中。</dd>
</dl>

## 返回值

返回类型是 `Map.Entry<K, V>`：键严格小于 `key` 的最大键对应条目；不存在这样的键时返回 `null`。

`key` 等于 map 中某个键时，不会返回该键自己，而是返回它前一个键的条目。`key` 小于所有键时返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 无法与当前 map 中的键比较（类型不兼容、未实现 `Comparable` 等） | `ClassCastException` |
| `key` 为 `null`，且 map 使用自然排序或其 `Comparator` 不允许 `null` 键 | `NullPointerException` |

## 示例

查前一个条目，边界返回 `null`：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#lowerEntry-basic -->
```java
TreeMap<Integer, String> lowerMap = new TreeMap<Integer, String>();
lowerMap.put(10, "ten");
lowerMap.put(20, "twenty");
lowerMap.put(30, "thirty");
System.out.println("lowerEntry(25) -> " + lowerMap.lowerEntry(25));
// => lowerEntry(25) -> 20=twenty
System.out.println("lowerEntry(20) 严格小于，不含 20 本身 -> " + lowerMap.lowerEntry(20));
// => lowerEntry(20) 严格小于，不含 20 本身 -> 10=ten
System.out.println("lowerEntry(10) 前面没有更小的 -> " + lowerMap.lowerEntry(10));
// => lowerEntry(10) 前面没有更小的 -> null
```
<!-- /doctest -->

`null` 键与不可比较的键类型：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#lowerEntry-exception -->
```java
TreeMap<String, Integer> lowerExMap = new TreeMap<String, Integer>();
lowerExMap.put("b", 2);
try {
    lowerExMap.lowerEntry(null);
} catch (NullPointerException ex) {
    System.out.println("自然排序传 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 自然排序传 null -> java.lang.NullPointerException - null
}
try {
    ((TreeMap) lowerExMap).lowerEntry(Integer.valueOf(1));
} catch (ClassCastException ex) {
    System.out.println("不可比较的 key 类型 -> " + ex.getClass().getName());
// => 不可比较的 key 类型 -> java.lang.ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#lowerEntry}}

## 参见

- {{Jref java.util.TreeMap#lowerKey}}：只返回键，不返回键值对
- {{Jref java.util.TreeMap#floorEntry}}：小于**或等于**给定键
- {{Jref java.util.TreeMap#higherEntry}}：严格大于给定键
- {{Jref java.util.TreeMap#ceilingEntry}}：大于或等于给定键
- [`TreeMap`](../index.md)：这个类型的全部成员
