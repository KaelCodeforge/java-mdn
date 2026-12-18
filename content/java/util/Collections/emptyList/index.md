---
title: emptyList()
compat: java.util.Collections#emptyList
---

# emptyList()

```java
public static final List<T> emptyList()
```

## 描述

`Collections.emptyList` 返回一个**不可变的空列表**，并且提供类型安全：返回类型是 `List<T>`，可以放进任何期望 `List<具体类型>` 的位置，不需要强转。这个列表可序列化。

它和同名常量 `EMPTY_LIST` 开销相当，但常量是原始类型、不提供类型安全，日常应优先用这个方法。

## 返回值

返回 `List<T>`：不可变的空列表，`isEmpty()` 为 `true`、`size()` 为 `0`；任何修改操作（如 `add`）都会抛 `UnsupportedOperationException`。实现不必为每次调用新建列表对象，多次调用很可能返回同一个实例，所以不要依赖对象身份来区分。

## 示例

<!-- doctest java/util/Collections/CollectionsMembers011.java#emptyList-basic -->
```java
List<String> emptyList = Collections.emptyList();
System.out.println("isEmpty -> " + emptyList.isEmpty() + "，size -> " + emptyList.size());
// => isEmpty -> true，size -> 0
System.out.println("new ArrayList<>(emptyList).isEmpty -> " + new ArrayList<String>(emptyList).isEmpty());
// => new ArrayList<>(emptyList).isEmpty -> true
try {
    emptyList.add("x");
} catch (UnsupportedOperationException e) {
    System.out.println("add -> " + e.getClass().getSimpleName());
// => add -> UnsupportedOperationException
}
try {
    emptyList.addAll(Arrays.asList("x"));
} catch (UnsupportedOperationException e) {
    System.out.println("addAll -> " + e.getClass().getSimpleName());
// => addAll -> UnsupportedOperationException
}

// ---------- emptyListIterator ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#emptyList}}

## 参见

- {{Jref java.util.Collections#EMPTY_LIST}}：原始类型的常量版本
- {{Jref java.util.Collections#emptySet}} / {{Jref java.util.Collections#emptyMap}}：空集合与空映射
- [`Collections`](../index.md)
