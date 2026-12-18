---
title: hasPrevious()
compat: java.util.ListIterator#hasPrevious
---

# hasPrevious()

```java
public abstract boolean hasPrevious()
```

## 描述

`ListIterator` 的 **`hasPrevious`** 在**向后遍历**时回答「前面还有元素吗」：如果接下来调用 {{Jref java.util.ListIterator#previous}} 会返回一个元素而不是抛异常，就返回 `true`。

它只查询、不移动游标。刚开始迭代、游标位于列表开头（`previousIndex() == -1`）时返回 `false`；只要调用过 {{Jref java.util.ListIterator#next}} 让游标向后移动，前面就有元素，返回 `true`。

## 返回值

返回 `boolean`：游标前面还有元素时为 `true`，否则为 `false`。返回的是基本类型值，不涉及原对象身份。

## 示例

<!-- doctest java/util/ListIterator/ListIteratorJob075.java#hasPrevious-basic -->
```java
{
    List<String> list = letters("a", "b");
    ListIterator<String> it = list.listIterator();
    System.out.println("开始 hasPrevious() -> " + it.hasPrevious());
// => 开始 hasPrevious() -> false
    it.next();
    System.out.println("next() 一次后 hasPrevious() -> " + it.hasPrevious());
// => next() 一次后 hasPrevious() -> true
    it.previous();
    System.out.println("previous() 回来后 hasPrevious() -> " + it.hasPrevious());
// => previous() 回来后 hasPrevious() -> false
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ListIterator#hasPrevious}}

## 参见

- {{Jref java.util.ListIterator#previous}}：返回前一个元素
- {{Jref java.util.ListIterator#hasNext}}：向前遍历时是否有下一个元素
- {{Jref java.util.ListIterator#previousIndex}}：前一个元素的下标
- [`ListIterator`](../index.md) —— 这个接口的全部成员
