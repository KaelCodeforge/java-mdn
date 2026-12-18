---
title: getFirst()
compat: java.util.Deque#getFirst
---

# getFirst()

```java
public abstract E getFirst()
```

## 描述

`Deque` 的 **`getFirst`** 返回双端队列的**头部（第一个）元素，但不移除**它。它与 {{Jref java.util.Deque#peekFirst}} 的唯一区别是：队列为空时 `getFirst` 抛 `NoSuchElementException`，而 `peekFirst` 返回 `null`。

和队列接口对齐，它等价于 {{Jref java.util.Deque#element}}。

## 返回值

返回双端队列头部的元素，类型为 `E`；调用不会改变队列内容。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 双端队列为空 | `NoSuchElementException` |

## 示例

读取队头，队列保持不变：

<!-- doctest java/util/Deque/DequeJob041.java#getFirst-basic -->
```java
{
Deque<String> d = dequeOf("a", "b");
System.out.println("{a,b} getFirst() -> " + d.getFirst());
// => {a,b} getFirst() -> a
System.out.println("调用后不变 -> " + d);
// => 调用后不变 -> [a, b]
}
```
<!-- /doctest -->

空队列时抛异常，对照 `peekFirst()`：

<!-- doctest java/util/Deque/DequeJob041.java#getFirst-empty -->
```java
{
Deque<String> empty = new ArrayDeque<>();
try {
    empty.getFirst();
} catch (NoSuchElementException ex) {
    System.out.println("空双端队列 getFirst() -> " + ex.getClass().getName());
// => 空双端队列 getFirst() -> java.util.NoSuchElementException
}
System.out.println("对比 peekFirst() 返回 -> " + empty.peekFirst());
// => 对比 peekFirst() 返回 -> null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#getFirst}}

## 参见

- {{Jref java.util.Deque#peekFirst}}：空队列返回 `null` 的版本
- {{Jref java.util.Deque#getLast}}：查看尾部
- {{Jref java.util.Deque#removeFirst}}：读取并移除头部
- [`Deque`](../index.md)：这个类型的全部成员
