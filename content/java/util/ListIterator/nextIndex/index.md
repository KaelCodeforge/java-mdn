---
title: nextIndex()
compat: java.util.ListIterator#nextIndex
---

# nextIndex()

```java
public abstract int nextIndex()
```

## 描述

`ListIterator` 的 **`nextIndex`** 返回**下一次调用 {{Jref java.util.ListIterator#next}} 将会返回的元素的索引**；如果游标已经在列表末尾、后面没有元素，则返回列表的长度。

它只查询游标位置，不移动游标。新建的迭代器游标在开头，`nextIndex()` 返回 `0`；每调用一次 `next()` 下标加一；每调用一次 `previous()` 下标减一；调用 {{Jref java.util.ListIterator#add}} 时也会使下标加一。因此 `nextIndex()` 与 {{Jref java.util.ListIterator#previousIndex}} 始终相差 `1`（`previousIndex() == nextIndex() - 1`）。

## 返回值

返回 `int`：下一次 `next()` 会返回的元素下标；游标位于末尾时返回列表的 `size()`。返回的是基本类型值，不涉及原对象身份。

## 示例

<!-- doctest java/util/ListIterator/ListIteratorJob075.java#nextIndex-basic -->
```java
{
    List<String> list = letters("a", "b", "c");
    ListIterator<String> it = list.listIterator();
    System.out.println("开始 nextIndex() -> " + it.nextIndex());
// => 开始 nextIndex() -> 0
    it.next();
    System.out.println("next() 一次后 nextIndex() -> " + it.nextIndex());
// => next() 一次后 nextIndex() -> 1
    it.next();
    it.next();
    System.out.println("走到末尾 nextIndex() -> " + it.nextIndex()
            + "，列表 size -> " + list.size());
// => 走到末尾 nextIndex() -> 3，列表 size -> 3
    ListIterator<String> atEnd = list.listIterator(list.size());
    System.out.println("从末尾位置构造 nextIndex() -> " + atEnd.nextIndex());
// => 从末尾位置构造 nextIndex() -> 3
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ListIterator#nextIndex}}

## 参见

- {{Jref java.util.ListIterator#previousIndex}}：前一个元素的下标
- {{Jref java.util.ListIterator#next}}：按这个下标取值并移动游标
- [`ListIterator`](../index.md) —— 这个接口的全部成员
