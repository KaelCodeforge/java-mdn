---
title: peekLast()
compat: java.util.ArrayDeque#peekLast
---

# peekLast()

```java
public E peekLast()
```

## 描述

`ArrayDeque` 的 **`peekLast`** 取出（但不移除）双端队列的最后一个元素（队尾）；如果队列为空则返回 `null`。

它与 `getLast` 的区别是：空队列时 `peekLast` 返回 `null` 而不抛异常。队列禁止 `null` 元素，因此 `null` 返回值只可能表示「队列为空」。

## 返回值

返回队尾元素，元素保留在队列中；队列为空时返回 `null`。只读操作，不修改队列。

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#peekLast-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b"));
System.out.println("peekLast() -> " + deque.peekLast() + "，队列仍为 " + deque);
// => peekLast() -> b，队列仍为 [a, b]
System.out.println("空队列 peekLast() -> " + new ArrayDeque<String>().peekLast());
// => 空队列 peekLast() -> null

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#peekLast}}

## 参见

- {{Jref java.util.ArrayDeque#peekFirst}}：查看队头元素
- {{Jref java.util.ArrayDeque#peek}}：查看队头元素
- {{Jref java.util.ArrayDeque#getLast}}：空队列时抛异常的版本
- [`ArrayDeque`](../index.md)：这个类型的全部成员
