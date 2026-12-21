---
title: getFirst()
compat: java.util.LinkedList#getFirst
---

# getFirst()

```java
public E getFirst()
```

## 描述

`LinkedList.getFirst` 返回链表的第一个元素，但不移除它。它等价于 `element()`，也是 `Deque` 接口用来查询队首的方法；链表为空时抛出 `NoSuchElementException`。

## 返回值

返回 `E`：链表的第一个元素（允许为 `null` 这种元素值，但不能通过它区分空链表）。调用后链表内容不变；链表为空时抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 链表为空 | `NoSuchElementException` |

## 示例

**返回头部元素**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#getFirst -->
```java
LinkedList<String> ends = new LinkedList<String>(Arrays.asList("甲", "乙", "丙"));
System.out.println("getFirst(): " + ends.getFirst());
// => getFirst(): 甲
```
<!-- /doctest -->

**空链表抛出 `NoSuchElementException`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#getFirst-empty -->
```java
try {
    new LinkedList<String>().getFirst();
} catch (NoSuchElementException e) {
    System.out.println("空列表 getFirst(): " + e.getClass().getSimpleName());
// => 空列表 getFirst(): NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#getFirst}}

## 参见

- {{Jref java.util.LinkedList#peekFirst}}：空链表时返回 <code>null</code> 的头部查询
- {{Jref java.util.LinkedList#element}}：同样返回头部元素
- {{Jref java.util.LinkedList#getLast}}：读取最后一个元素
- {{Jref java.util.LinkedList#addFirst}}：在头部插入元素
- [`LinkedList`](../index.md)：这个类型的全部成员
