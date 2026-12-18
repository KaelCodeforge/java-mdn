---
title: poll()
compat: java.util.Deque#poll
---

# poll()

```java
public abstract E poll()
```

## 描述

`Deque` 的 **`poll`** 取出并移除这个双端队列所表示的队列的头部（即双端队列的第一个元素）；如果双端队列为空，返回 `null`。它与 {{Jref java.util.Deque#remove}} 的无参重载的唯一区别是：空队列时 `poll` 返回 `null`，而 `remove()` 抛 `NoSuchElementException`。

它等价于 {{Jref java.util.Deque#pollFirst}}。

## 返回值

返回被移除的头部元素，类型为 `E`；队列为空时返回 `null`。与 `peek` 不同，`poll` 会把该元素从队列中删掉。

## 示例

从头部出队，空队列返回 `null`：

<!-- doctest java/util/Deque/DequeJob041.java#poll-basic -->
```java
{
Deque<String> d = dequeOf("a", "b");
System.out.println("{a,b} poll() -> " + d.poll() + "（从头部出队）");
// => {a,b} poll() -> a（从头部出队）
System.out.println("调用后 -> " + d);
// => 调用后 -> [b]
Deque<String> empty = new ArrayDeque<>();
System.out.println("空双端队列 poll() -> " + empty.poll());
// => 空双端队列 poll() -> null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#poll}}

## 参见

- {{Jref java.util.Deque#remove}}：空队列抛 `NoSuchElementException` 的版本
- {{Jref java.util.Deque#pollFirst}}：等价的方法
- {{Jref java.util.Deque#pollLast}}：从尾部出队
- {{Jref java.util.Deque#peek}}：只看不取
- [`Deque`](../index.md)：这个类型的全部成员
