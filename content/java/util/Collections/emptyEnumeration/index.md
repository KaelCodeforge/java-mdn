---
title: emptyEnumeration()
compat: java.util.Collections#emptyEnumeration
---

# emptyEnumeration()

```java
public static Enumeration<T> emptyEnumeration()
```

## 描述

`Collections.emptyEnumeration` 返回一个**没有任何元素的枚举**（`Enumeration<T>`）。更准确地说：它的 `hasMoreElements()` 始终返回 `false`，`nextElement()` 始终抛 `NoSuchElementException`。实现允许（但不要求）多次调用返回同一个对象。

## 返回值

返回 `Enumeration<T>`：空枚举。`hasMoreElements()` 始终为 `false`，调用 `nextElement()` 会抛 `NoSuchElementException`。没有元素可返回，因此不会返回 `null`。

## 示例

<!-- doctest java/util/Collections/CollectionsMembers011.java#emptyEnumeration-basic -->
```java
Enumeration<String> enumeration = Collections.emptyEnumeration();
System.out.println("hasMoreElements -> " + enumeration.hasMoreElements());
// => hasMoreElements -> false
try {
    enumeration.nextElement();
} catch (NoSuchElementException e) {
    System.out.println("nextElement -> " + e.getClass().getSimpleName());
// => nextElement -> NoSuchElementException
}

// ---------- emptyIterator ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#emptyEnumeration}}

## 参见

- {{Jref java.util.Collections#emptyIterator}}
- {{Jref java.util.Collections#emptyList}}
- [`Enumeration`](../../Enumeration/)
- [`Collections`](../index.md)
