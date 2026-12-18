---
title: emptyListIterator()
compat: java.util.Collections#emptyListIterator
---

# emptyListIterator()

`Collections.emptyListIterator` 返回一个**没有任何元素的列表迭代器**（`ListIterator<T>`）。它的各项操作行为都是明确定义的：`hasNext()` 与 `hasPrevious()` 始终为 `false`；`next()` 与 `previous()` 始终抛 `NoSuchElementException`；`remove()` 与 `set` 始终抛 `IllegalStateException`；`add` 始终抛 `UnsupportedOperationException`；`nextIndex()` 始终返回 `0`；`previousIndex()` 始终返回 `-1`。实现允许（但不要求）多次调用返回同一个对象。

```java
public static ListIterator<T> emptyListIterator()
```

## 返回值

返回 `ListIterator<T>`：空列表迭代器，具体行为见定义段：没有可遍历的元素，查询下标固定为 `nextIndex() == 0`、`previousIndex() == -1`，修改操作按当前状态分别抛 `NoSuchElementException`、`IllegalStateException` 或 `UnsupportedOperationException`。

## 示例

<!-- doctest java/util/Collections/CollectionsMembers011.java#emptyListIterator-basic -->
```java
ListIterator<String> listIterator = Collections.emptyListIterator();
System.out.println("hasNext -> " + listIterator.hasNext() + "，hasPrevious -> " + listIterator.hasPrevious());
// => hasNext -> false，hasPrevious -> false
System.out.println("nextIndex -> " + listIterator.nextIndex() + "，previousIndex -> " + listIterator.previousIndex());
// => nextIndex -> 0，previousIndex -> -1
try {
    listIterator.next();
} catch (NoSuchElementException e) {
    System.out.println("next -> " + e.getClass().getSimpleName());
// => next -> NoSuchElementException
}
try {
    listIterator.previous();
} catch (NoSuchElementException e) {
    System.out.println("previous -> " + e.getClass().getSimpleName());
// => previous -> NoSuchElementException
}
try {
    listIterator.remove();
} catch (IllegalStateException e) {
    System.out.println("remove -> " + e.getClass().getSimpleName());
// => remove -> IllegalStateException
}
try {
    listIterator.set("x");
} catch (IllegalStateException e) {
    System.out.println("set -> " + e.getClass().getSimpleName());
// => set -> IllegalStateException
}
try {
    listIterator.add("x");
} catch (UnsupportedOperationException e) {
    System.out.println("add -> " + e.getClass().getSimpleName());
// => add -> UnsupportedOperationException
}

// ---------- emptyMap ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#emptyListIterator}}

## 参见

- {{Jref java.util.Collections#emptyIterator}}
- {{Jref java.util.Collections#emptyList}}
- [`ListIterator`](../ListIterator/index.md)
- [`Collections`](../index.md)
