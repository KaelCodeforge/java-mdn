---
title: remove()
compat: java.util.ListIterator#remove
---

# remove()

```java
public abstract void remove()
```

## 描述

`ListIterator` 的 **`remove`** 从列表中删除**最近一次调用 {{Jref java.util.ListIterator#next}} 或 {{Jref java.util.ListIterator#previous}} 返回的那个元素**。这是一个可选操作。注意它按「最后返回的元素」定位，而不是按游标位置。

每次调用 `next()` 或 `previous()` 之后，`remove()` 只能调用**一次**：删除之后必须先再调用 `next()` 或 `previous()` 才能再次删除。而且如果在上次 `next()` / `previous()` 之后调用过 {{Jref java.util.ListIterator#add}}，就不能再调用 `remove()`。删除后游标位置保持不变，`nextIndex()` 与 `previousIndex()` 反映新的列表。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个列表迭代器不支持 `remove` 操作 | `UnsupportedOperationException` |
| 既没有调用过 `next()` 也没有调用过 `previous()`，或者在上次调用它们之后已经调用过 `remove()` 或 `add()` | `IllegalStateException` |

## 示例

<!-- doctest java/util/ListIterator/ListIteratorJob075.java#remove-basic -->
```java
{
    List<String> list = letters("a", "b", "c");
    ListIterator<String> it = list.listIterator();
    it.next();
    it.remove();
    System.out.println("next() 后 remove() -> " + list);
// => next() 后 remove() -> [b, c]
    it.next();
    it.previous();
    it.remove();
    System.out.println("previous() 后 remove() 删的是刚返回的元素 -> " + list);
// => previous() 后 remove() 删的是刚返回的元素 -> [c]
    try {
        it.remove();
    } catch (IllegalStateException e) {
        System.out.println("连续 remove() -> " + e.getClass().getSimpleName());
// => 连续 remove() -> IllegalStateException
    }
    ListIterator<String> fresh = letters("a").listIterator();
    try {
        fresh.remove();
    } catch (IllegalStateException e) {
        System.out.println("没调用 next/previous 就 remove() -> " + e.getClass().getSimpleName());
// => 没调用 next/previous 就 remove() -> IllegalStateException
    }
    List<String> fixed = Collections.unmodifiableList(letters("x"));
    ListIterator<String> fixedIt = fixed.listIterator();
    fixedIt.next();
    try {
        fixedIt.remove();
    } catch (UnsupportedOperationException e) {
        System.out.println("不可修改列表 remove() -> " + e.getClass().getSimpleName());
// => 不可修改列表 remove() -> UnsupportedOperationException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ListIterator#remove}}

## 参见

- {{Jref java.util.ListIterator#next}} 与 {{Jref java.util.ListIterator#previous}}：确定要删除哪个元素
- {{Jref java.util.ListIterator#set}}：替换最后返回的元素而不是删除
- {{Jref java.util.ListIterator#add}}：插入新元素
- [`ListIterator`](../index.md) —— 这个接口的全部成员
