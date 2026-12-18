---
title: poll()
compat: java.util.LinkedList#poll
---

# poll()

```java
public E poll()
```

## 描述

检索并移除列表的头部（第一个元素）。它实现 `Queue.poll` 的语义：**列表为空时返回 `null`，不抛异常**，适合做队列出队。

与 `remove()` 的区别只在空列表：`poll()` 给 `null`，`remove()` 抛 `NoSuchElementException`。在 `LinkedList` 里它相当于 `pollFirst()`，也就是移除并返回第一个节点。

由于 `LinkedList` 允许存 `null` 元素，返回 `null` 时既可能是列表为空，也可能是头部元素本身就是 `null`；要区分时先用 `isEmpty()` 判断。

## 返回值

返回被移除的头部元素；列表为空时返回 `null`。

## 示例

<!-- doctest java/util/LinkedList/LinkedListJob31.java#poll-basic -->
```java
LinkedList<String> queue = new LinkedList<>(Arrays.asList("a", "b", "c"));
System.out.println("poll() = " + queue.poll());
// => poll() = a
System.out.println("poll() 之后的列表 = " + queue);
// => poll() 之后的列表 = [b, c]
System.out.println("再 poll() = " + queue.poll());
// => 再 poll() = b
System.out.println("再 poll() = " + queue.poll());
// => 再 poll() = c
System.out.println("空列表 poll() = " + queue.poll());
// => 空列表 poll() = null
System.out.println("列表仍为空 = " + queue.isEmpty());
// => 列表仍为空 = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#poll}}

## 参见

- {{Jref java.util.LinkedList#pollFirst}}：同样移除并返回第一个元素
- {{Jref java.util.LinkedList#peek}}：只看不取，空列表返回 `null`
- {{Jref java.util.LinkedList#remove}}：空列表时抛异常的那一版
- {{Jref java.util.LinkedList#pop}}：把列表当栈用的出栈操作
- [`LinkedList`](../index.md) —— 这个类型的全部成员
