---
title: checkedSortedMap()
compat: java.util.Collections#checkedSortedMap
---

# checkedSortedMap()

```java
public static SortedMap<K, V> checkedSortedMap(java.util.SortedMap<K, V> map, Class<K> keyType, Class<V> valueType)
```

## 描述

`Collections.checkedSortedMap` 返回指定**有序映射**（`SortedMap`）的动态类型安全视图：插入键或值类型错误的映射，或者修改已有键对应的值（包括通过 `entrySet()` 的 `Map.Entry` 修改），都会立刻抛 `ClassCastException`。返回的是指定映射的动态类型安全**视图**（不是副本，也不等于原对象）：通过视图插入类型不符的元素会立刻抛 `ClassCastException`。只要生成视图时底层映射里没有类型错误的元素，并且之后都通过视图访问，就能保证底层映射不会混入错误类型的元素。视图与底层共享数据，通过底层做的修改在视图里同样可见。视图不把 `hashCode` / `equals` 委托给底层集合，而是使用 `Object` 的默认实现（为了保持 Set/List 的契约）。底层可序列化时视图也可序列化；`null` 被视为任意引用类型的合法值，底层允许插 `null` 时视图也允许。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要包成类型安全视图的有序映射，不能为 <code>null</code>。</dd>
<dt><code>keyType</code></dt>
<dd>视图允许的键类型，不能为 <code>null</code>。</dd>
<dt><code>valueType</code></dt>
<dd>视图允许的值类型，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `SortedMap<K, V>`：指定有序映射的动态类型安全视图。键、值或 `Entry.setValue` 写入错误类型抛 `ClassCastException`；视图与底层映射共享数据。

## 示例

**有序映射操作**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedSortedMap-basic -->
```java
SortedMap<String, Integer> sortedMap = new TreeMap<String, Integer>();
SortedMap<String, Integer> checkedSortedMap =
        Collections.checkedSortedMap(sortedMap, String.class, Integer.class);
checkedSortedMap.put("b", 2);
checkedSortedMap.put("a", 1);
System.out.println("firstKey -> " + checkedSortedMap.firstKey() + "，lastKey -> " + checkedSortedMap.lastKey());
// => firstKey -> a，lastKey -> b
```
<!-- /doctest -->

**写入错误类型**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedSortedMap-wrong-type -->
```java
SortedMap<String, Integer> backingSortedMap = new TreeMap<String, Integer>();
backingSortedMap.put("a", 1);
backingSortedMap.put("b", 2);
SortedMap rawSortedMap = (SortedMap) Collections.checkedSortedMap(backingSortedMap, String.class, Integer.class);
try {
    rawSortedMap.put("c", "bad");
} catch (ClassCastException e) {
    System.out.println("value 类型错误 -> " + e.getClass().getSimpleName());
// => value 类型错误 -> ClassCastException
}
System.out.println("checkedSortedMap 仍为 -> " + rawSortedMap);
// => checkedSortedMap 仍为 -> {a=1, b=2}

// ---------- checkedSortedSet ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#checkedSortedMap}}

## 参见

- {{Jref java.util.Collections#checkedMap}}：`Map` 版本
- {{Jref java.util.Collections#checkedNavigableMap}}：`NavigableMap` 版本
- {{Jref java.util.Collections#checkedCollection}}：类型安全视图的通用说明

- [`Collections`](../index.md)
