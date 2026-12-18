---
title: unmodifiableSortedMap()
compat: java.util.Collections#unmodifiableSortedMap
---

# unmodifiableSortedMap()

```java
public static SortedMap<K, V> unmodifiableSortedMap(java.util.SortedMap<K, ? extends V> map)
```

## 描述

`Collections.unmodifiableSortedMap` 返回指定有序映射的**不可修改视图**。它让模块可以把内部有序映射以“只读”的方式交给调用方：查询操作直接读到底层映射，而任何修改视图的尝试，无论直接调用、通过其集合视图，还是通过 `subMap`、`headMap`、`tailMap` 视图，都会抛 `UnsupportedOperationException`。

它是**视图**而不是副本：通过原始引用对底层映射做的修改，会反映在返回的映射上。有序方法（`firstKey`、`lastKey`、`comparator`、范围视图）仍然可用，只是范围视图上的写操作同样被禁止。

如果指定有序映射可序列化，返回的有序映射也可序列化。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要为其返回不可修改视图的底层有序映射。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回指定有序映射的不可修改视图：与底层映射共享数据，读操作透传，任何写入或删除（包括 `headMap` 等子视图上的写入）都抛 `UnsupportedOperationException`。它是新对象，不是原映射本身。

## 示例

**底层修改可见、视图与子视图都禁止写入**

<!-- doctest java/util/Collections/CollectionsJob013.java#unmodifiableSortedMap-view -->
```java
SortedMap<String, Integer> backingUSM = new TreeMap<>();
backingUSM.put("a", 1);
backingUSM.put("b", 2);
SortedMap<String, Integer> viewUSM = Collections.unmodifiableSortedMap(backingUSM);
backingUSM.put("c", 3);
System.out.println("view = " + viewUSM);
// => view = {a=1, b=2, c=3}
System.out.println("firstKey = " + viewUSM.firstKey());
// => firstKey = a
try {
    viewUSM.put("d", 4);
} catch (UnsupportedOperationException e) {
    System.out.println("put -> " + e.getClass().getSimpleName());
// => put -> UnsupportedOperationException
}
try {
    viewUSM.headMap("b").clear();
} catch (UnsupportedOperationException e) {
    System.out.println("headMap.clear -> " + e.getClass().getSimpleName());
// => headMap.clear -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#unmodifiableSortedMap}}

## 参见

- {{Jref java.util.Collections#unmodifiableNavigableMap}}：不可修改可导航映射视图
- {{Jref java.util.Collections#unmodifiableMap}}：不可修改映射视图
- {{Jref java.util.Collections#synchronizedSortedMap}}：同步有序映射视图
- [`Collections`](../index.md)：这个类型的全部成员
