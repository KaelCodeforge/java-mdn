---
title: next()
compat: java.util.ListIterator#next
---

# next()

```java
public abstract E next()
```

## 描述

`ListIterator` 的 **`next`** 返回列表中的下一个元素，并把游标位置向后移动一位。它可以重复调用以正向遍历列表，也可以和 {{Jref java.util.ListIterator#previous}} 交替调用来回移动。

交替调用 `next()` 与 `previous()` 会反复返回**同一个元素**：例如游标在元素 `a` 之前，`next()` 返回 `a` 并把游标移到 `a` 之后；紧接着 `previous()` 又把游标移回 `a` 之前并返回 `a`。每次 `next()` 返回的元素同时会成为后面 {{Jref java.util.ListIterator#set}} 与 {{Jref java.util.ListIterator#remove}} 的作用对象。

## 返回值

返回 `E`，即列表中位于游标之后的下一个元素；返回的是列表中持有的元素引用本身（如果元素是对象，不会复制）。游标到达列表末尾后没有下一个元素，此时调用会抛异常而不是返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 迭代已经没有下一个元素（游标在列表末尾） | `NoSuchElementException` |

## 示例

<!-- doctest java/util/ListIterator/ListIteratorJob075.java#next-basic -->
```java
{
    List<String> list = letters("a", "b", "c");
    ListIterator<String> it = list.listIterator();
    System.out.println("next() -> " + it.next());
// => next() -> a
    System.out.println("next() -> " + it.next());
// => next() -> b
    System.out.println("previous() 后 next() -> " + it.previous() + " / " + it.next());
// => previous() 后 next() -> b / b
    it.next();
    try {
        it.next();
    } catch (NoSuchElementException e) {
        System.out.println("走到末尾再 next() -> " + e.getClass().getSimpleName());
// => 走到末尾再 next() -> NoSuchElementException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ListIterator#next}}

## 参见

- {{Jref java.util.ListIterator#hasNext}}：调用前先判断有没有下一个元素
- {{Jref java.util.ListIterator#previous}}：反向遍历、返回前一个元素
- {{Jref java.util.ListIterator#set}}：替换 `next()` 刚返回的元素
- [`ListIterator`](../index.md) —— 这个接口的全部成员
