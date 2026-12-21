---
title: peekFirst()
compat: java.util.LinkedList#peekFirst
---

# peekFirst()

```java
public E peekFirst()
```

## 描述

`LinkedList.peekFirst` 返回链表的第一个元素，但不会移除它；链表为空时返回 `null`。它是 `Deque` 接口的查询方法，与 `getFirst()` 相比，空链表时不会抛异常。

## 返回值

返回 `E`：链表的第一个元素，元素保留在链表中；链表为空时返回 `null`。

## 示例

**返回第一个元素；空链表返回 `null`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#peekFirst -->
```java
LinkedList<String> peekable2 = new LinkedList<String>(Arrays.asList("甲", "乙"));
System.out.println("peekFirst(): " + peekable2.peekFirst() + "，空列表: " + new LinkedList<String>().peekFirst());
// => peekFirst(): 甲，空列表: null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#peekFirst}}

## 参见

- {{Jref java.util.LinkedList#peek}}：同语义的 <code>Queue</code> 版本
- {{Jref java.util.LinkedList#peekLast}}：查看最后一个元素
- {{Jref java.util.LinkedList#getFirst}}：空链表时抛异常的头部查询
- {{Jref java.util.LinkedList#offerFirst}}：在头部插入元素
- [`LinkedList`](../index.md)：这个类型的全部成员
