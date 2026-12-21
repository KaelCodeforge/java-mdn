---
title: unmodifiableNavigableMap()
compat: java.util.Collections#unmodifiableNavigableMap
---

# unmodifiableNavigableMap()

```java
public static NavigableMap<K, V> unmodifiableNavigableMap(java.util.NavigableMap<K, ? extends V> map)
```

## 描述

`Collections.unmodifiableNavigableMap` 返回指定可导航映射的**不可修改视图**。它让模块可以把内部可导航映射以“只读”的方式交给调用方：查询操作直接读到底层映射，而任何修改视图的尝试，无论直接调用、通过其集合视图，还是通过 `subMap`、`headMap`、`tailMap` 视图，都会抛 `UnsupportedOperationException`。

它是**视图**而不是副本：通过原始引用对底层映射做的修改，会反映在返回的映射上。导航方法（如 `lowerEntry`、`floorEntry`、`ceilingEntry`、`higherEntry`、`descendingMap`）仍然可用，只是其中会改动映射的操作（如 `pollFirstEntry`、`pollLastEntry`）被禁止。

如果指定可导航映射可序列化，返回的可导航映射也可序列化。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要为其返回不可修改视图的底层可导航映射。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回指定可导航映射的不可修改视图：与底层映射共享数据，读操作透传，任何写入或删除（包括 `headMap` 等子视图上的写入）都抛 `UnsupportedOperationException`。它是新对象，不是原映射本身。

## 示例

**底层修改可见、视图与子视图都禁止写入**

<!-- doctest java/util/Collections/CollectionsJob013.java#unmodifiableNavigableMap-view -->
```java
NavigableMap<String, Integer> backingUNM = new TreeMap<>();
backingUNM.put("a", 1);
backingUNM.put("b", 2);
backingUNM.put("c", 3);
NavigableMap<String, Integer> viewUNM = Collections.unmodifiableNavigableMap(backingUNM);
backingUNM.put("d", 4);
System.out.println("view = " + viewUNM);
// => view = {a=1, b=2, c=3, d=4}
System.out.println("floorEntry(c) = " + viewUNM.floorEntry("c"));
// => floorEntry(c) = c=3
System.out.println("descendingKeySet = " + viewUNM.descendingKeySet());
// => descendingKeySet = [d, c, b, a]
try {
    viewUNM.put("e", 5);
} catch (UnsupportedOperationException e) {
    System.out.println("put -> " + e.getClass().getSimpleName());
// => put -> UnsupportedOperationException
}
try {
    viewUNM.pollFirstEntry();
} catch (UnsupportedOperationException e) {
    System.out.println("pollFirstEntry -> " + e.getClass().getSimpleName());
// => pollFirstEntry -> UnsupportedOperationException
}
try {
    viewUNM.headMap("b", true).clear();
} catch (UnsupportedOperationException e) {
    System.out.println("headMap.clear -> " + e.getClass().getSimpleName());
// => headMap.clear -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#unmodifiableNavigableMap}}

## 参见

- {{Jref java.util.Collections#unmodifiableSortedMap}}：不可修改有序映射视图
- {{Jref java.util.Collections#unmodifiableMap}}：不可修改映射视图
- {{Jref java.util.Collections#synchronizedNavigableMap}}：同步可导航映射视图
- [`Collections`](../index.md)：这个类型的全部成员
