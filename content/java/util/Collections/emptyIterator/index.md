---
title: emptyIterator()
compat: java.util.Collections#emptyIterator
---

# emptyIterator()

```java
public static Iterator<T> emptyIterator()
```

## 描述

`Collections.emptyIterator` 返回一个**没有任何元素的迭代器**（`Iterator<T>`）。更准确地说：`hasNext()` 始终返回 `false`，`next()` 始终抛 `NoSuchElementException`，`remove()` 始终抛 `IllegalStateException`。实现允许（但不要求）多次调用返回同一个对象。

## 返回值

返回 `Iterator<T>`：空迭代器。`hasNext()` 始终为 `false`；`next()` 抛 `NoSuchElementException`；`remove()` 抛 `IllegalStateException`。

## 示例

<!-- doctest java/util/Collections/CollectionsMembers011.java#emptyIterator-basic -->
```java
Iterator<String> iterator = Collections.emptyIterator();
System.out.println("hasNext -> " + iterator.hasNext());
// => hasNext -> false
try {
    iterator.next();
} catch (NoSuchElementException e) {
    System.out.println("next -> " + e.getClass().getSimpleName());
// => next -> NoSuchElementException
}
try {
    iterator.remove();
} catch (IllegalStateException e) {
    System.out.println("remove -> " + e.getClass().getSimpleName());
// => remove -> IllegalStateException
}

// ---------- emptyList ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#emptyIterator}}

## 参见

- {{Jref java.util.Collections#emptyListIterator}}
- {{Jref java.util.Collections#emptyEnumeration}}
- [`Iterator`](../../Iterator/)
- [`Collections`](../index.md)
