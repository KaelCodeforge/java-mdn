---
title: pollFirst()
compat: java.util.Deque#pollFirst
---

# pollFirst()

```java
public abstract E pollFirst()
```

## 描述

`Deque` 的 **`pollFirst`** 取出并移除双端队列的**头部（第一个）元素**；如果双端队列为空，返回 `null`。它与 {{Jref java.util.Deque#removeFirst}} 的唯一区别是：空队列时 `pollFirst` 返回 `null`，而 `removeFirst` 抛 `NoSuchElementException`。

## 返回值

返回被移除的头部元素，类型为 `E`；队列为空时返回 `null`。调用后队列少一个元素。

## 示例

从头部出队，空队列返回 `null`：

<!-- doctest java/util/Deque/DequeJob041.java#pollFirst-basic -->
```java
{
Deque<String> d = dequeOf("a", "b");
System.out.println("{a,b} pollFirst() -> " + d.pollFirst());
// => {a,b} pollFirst() -> a
System.out.println("调用后 -> " + d);
// => 调用后 -> [b]
Deque<String> empty = new ArrayDeque<>();
System.out.println("空双端队列 pollFirst() -> " + empty.pollFirst());
// => 空双端队列 pollFirst() -> null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#pollFirst}}

## 参见

- {{Jref java.util.Deque#removeFirst}}：空队列抛 `NoSuchElementException` 的版本
- {{Jref java.util.Deque#pollLast}}：从尾部出队
- {{Jref java.util.Deque#peekFirst}}：只看不取
- {{Jref java.util.Deque#poll}}：等价的方法，来自 `Queue` 接口
- [`Deque`](../index.md)：这个类型的全部成员
