---
title: emptyNavigableMap()
compat: java.util.Collections#emptyNavigableMap
---

# emptyNavigableMap()

```java
public static final NavigableMap<K, V> emptyNavigableMap()
```

## 描述

`Collections.emptyNavigableMap` 返回一个**不可变的空可导航映射**（`NavigableMap`），并且提供类型安全：返回类型是 `NavigableMap<K, V>`，可以直接赋给任意具体键值类型的变量，不需要强转。这个映射可序列化。

## 返回值

返回 `NavigableMap<K, V>`：不可变的空映射，`isEmpty()` 为 `true`、`size()` 为 `0`，任何 `get` 都返回 `null`，任何修改操作（如 `put`）都会抛 `UnsupportedOperationException`。需要首尾元素的导航方法（如 `firstEntry()`）在空映射上会抛 `NoSuchElementException`。实现不必为每次调用新建对象，多次调用很可能返回同一个实例，不要依赖对象身份来区分。

## 示例

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#emptyNavigableMap-basic -->
```java
{
    NavigableMap<String, Integer> map = Collections.emptyNavigableMap();
    System.out.println("isEmpty -> " + map.isEmpty() + ", size -> " + map.size());
// => isEmpty -> true, size -> 0
    System.out.println("get -> " + map.get("a"));
// => get -> null
    try {
        map.put("a", 1);
    } catch (UnsupportedOperationException e) {
        System.out.println("put -> " + e.getClass().getSimpleName());
// => put -> UnsupportedOperationException
    }
    try {
        map.firstEntry();
    } catch (NoSuchElementException e) {
        System.out.println("firstEntry -> " + e.getClass().getSimpleName());
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#emptyNavigableMap}}

## 参见

- {{Jref java.util.Collections#emptySortedMap}}：不带导航操作的有序空映射
- {{Jref java.util.Collections#emptyNavigableSet}}：可导航的空集合
- {{Jref java.util.Collections#emptyMap}}：普通的空映射
- [`Collections`](../index.md)
