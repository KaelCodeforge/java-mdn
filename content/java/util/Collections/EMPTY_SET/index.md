---
title: EMPTY_SET
compat: java.util.Collections#EMPTY_SET
---

# EMPTY_SET

```java
public static final Set EMPTY_SET
```

## 描述

`Collections.EMPTY_SET` 是一个**不可变、可序列化的空集合**常量。它和 `emptySet()` 拿到的是同一个空集合，但字段是原始类型 `Set`，取用时需要强转或承受未检查警告；需要类型安全时优先用 `emptySet()`。

## 字段值

类型 `Set`，静态 `final` 字段，值是空集合：`isEmpty()` 为 `true`、`size()` 为 `0`，`contains` 任何元素都返回 `false`，任何修改操作（如 `add`）都抛 `UnsupportedOperationException`。集合本身可序列化。

## 示例

<!-- doctest java/util/Collections/CollectionsMembers011.java#EMPTY_SET-basic -->
```java
System.out.println("EMPTY_SET.isEmpty() -> " + Collections.EMPTY_SET.isEmpty());
// => EMPTY_SET.isEmpty() -> true
System.out.println("EMPTY_SET.size() -> " + Collections.EMPTY_SET.size());
// => EMPTY_SET.size() -> 0
System.out.println("EMPTY_SET.contains(\"x\") -> " + Collections.EMPTY_SET.contains("x"));
// => EMPTY_SET.contains("x") -> false
try {
    Collections.EMPTY_SET.add("x");
} catch (UnsupportedOperationException e) {
    System.out.println("EMPTY_SET.add -> " + e.getClass().getSimpleName());
// => EMPTY_SET.add -> UnsupportedOperationException
}

// ---------- addAll ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#EMPTY_SET}}

## 参见

- {{Jref java.util.Collections#emptySet}}
- {{Jref java.util.Collections#EMPTY_LIST}} / {{Jref java.util.Collections#EMPTY_MAP}}：另外两个空集合常量
- [`Collections`](../index.md)
