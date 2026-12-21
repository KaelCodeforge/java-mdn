---
title: pollLast()
compat: java.util.LinkedList#pollLast
---

# pollLast()

```java
public E pollLast()
```

## 描述

检索并移除列表的最后一个元素；列表为空时返回 `null`。它对应双端队列从队尾取元素的出队操作。

与 `removeLast()` 的区别只在空列表：`pollLast()` 返回 `null`，`removeLast()` 抛 `NoSuchElementException`。想从队头取，用 `pollFirst()` 或 `poll()`。

由于列表里允许出现 `null` 元素，返回值为 `null` 时，需要先用 `isEmpty()` 判断究竟是空列表还是取出的元素本身是 `null`。

## 返回值

返回被移除的最后一个元素；列表为空时返回 `null`。

## 示例

<!-- doctest java/util/LinkedList/LinkedListJob31.java#pollLast-basic -->
```java
LinkedList<String> list2 = new LinkedList<>(Arrays.asList("first", "middle", "last"));
System.out.println("pollLast() = " + list2.pollLast());
// => pollLast() = last
System.out.println("之后 = " + list2);
// => 之后 = [first, middle]
LinkedList<String> empty2 = new LinkedList<>();
System.out.println("空列表 pollLast() = " + empty2.pollLast());
// => 空列表 pollLast() = null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#pollLast}}

## 参见

- {{Jref java.util.LinkedList#pollFirst}}：移除并返回第一个元素
- {{Jref java.util.LinkedList#peekLast}}：只看最后一个元素，不删除
- {{Jref java.util.LinkedList#removeLast}}：空列表时抛异常
- [`LinkedList`](../index.md) —— 这个类型的全部成员
