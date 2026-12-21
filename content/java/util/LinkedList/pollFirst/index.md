---
title: pollFirst()
compat: java.util.LinkedList#pollFirst
---

# pollFirst()

```java
public E pollFirst()
```

## 描述

检索并移除列表的第一个元素；列表为空时返回 `null`。这是 `Deque` 接口为双端队列定义的出队方法之一，对应从队头取元素。

`pollFirst()` 与 `poll()` 在 `LinkedList` 上的行为完全一致，都是移除并返回第一个节点；空列表时都不抛异常。想从队尾取，用 `pollLast()`。

由于列表里允许出现 `null` 元素，返回值为 `null` 时，需要先用 `isEmpty()` 判断究竟是空列表还是取出的元素本身是 `null`。

## 返回值

返回被移除的第一个元素；列表为空时返回 `null`。

## 示例

<!-- doctest java/util/LinkedList/LinkedListJob31.java#pollFirst-basic -->
```java
LinkedList<String> list = new LinkedList<>(Arrays.asList("first", "middle", "last"));
System.out.println("pollFirst() = " + list.pollFirst());
// => pollFirst() = first
System.out.println("之后 = " + list);
// => 之后 = [middle, last]
LinkedList<String> empty = new LinkedList<>();
System.out.println("空列表 pollFirst() = " + empty.pollFirst());
// => 空列表 pollFirst() = null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#pollFirst}}

## 参见

- {{Jref java.util.LinkedList#pollLast}}：移除并返回最后一个元素
- {{Jref java.util.LinkedList#poll}}：队列语义的同名操作
- {{Jref java.util.LinkedList#peekFirst}}：只看第一个元素，不删除
- {{Jref java.util.LinkedList#removeFirst}}：空列表时抛异常
- [`LinkedList`](../index.md) —— 这个类型的全部成员
