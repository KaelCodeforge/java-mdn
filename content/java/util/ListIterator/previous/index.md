---
title: previous()
compat: java.util.ListIterator#previous
---

# previous()

```java
public abstract E previous()
```

## 描述

`ListIterator` 的 **`previous`** 返回列表中的前一个元素，并把游标位置向前移动一位。它可以重复调用以反向遍历列表，也可以和 {{Jref java.util.ListIterator#next}} 交替调用来回移动。

交替调用 `previous()` 与 `next()` 会反复返回**同一个元素**。每次 `previous()` 返回的元素同时会成为后面 {{Jref java.util.ListIterator#set}} 与 {{Jref java.util.ListIterator#remove}} 的作用对象。要返回整个列表的逆序，可以从 `list.listIterator(list.size())` 开始向前调用。

## 返回值

返回 `E`，即列表中位于游标之前的前一个元素；返回的是列表中持有的元素引用本身。游标到达列表开头后没有前一个元素，此时调用会抛异常而不是返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 迭代已经没有前一个元素（游标在列表开头） | `NoSuchElementException` |

## 示例

<!-- doctest java/util/ListIterator/ListIteratorJob075.java#previous-basic -->
```java
{
    List<String> list = letters("a", "b", "c");
    ListIterator<String> it = list.listIterator(list.size());
    System.out.println("从末尾往回 previous() -> " + it.previous());
// => 从末尾往回 previous() -> c
    System.out.println("再 previous() -> " + it.previous());
// => 再 previous() -> b
    System.out.println("改调 next() 返回同一元素 -> " + it.next());
// => 改调 next() 返回同一元素 -> b
    System.out.println("previous() 回到 \"b\" -> " + it.previous());
// => previous() 回到 "b" -> b
    System.out.println("再 previous() 回到 \"a\" -> " + it.previous());
// => 再 previous() 回到 "a" -> a
    try {
        it.previous();
    } catch (NoSuchElementException e) {
        System.out.println("走到开头再 previous() -> " + e.getClass().getSimpleName());
// => 走到开头再 previous() -> NoSuchElementException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ListIterator#previous}}

## 参见

- {{Jref java.util.ListIterator#hasPrevious}}：调用前先判断有没有前一个元素
- {{Jref java.util.ListIterator#next}}：正向遍历、返回下一个元素
- {{Jref java.util.ListIterator#set}}：替换 `previous()` 刚返回的元素
- [`ListIterator`](../index.md) —— 这个接口的全部成员
