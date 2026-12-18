---
title: peekLast()
compat: java.util.LinkedList#peekLast
---

# peekLast()

```java
public E peekLast()
```

## 描述

`LinkedList.peekLast` 返回链表的最后一个元素，但不会移除它；链表为空时返回 `null`。它是 `Deque` 接口的查询方法，与 `getLast()` 相比，空链表时不会抛异常。

## 返回值

返回 `E`：链表的最后一个元素，元素保留在链表中；链表为空时返回 `null`。

## 示例

**返回最后一个元素；空链表返回 `null`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#peekLast -->
```java
System.out.println("peekLast(): " + peekable2.peekLast() + "，空列表: " + new LinkedList<String>().peekLast());
// => peekLast(): 乙，空列表: null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#peekLast}}

## 参见

- {{Jref java.util.LinkedList#peekFirst}}：查看第一个元素
- {{Jref java.util.LinkedList#peek}}：查看头部元素
- {{Jref java.util.LinkedList#getLast}}：空链表时抛异常的尾部查询
- {{Jref java.util.LinkedList#offerLast}}：在尾部插入元素
- [`LinkedList`](../index.md)：这个类型的全部成员
