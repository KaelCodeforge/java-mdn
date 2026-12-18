---
title: element()
compat: java.util.Deque#element
---

# element()

```java
public abstract E element()
```

## 描述

`Deque` 的 **`element`** 查看这个双端队列所表示的队列的头部（即双端队列的第一个元素），但**不移除**它。它与 {{Jref java.util.Deque#peek}} 的唯一区别是：队列为空时 `element` 抛 `NoSuchElementException`，而 `peek` 返回 `null`。

该方法等价于 {{Jref java.util.Deque#getFirst}}。

## 返回值

返回双端队列头部（第一个）元素，类型为 `E`；队列内容不变。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 双端队列为空 | `NoSuchElementException` |

## 示例

非空时查看队头：

<!-- doctest java/util/Deque/DequeJob041.java#element-basic -->
```java
{
Deque<String> d = dequeOf("a", "b");
System.out.println("{a,b} element() -> " + d.element() + "（看队头，不移除）");
// => {a,b} element() -> a（看队头，不移除）
System.out.println("调用后仍为 -> " + d);
// => 调用后仍为 -> [a, b]
}
```
<!-- /doctest -->

空队列时抛异常，对照 `peek()`：

<!-- doctest java/util/Deque/DequeJob041.java#element-empty -->
```java
{
Deque<String> empty = new ArrayDeque<>();
try {
    empty.element();
} catch (NoSuchElementException ex) {
    System.out.println("空双端队列 element() -> " + ex.getClass().getName());
// => 空双端队列 element() -> java.util.NoSuchElementException
}
System.out.println("对比 peek() 返回 -> " + empty.peek());
// => 对比 peek() 返回 -> null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#element}}

## 参见

- {{Jref java.util.Deque#peek}}：空队列返回 `null` 的版本
- {{Jref java.util.Deque#getFirst}}：等价的方法
- {{Jref java.util.Deque#remove}}：查看并移除头部
- [`Deque`](../index.md)：这个类型的全部成员
