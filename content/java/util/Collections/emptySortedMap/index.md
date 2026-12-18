---
title: emptySortedMap()
compat: java.util.Collections#emptySortedMap
---

# emptySortedMap()

```java
public static final SortedMap<K, V> emptySortedMap()
```

## 描述

`Collections.emptySortedMap` 返回一个**不可变的有序空映射**（`SortedMap`），并且提供类型安全：返回类型是 `SortedMap<K, V>`，可以直接赋给任意具体键值类型的变量，不需要强转。这个映射可序列化。实现不必为每次调用新建对象，多次调用很可能返回同一个实例，不要依赖对象身份来区分。

## 返回值

返回 `SortedMap<K, V>`：不可变的有序空映射，`isEmpty()` 为 `true`、`size()` 为 `0`，任何 `get` 都返回 `null`，任何修改操作（如 `put`）都会抛 `UnsupportedOperationException`。需要按键取值的方法（如 `firstKey()`）在空映射上会抛 `NoSuchElementException`。

## 示例

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#emptySortedMap-basic -->
```java
{
    SortedMap<String, Integer> map = Collections.emptySortedMap();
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
        map.firstKey();
    } catch (NoSuchElementException e) {
        System.out.println("firstKey -> " + e.getClass().getSimpleName());
// => firstKey -> NoSuchElementException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#emptySortedMap}}

## 参见

- {{Jref java.util.Collections#emptyNavigableMap}}：带导航操作的有序空映射
- {{Jref java.util.Collections#emptyMap}}：普通的空映射
- {{Jref java.util.Collections#emptySortedSet}}：有序的空集合
- [`Collections`](../index.md)
