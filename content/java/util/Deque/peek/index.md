---
title: peek()
compat: java.util.Deque#peek
---

# peek()

```java
public abstract E peek()
```

## 描述

`Deque` 的 **`peek`** 查看这个双端队列所表示的队列的头部（即双端队列的第一个元素），但**不移除**它；如果双端队列为空，返回 `null`。它与 {{Jref java.util.Deque#element}} 的唯一区别是：空队列时 `peek` 返回 `null`，而 `element` 抛 `NoSuchElementException`。

无论双端队列当队列用还是当栈用，`peek` 都从头部取元素；它等价于 {{Jref java.util.Deque#peekFirst}}。

## 返回值

返回双端队列头部的元素，类型为 `E`；队列为空时返回 `null`。调用不会修改队列内容。由于 `null` 被用作“空队列”的返回值，允许插入 `null` 的实现会让结果产生歧义，这也是官方不建议在双端队列里放 `null` 的原因。

## 示例

非空时查看队头，空队列返回 `null`：

<!-- doctest java/util/Deque/DequeJob041.java#peek-basic -->
```java
{
Deque<String> d = dequeOf("a", "b");
System.out.println("{a,b} peek() -> " + d.peek() + "（看队头，不出队）");
// => {a,b} peek() -> a（看队头，不出队）
System.out.println("调用后仍为 -> " + d);
// => 调用后仍为 -> [a, b]
Deque<String> empty = new ArrayDeque<>();
System.out.println("空双端队列 peek() -> " + empty.peek());
// => 空双端队列 peek() -> null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#peek}}

## 参见

- {{Jref java.util.Deque#element}}：空队列抛 `NoSuchElementException` 的版本
- {{Jref java.util.Deque#peekFirst}}：等价的方法
- {{Jref java.util.Deque#poll}}：查看并移除头部
- [`Deque`](../index.md)：这个类型的全部成员
