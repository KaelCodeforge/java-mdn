---
title: getLast()
compat: java.util.LinkedList#getLast
---

# getLast()

```java
public E getLast()
```

## 描述

`LinkedList.getLast` 返回链表的最后一个元素，但不移除它。它是 `Deque` 接口查询队尾的方法；链表为空时抛出 `NoSuchElementException`。

## 返回值

返回 `E`：链表的最后一个元素。调用后链表内容不变；链表为空时抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 链表为空 | `NoSuchElementException` |

## 示例

**返回尾部元素**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#getLast -->
```java
System.out.println("getLast(): " + ends.getLast());
// => getLast(): 丙
```
<!-- /doctest -->

**空链表抛出 `NoSuchElementException`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#getLast-empty -->
```java
try {
    new LinkedList<String>().getLast();
} catch (NoSuchElementException e) {
    System.out.println("空列表 getLast(): " + e.getClass().getSimpleName());
// => 空列表 getLast(): NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#getLast}}

## 参见

- {{Jref java.util.LinkedList#peekLast}}：空链表时返回 <code>null</code> 的尾部查询
- {{Jref java.util.LinkedList#getFirst}}：读取第一个元素
- {{Jref java.util.LinkedList#addLast}}：在尾部追加元素
- {{Jref java.util.LinkedList#removeLast}}：移除并返回最后一个元素
- [`LinkedList`](../index.md)：这个类型的全部成员
