---
title: emptyNavigableSet()
compat: java.util.Collections#emptyNavigableSet
---

# emptyNavigableSet()

```java
public static NavigableSet<E> emptyNavigableSet()
```

## 描述

`Collections.emptyNavigableSet` 返回一个**不可变的空可导航集合**（`NavigableSet`），并且提供类型安全：返回类型是 `NavigableSet<E>`，可以直接赋给任意具体元素类型的变量，不需要强转。这个集合可序列化。

## 返回值

返回 `NavigableSet<E>`：不可变的空集合，`isEmpty()` 为 `true`、`size()` 为 `0`，`contains` 任何元素都返回 `false`，任何修改操作（如 `add`）都会抛 `UnsupportedOperationException`。需要元素的导航方法（如 `first()`）在空集合上会抛 `NoSuchElementException`。实现不必为每次调用新建对象，多次调用很可能返回同一个实例，不要依赖对象身份来区分。

## 示例

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#emptyNavigableSet-basic -->
```java
{
    NavigableSet<String> set = Collections.emptyNavigableSet();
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

{{Compat java.util.Collections#emptyNavigableSet}}

## 参见

- {{Jref java.util.Collections#emptySortedSet}}：不带导航操作的有序空集合
- {{Jref java.util.Collections#emptyNavigableMap}}：可导航的空映射
- {{Jref java.util.Collections#emptySet}}：普通的空集合
- [`Collections`](../index.md)
