---
title: peekFirst()
compat: java.util.Deque#peekFirst
---

# peekFirst()

```java
public abstract E peekFirst()
```

## 描述

`Deque` 的 **`peekFirst`** 查看双端队列的**头部（第一个）元素，但不移除**它；如果双端队列为空，返回 `null`。它与 {{Jref java.util.Deque#getFirst}} 的唯一区别是：空队列时 `peekFirst` 返回 `null`，而 `getFirst` 抛 `NoSuchElementException`。

## 返回值

返回双端队列头部的元素，类型为 `E`；队列为空时返回 `null`。调用不会改变队列内容。

## 示例

查看队头，空队列返回 `null`：

<!-- doctest java/util/Deque/DequeJob041.java#peekFirst-basic -->
```java
{
Deque<String> d = dequeOf("a", "b");
System.out.println("{a,b} peekFirst() -> " + d.peekFirst());
// => {a,b} peekFirst() -> a
System.out.println("调用后不变 -> " + d);
// => 调用后不变 -> [a, b]
Deque<String> empty = new ArrayDeque<>();
System.out.println("空双端队列 peekFirst() -> " + empty.peekFirst());
// => 空双端队列 peekFirst() -> null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#peekFirst}}

## 参见

- {{Jref java.util.Deque#getFirst}}：空队列抛 `NoSuchElementException` 的版本
- {{Jref java.util.Deque#peekLast}}：查看尾部
- {{Jref java.util.Deque#pollFirst}}：查看并移除头部
- [`Deque`](../index.md)：这个类型的全部成员
