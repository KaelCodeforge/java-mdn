---
title: emptySet()
compat: java.util.Collections#emptySet
---

# emptySet()

```java
public static final Set<T> emptySet()
```

## 描述

`Collections.emptySet` 返回一个**不可变的空集合**，并且提供类型安全：返回类型是 `Set<T>`，可以放进任何期望 `Set<具体类型>` 的位置，不需要强转。这个集合可序列化。与同名的常量字段 `EMPTY_SET` 不同，这个方法是泛型的；它和常量 `EMPTY_SET` 开销相当，但常量不提供类型安全，日常应优先用这个方法。实现不必为每次调用新建集合对象，多次调用很可能返回同一个实例，不要依赖对象身份来区分。

## 返回值

返回 `Set<T>`：不可变的空集合，`isEmpty()` 为 `true`、`size()` 为 `0`，`contains` 任何元素都返回 `false`，任何修改操作（如 `add`）都会抛 `UnsupportedOperationException`。

## 示例

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#emptySet-basic -->
```java
{
    Set<String> set = Collections.emptySet();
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
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#emptySet}}

## 参见

- {{Jref java.util.Collections#EMPTY_SET}}：原始类型的常量版本
- {{Jref java.util.Collections#emptyList}} / {{Jref java.util.Collections#emptyMap}}：空列表与空映射
- {{Jref java.util.Collections#emptySortedSet}} / {{Jref java.util.Collections#emptyNavigableSet}}：有序与可导航的空集合
- [`Collections`](../index.md)
