---
title: peekLast()
compat: java.util.Deque#peekLast
---

# peekLast()

```java
public abstract E peekLast()
```

## 描述

`Deque` 的 **`peekLast`** 查看双端队列的**尾部（最后一个）元素，但不移除**它；如果双端队列为空，返回 `null`。它与 {{Jref java.util.Deque#getLast}} 的唯一区别是：空队列时 `peekLast` 返回 `null`，而 `getLast` 抛 `NoSuchElementException`。

## 返回值

返回双端队列尾部的元素，类型为 `E`；队列为空时返回 `null`。调用不会改变队列内容。

## 示例

查看队尾，空队列返回 `null`：

<!-- doctest java/util/Deque/DequeJob041.java#peekLast-basic -->
```java
{
Deque<String> d = dequeOf("a", "b");
System.out.println("{a,b} peekLast() -> " + d.peekLast());
// => {a,b} peekLast() -> b
System.out.println("调用后不变 -> " + d);
// => 调用后不变 -> [a, b]
Deque<String> empty = new ArrayDeque<>();
System.out.println("空双端队列 peekLast() -> " + empty.peekLast());
// => 空双端队列 peekLast() -> null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#peekLast}}

## 参见

- {{Jref java.util.Deque#getLast}}：空队列抛 `NoSuchElementException` 的版本
- {{Jref java.util.Deque#peekFirst}}：查看头部
- {{Jref java.util.Deque#pollLast}}：查看并移除尾部
- [`Deque`](../index.md)：这个类型的全部成员
