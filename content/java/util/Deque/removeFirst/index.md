---
title: removeFirst()
compat: java.util.Deque#removeFirst
---

# removeFirst()

```java
public abstract E removeFirst()
```

## 描述

`Deque` 的 **`removeFirst`** 取出并移除双端队列的**第一个元素（头部）**。它与 {{Jref java.util.Deque#pollFirst}} 的唯一区别是：队列为空时 `removeFirst` 抛 `NoSuchElementException`，而 `pollFirst` 返回 `null`。

它与库里的栈操作 `pop()`、无参 `remove()` 都等价。

## 返回值

返回被移除的头部元素，类型为 `E`。调用后队列少一个元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 双端队列为空 | `NoSuchElementException` |

## 示例

删除并返回头部，以及空队列时的异常：

<!-- doctest java/util/Deque/DequeJob041.java#removeFirst-basic -->
```java
{
Deque<String> d = dequeOf("a", "b");
System.out.println("{a,b} removeFirst() -> " + d.removeFirst());
// => {a,b} removeFirst() -> a
System.out.println("调用后 -> " + d);
// => 调用后 -> [b]
Deque<String> empty = new ArrayDeque<>();
try {
    empty.removeFirst();
} catch (NoSuchElementException ex) {
    System.out.println("空双端队列 removeFirst() -> " + ex.getClass().getName());
// => 空双端队列 removeFirst() -> java.util.NoSuchElementException
}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#removeFirst}}

## 参见

- {{Jref java.util.Deque#pollFirst}}：空队列返回 `null` 的版本
- {{Jref java.util.Deque#removeLast}}：删除并返回尾部
- {{Jref java.util.Deque#getFirst}}：只查看不删除
- {{Jref java.util.Deque#pop}}：等价的栈操作
- [`Deque`](../index.md)：这个类型的全部成员
