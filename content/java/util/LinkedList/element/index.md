---
title: element()
compat: java.util.LinkedList#element
---

# element()

```java
public E element()
```

## 描述

`LinkedList.element` 返回链表的头部（第一个元素），但不会把它移除。它等价于 `getFirst()`，是 `Queue` 接口的约定：队列为空时不像 `peek()` 那样返回 `null`，而是抛出 `NoSuchElementException`。

## 返回值

返回 `E`：链表的第一个元素。元素仍留在链表中，调用后链表内容不变；链表为空时不会返回 `null`，而是抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 链表为空 | `NoSuchElementException` |

## 示例

**返回头部元素且不移除**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#element-head -->
```java
LinkedList<String> head = new LinkedList<String>(Arrays.asList("甲", "乙"));
System.out.println("element(): " + head.element() + "，调用后列表: " + head);
// => element(): 甲，调用后列表: [甲, 乙]
```
<!-- /doctest -->

**空链表抛出 `NoSuchElementException`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#element-empty -->
```java
try {
    new LinkedList<String>().element();
} catch (NoSuchElementException e) {
    System.out.println("空列表 element(): " + e.getClass().getSimpleName());
// => 空列表 element(): NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#element}}

## 参见

- {{Jref java.util.LinkedList#peek}}：空链表时返回 <code>null</code> 的头部查询
- {{Jref java.util.LinkedList#getFirst}}：同样返回第一个元素
- {{Jref java.util.LinkedList#remove}}：取出并移除头部元素
- [`LinkedList`](../index.md)：这个类型的全部成员
