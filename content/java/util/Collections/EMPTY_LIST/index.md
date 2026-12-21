---
title: EMPTY_LIST
compat: java.util.Collections#EMPTY_LIST
---

# EMPTY_LIST

```java
public static final List EMPTY_LIST
```

## 描述

`Collections.EMPTY_LIST` 是一个**不可变、可序列化的空列表**常量。它和 `emptyList()` 拿到的是同一个空列表，但字段是原始类型 `List`，取用时需要强转或承受未检查警告；需要类型安全时优先用 `emptyList()`。

## 字段值

类型 `List`，静态 `final` 字段，值是空列表：`isEmpty()` 为 `true`、`size()` 为 `0`，任何修改操作（如 `add`）都抛 `UnsupportedOperationException`。列表本身可序列化。

## 示例

<!-- doctest java/util/Collections/CollectionsMembers011.java#EMPTY_LIST-basic -->
```java
System.out.println("EMPTY_LIST.isEmpty() -> " + Collections.EMPTY_LIST.isEmpty());
// => EMPTY_LIST.isEmpty() -> true
System.out.println("EMPTY_LIST.size() -> " + Collections.EMPTY_LIST.size());
// => EMPTY_LIST.size() -> 0
System.out.println("EMPTY_LIST.contains(\"x\") -> " + Collections.EMPTY_LIST.contains("x"));
// => EMPTY_LIST.contains("x") -> false
try {
    Collections.EMPTY_LIST.add("x");
} catch (UnsupportedOperationException e) {
    System.out.println("EMPTY_LIST.add -> " + e.getClass().getSimpleName());
// => EMPTY_LIST.add -> UnsupportedOperationException
}

// ---------- EMPTY_MAP ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#EMPTY_LIST}}

## 参见

- {{Jref java.util.Collections#emptyList}}：类型安全的泛型版本
- {{Jref java.util.Collections#EMPTY_MAP}} / {{Jref java.util.Collections#EMPTY_SET}}：另外两个空集合常量
- [`Collections`](../index.md)
