---
title: peek()
compat: java.util.LinkedList#peek
---

# peek()

```java
public E peek()
```

## 描述

`LinkedList.peek` 返回链表的头部（第一个元素），但不会移除它。它是 `Queue` 接口的查询方法：与 `element()` 不同，链表为空时它不抛异常，而是返回 `null`。

返回 `null` 既可能是链表为空，也可能是第一个元素本身就是 `null`；需要区分时可以先检查 `isEmpty()` 或 `size()`。

## 返回值

返回 `E`：链表的第一个元素，元素保留在链表中；链表为空时返回 `null`。

## 示例

**返回头部元素且不移除；空链表返回 `null`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#peek -->
```java
LinkedList<String> peekable = new LinkedList<String>(Arrays.asList("甲", "乙"));
System.out.println("peek(): " + peekable.peek() + "，调用后内容: " + peekable);
// => peek(): 甲，调用后内容: [甲, 乙]
System.out.println("空列表 peek(): " + new LinkedList<String>().peek());
// => 空列表 peek(): null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#peek}}

## 参见

- {{Jref java.util.LinkedList#element}}：空链表时抛异常的头部查询
- {{Jref java.util.LinkedList#peekFirst}}：同语义的 <code>Deque</code> 版本
- {{Jref java.util.LinkedList#peekLast}}：查看尾部元素
- {{Jref java.util.LinkedList#poll}}：取出并移除头部元素
- [`LinkedList`](../index.md)：这个类型的全部成员
