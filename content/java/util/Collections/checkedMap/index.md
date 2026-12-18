---
title: checkedMap()
compat: java.util.Collections#checkedMap
---

# checkedMap()

```java
public static Map<K, V> checkedMap(java.util.Map<K, V> map, Class<K> keyType, Class<V> valueType)
```

## 描述

`Collections.checkedMap` 返回指定映射的**动态类型安全视图**：任何插入键或值类型错误的映射，或者修改已有键对应的值（无论直接通过映射还是通过 `entrySet()` 得到的 `Map.Entry` 调用 `setValue`），都会立刻抛 `ClassCastException`。只要生成视图时映射里没有类型错误的键值，之后又都通过视图（或其集合视图）访问，就能保证映射里不会出现错误类型。返回的是指定映射的动态类型安全**视图**（不是副本，也不等于原对象）：通过视图插入类型不符的元素会立刻抛 `ClassCastException`。只要生成视图时底层映射里没有类型错误的元素，并且之后都通过视图访问，就能保证底层映射不会混入错误类型的元素。视图与底层共享数据，通过底层做的修改在视图里同样可见。视图不把 `hashCode` / `equals` 委托给底层集合，而是使用 `Object` 的默认实现（为了保持 Set/List 的契约）。底层可序列化时视图也可序列化；`null` 被视为任意引用类型的合法值，底层允许插 `null` 时视图也允许。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要包成类型安全视图的映射，不能为 <code>null</code>。</dd>
<dt><code>keyType</code></dt>
<dd>视图允许的键类型，不能为 <code>null</code>。</dd>
<dt><code>valueType</code></dt>
<dd>视图允许的值类型，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `Map<K, V>`：指定映射的动态类型安全视图。键类型不符、值类型不符以及通过 `Entry.setValue` 写入错误值都会抛 `ClassCastException`；视图与底层映射共享数据。

## 示例

**正确写入**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedMap-basic -->
```java
Map<String, Integer> map = new HashMap<String, Integer>();
Map<String, Integer> checkedMap = Collections.checkedMap(map, String.class, Integer.class);
checkedMap.put("a", 1);
System.out.println("checkedMap -> " + checkedMap);
// => checkedMap -> {a=1}
```
<!-- /doctest -->

**键、值、Entry 写入错误类型**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedMap-wrong-type -->
```java
Map<String, Integer> backingMap = new HashMap<String, Integer>();
backingMap.put("a", 1);
Map rawMap = (Map) Collections.checkedMap(backingMap, String.class, Integer.class);
try {
    rawMap.put("b", "not-an-integer");
} catch (ClassCastException e) {
    System.out.println("value 类型错误 -> " + e.getClass().getSimpleName());
// => value 类型错误 -> ClassCastException
}
try {
    rawMap.put(Integer.valueOf(1), 2);
} catch (ClassCastException e) {
    System.out.println("key 类型错误 -> " + e.getClass().getSimpleName());
// => key 类型错误 -> ClassCastException
}
Map.Entry entry = (Map.Entry) rawMap.entrySet().iterator().next();
try {
    entry.setValue("bad");
} catch (ClassCastException e) {
    System.out.println("Entry.setValue 错误类型 -> " + e.getClass().getSimpleName());
// => Entry.setValue 错误类型 -> ClassCastException
}
System.out.println("checkedMap 仍为 -> " + rawMap);
// => checkedMap 仍为 -> {a=1}

// ---------- checkedNavigableMap ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#checkedMap}}

## 参见

- {{Jref java.util.Collections#checkedSortedMap}} / {{Jref java.util.Collections#checkedNavigableMap}}：有序映射版本
- {{Jref java.util.Collections#checkedCollection}}：类型安全视图的通用说明

- [`Collections`](../index.md)
