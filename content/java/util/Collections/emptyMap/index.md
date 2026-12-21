---
title: emptyMap()
compat: java.util.Collections#emptyMap
---

# emptyMap()

```java
public static final Map<K, V> emptyMap()
```

## 描述

`Collections.emptyMap` 返回一个**不可变的空映射**，并且提供类型安全：返回类型是 `Map<K, V>`，可以直接赋给 `Map<String, Date>` 这类具体类型的变量，不需要强转。这个映射可序列化。

它和同名常量 `EMPTY_MAP` 开销相当，但常量是原始类型、不提供类型安全，日常应优先用这个方法。

## 返回值

返回 `Map<K, V>`：不可变的空映射，`isEmpty()` 为 `true`、`size()` 为 `0`，`get` 任何键都返回 `null`；任何修改操作（如 `put`）都会抛 `UnsupportedOperationException`。实现不必为每次调用新建对象，多次调用很可能返回同一个实例。

## 示例

<!-- doctest java/util/Collections/CollectionsMembers011.java#emptyMap-basic -->
```java
Map<String, Integer> emptyMap = Collections.emptyMap();
System.out.println("isEmpty -> " + emptyMap.isEmpty() + "，size -> " + emptyMap.size());
// => isEmpty -> true，size -> 0
System.out.println("get(\"x\") -> " + emptyMap.get("x") + "，containsKey -> " + emptyMap.containsKey("x"));
// => get("x") -> null，containsKey -> false
try {
    emptyMap.put("x", 1);
} catch (UnsupportedOperationException e) {
    System.out.println("put -> " + e.getClass().getSimpleName());
// => put -> UnsupportedOperationException
}

// ---------- 类页总览 ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#emptyMap}}

## 参见

- {{Jref java.util.Collections#EMPTY_MAP}}：原始类型的常量版本
- {{Jref java.util.Collections#emptyList}} / {{Jref java.util.Collections#emptySet}}：空列表与空集合
- [`Collections`](../index.md)
