---
title: pollLast()
compat: java.util.Deque#pollLast
---

# pollLast()

```java
public abstract E pollLast()
```

## 描述

`Deque` 的 **`pollLast`** 取出并移除双端队列的**尾部（最后一个）元素**；如果双端队列为空，返回 `null`。它与 {{Jref java.util.Deque#removeLast}} 的唯一区别是：空队列时 `pollLast` 返回 `null`，而 `removeLast` 抛 `NoSuchElementException`。

## 返回值

返回被移除的尾部元素，类型为 `E`；队列为空时返回 `null`。调用后队列少一个元素。

## 示例

从尾部出队，空队列返回 `null`：

<!-- doctest java/util/Deque/DequeJob041.java#pollLast-basic -->
```java
{
Deque<String> d = dequeOf("a", "b");
System.out.println("{a,b} pollLast() -> " + d.pollLast() + "（从尾部出队）");
// => {a,b} pollLast() -> b（从尾部出队）
System.out.println("调用后 -> " + d);
// => 调用后 -> [a]
Deque<String> empty = new ArrayDeque<>();
System.out.println("空双端队列 pollLast() -> " + empty.pollLast());
// => 空双端队列 pollLast() -> null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#pollLast}}

## 参见

- {{Jref java.util.Deque#removeLast}}：空队列抛 `NoSuchElementException` 的版本
- {{Jref java.util.Deque#pollFirst}}：从头部出队
- {{Jref java.util.Deque#peekLast}}：只看不取
- [`Deque`](../index.md)：这个类型的全部成员
