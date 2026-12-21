---
title: getLast()
compat: java.util.Deque#getLast
---

# getLast()

```java
public abstract E getLast()
```

## 描述

`Deque` 的 **`getLast`** 返回双端队列的**尾部（最后一个）元素，但不移除**它。它与 {{Jref java.util.Deque#peekLast}} 的唯一区别是：队列为空时 `getLast` 抛 `NoSuchElementException`，而 `peekLast` 返回 `null`。

## 返回值

返回双端队列尾部的元素，类型为 `E`；调用不会改变队列内容。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 双端队列为空 | `NoSuchElementException` |

## 示例

读取队尾，队列保持不变：

<!-- doctest java/util/Deque/DequeJob041.java#getLast-basic -->
```java
{
Deque<String> d = dequeOf("a", "b");
System.out.println("{a,b} getLast() -> " + d.getLast());
// => {a,b} getLast() -> b
System.out.println("调用后不变 -> " + d);
// => 调用后不变 -> [a, b]
}
```
<!-- /doctest -->

空队列时抛异常，对照 `peekLast()`：

<!-- doctest java/util/Deque/DequeJob041.java#getLast-empty -->
```java
{
Deque<String> empty = new ArrayDeque<>();
try {
    empty.getLast();
} catch (NoSuchElementException ex) {
    System.out.println("空双端队列 getLast() -> " + ex.getClass().getName());
// => 空双端队列 getLast() -> java.util.NoSuchElementException
}
System.out.println("对比 peekLast() 返回 -> " + empty.peekLast());
// => 对比 peekLast() 返回 -> null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#getLast}}

## 参见

- {{Jref java.util.Deque#peekLast}}：空队列返回 `null` 的版本
- {{Jref java.util.Deque#getFirst}}：查看头部
- {{Jref java.util.Deque#removeLast}}：读取并移除尾部
- [`Deque`](../index.md)：这个类型的全部成员
