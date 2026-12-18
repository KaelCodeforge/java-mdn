---
title: previousIndex()
compat: java.util.ListIterator#previousIndex
---

# previousIndex()

```java
public abstract int previousIndex()
```

## 描述

`ListIterator` 的 **`previousIndex`** 返回**下一次调用 {{Jref java.util.ListIterator#previous}} 将会返回的元素的索引**；如果游标已经在列表开头、前面没有元素，则返回 `-1`。

它只查询游标位置，不移动游标。新建的迭代器游标在开头，`previousIndex()` 返回 `-1`；每调用一次 `next()` 下标加一；每调用一次 `previous()` 下标减一；调用 {{Jref java.util.ListIterator#add}} 时也会使下标加一。因此 `previousIndex()` 与 {{Jref java.util.ListIterator#nextIndex}} 始终相差 `1`（`previousIndex() == nextIndex() - 1`）。

## 返回值

返回 `int`：下一次 `previous()` 会返回的元素下标；游标位于开头时返回 `-1`。返回的是基本类型值，不涉及原对象身份。

## 示例

<!-- doctest java/util/ListIterator/ListIteratorJob075.java#previousIndex-basic -->
```java
{
    List<String> list = letters("a", "b", "c");
    ListIterator<String> it = list.listIterator();
    System.out.println("开始 previousIndex() -> " + it.previousIndex());
// => 开始 previousIndex() -> -1
    it.next();
    System.out.println("next() 一次后 previousIndex() -> " + it.previousIndex());
// => next() 一次后 previousIndex() -> 0
    it.next();
    System.out.println("next() 两次后 previousIndex() -> " + it.previousIndex());
// => next() 两次后 previousIndex() -> 1
    it.previous();
    System.out.println("previous() 一次后 previousIndex() -> " + it.previousIndex());
// => previous() 一次后 previousIndex() -> 0
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ListIterator#previousIndex}}

## 参见

- {{Jref java.util.ListIterator#nextIndex}}：下一个元素的下标
- {{Jref java.util.ListIterator#previous}}：按这个下标取值并移动游标
- [`ListIterator`](../index.md) —— 这个接口的全部成员
