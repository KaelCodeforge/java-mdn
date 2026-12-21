---
title: checkedNavigableMap()
compat: java.util.Collections#checkedNavigableMap
---

# checkedNavigableMap()

```java
public static NavigableMap<K, V> checkedNavigableMap(java.util.NavigableMap<K, V> map, Class<K> keyType, Class<V> valueType)
```

## 描述

`Collections.checkedNavigableMap` 返回指定**可导航映射**（`NavigableMap`）的动态类型安全视图：插入键或值类型错误的映射，或者修改已有键对应的值（包括通过 `entrySet()` 的 `Map.Entry` 修改），都会立刻抛 `ClassCastException`。它保留 `NavigableMap` 的导航方法，适合 `TreeMap` 这类有序映射。返回的是指定映射的动态类型安全**视图**（不是副本，也不等于原对象）：通过视图插入类型不符的元素会立刻抛 `ClassCastException`。只要生成视图时底层映射里没有类型错误的元素，并且之后都通过视图访问，就能保证底层映射不会混入错误类型的元素。视图与底层共享数据，通过底层做的修改在视图里同样可见。视图不把 `hashCode` / `equals` 委托给底层集合，而是使用 `Object` 的默认实现（为了保持 Set/List 的契约）。底层可序列化时视图也可序列化；`null` 被视为任意引用类型的合法值，底层允许插 `null` 时视图也允许。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要包成类型安全视图的可导航映射，不能为 <code>null</code>。</dd>
<dt><code>keyType</code></dt>
<dd>视图允许的键类型，不能为 <code>null</code>。</dd>
<dt><code>valueType</code></dt>
<dd>视图允许的值类型，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `NavigableMap<K, V>`：指定可导航映射的动态类型安全视图。写入错误类型的键或值抛 `ClassCastException`；视图与底层映射共享数据。

## 示例

**导航方法**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedNavigableMap-basic -->
```java
NavigableMap<String, Integer> treeMap = new TreeMap<String, Integer>();
NavigableMap<String, Integer> checkedNavMap =
        Collections.checkedNavigableMap(treeMap, String.class, Integer.class);
checkedNavMap.put("b", 2);
checkedNavMap.put("a", 1);
System.out.println("firstKey -> " + checkedNavMap.firstKey() + "，lastEntry -> " + checkedNavMap.lastEntry());
// => firstKey -> a，lastEntry -> b=2
System.out.println("floorKey(\"bb\") -> " + checkedNavMap.floorKey("bb"));
// => floorKey("bb") -> b
```
<!-- /doctest -->

**写入错误类型**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedNavigableMap-wrong-type -->
```java
NavigableMap<String, Integer> backingNavMap = new TreeMap<String, Integer>();
backingNavMap.put("a", 1);
backingNavMap.put("b", 2);
NavigableMap rawNavMap = (NavigableMap) Collections.checkedNavigableMap(backingNavMap, String.class, Integer.class);
try {
    rawNavMap.put("c", "bad");
} catch (ClassCastException e) {
    System.out.println("value 类型错误 -> " + e.getClass().getSimpleName());
// => value 类型错误 -> ClassCastException
}
System.out.println("checkedNavigableMap 仍为 -> " + rawNavMap);
// => checkedNavigableMap 仍为 -> {a=1, b=2}

// ---------- checkedNavigableSet ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#checkedNavigableMap}}

## 参见

- {{Jref java.util.Collections#checkedSortedMap}}：`SortedMap` 版本
- {{Jref java.util.Collections#checkedMap}}：`Map` 版本
- {{Jref java.util.Collections#checkedCollection}}：类型安全视图的通用说明

- [`Collections`](../index.md)
