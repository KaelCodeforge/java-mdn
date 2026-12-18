---
title: EMPTY_MAP
compat: java.util.Collections#EMPTY_MAP
---

# EMPTY_MAP

```java
public static final Map EMPTY_MAP
```

## 描述

`Collections.EMPTY_MAP` 是一个**不可变、可序列化的空映射**常量。它和 `emptyMap()` 拿到的是同一个空映射，但字段是原始类型 `Map`，取用时需要强转或承受未检查警告；需要类型安全时优先用 `emptyMap()`。

## 字段值

类型 `Map`，静态 `final` 字段，值是空映射：`isEmpty()` 为 `true`、`size()` 为 `0`，`get` 任何键都返回 `null`，任何修改操作（如 `put`）都抛 `UnsupportedOperationException`。映射本身可序列化。

## 示例

<!-- doctest java/util/Collections/CollectionsMembers011.java#EMPTY_MAP-basic -->
```java
System.out.println("EMPTY_MAP.isEmpty() -> " + Collections.EMPTY_MAP.isEmpty());
// => EMPTY_MAP.isEmpty() -> true
System.out.println("EMPTY_MAP.size() -> " + Collections.EMPTY_MAP.size());
// => EMPTY_MAP.size() -> 0
System.out.println("EMPTY_MAP.get(\"k\") -> " + Collections.EMPTY_MAP.get("k"));
// => EMPTY_MAP.get("k") -> null
System.out.println("EMPTY_MAP.containsKey(\"k\") -> " + Collections.EMPTY_MAP.containsKey("k"));
// => EMPTY_MAP.containsKey("k") -> false
try {
    Collections.EMPTY_MAP.put("k", "v");
} catch (UnsupportedOperationException e) {
    System.out.println("EMPTY_MAP.put -> " + e.getClass().getSimpleName());
// => EMPTY_MAP.put -> UnsupportedOperationException
}

// ---------- EMPTY_SET ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#EMPTY_MAP}}

## 参见

- {{Jref java.util.Collections#emptyMap}}：类型安全的泛型版本
- {{Jref java.util.Collections#EMPTY_LIST}} / {{Jref java.util.Collections#EMPTY_SET}}：另外两个空集合常量
- [`Collections`](../index.md)
