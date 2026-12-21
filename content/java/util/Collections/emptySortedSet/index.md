---
title: emptySortedSet()
compat: java.util.Collections#emptySortedSet
---

# emptySortedSet()

```java
public static SortedSet<E> emptySortedSet()
```

## 描述

`Collections.emptySortedSet` 返回一个**不可变的有序空集合**（`SortedSet`），并且提供类型安全：返回类型是 `SortedSet<E>`，可以直接赋给任意具体元素类型的变量，不需要强转。这个集合可序列化。实现不必为每次调用新建对象，多次调用很可能返回同一个实例，不要依赖对象身份来区分。

## 返回值

返回 `SortedSet<E>`：不可变的有序空集合，`isEmpty()` 为 `true`、`size()` 为 `0`，`contains` 任何元素都返回 `false`，任何修改操作（如 `add`）都会抛 `UnsupportedOperationException`。需要元素的方法（如 `first()`）在空集合上会抛 `NoSuchElementException`。

## 示例

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#emptySortedSet-basic -->
```java
{
    SortedSet<String> set = Collections.emptySortedSet();
    System.out.println("isEmpty -> " + set.isEmpty() + ", size -> " + set.size());
// => isEmpty -> true, size -> 0
    System.out.println("contains -> " + set.contains("a"));
// => contains -> false
    try {
        set.add("a");
    } catch (UnsupportedOperationException e) {
        System.out.println("add -> " + e.getClass().getSimpleName());
// => add -> UnsupportedOperationException
    }
    try {
        set.first();
    } catch (NoSuchElementException e) {
        System.out.println("first -> " + e.getClass().getSimpleName());
// => first -> NoSuchElementException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#emptySortedSet}}

## 参见

- {{Jref java.util.Collections#emptyNavigableSet}}：带导航操作的有序空集合
- {{Jref java.util.Collections#emptySet}}：普通的空集合
- {{Jref java.util.Collections#emptySortedMap}}：有序的空映射
- [`Collections`](../index.md)
