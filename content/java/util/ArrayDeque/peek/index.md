---
title: peek()
compat: java.util.ArrayDeque#peek
---

# peek()

```java
public E peek()
```

## 描述

`ArrayDeque` 的 **`peek`** 取出（但不移除）队列所代表的队头元素，也就是双端队列的第一个元素；队列为空时返回 `null`。它等价于 `peekFirst`。

与 `element`、`getFirst` 不同，`peek` 在空队列上不抛异常，而是用 `null` 表示「没有元素」。因为 `ArrayDeque` 禁止 `null` 元素，所以返回 `null` 可以无歧义地表示队列为空。

## 返回值

返回队头（第一个）元素，元素仍留在队列中；队列为空时返回 `null`。它不修改队列，不返回队列本身。

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#peek-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b"));
System.out.println("peek() -> " + deque.peek() + "，队列仍为 " + deque);
// => peek() -> a，队列仍为 [a, b]
ArrayDeque<String> empty = new ArrayDeque<>();
System.out.println("空队列 peek() -> " + empty.peek());
// => 空队列 peek() -> null

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#peek}}

## 参见

- {{Jref java.util.ArrayDeque#peekFirst}}：等价的 `Deque` 方法
- {{Jref java.util.ArrayDeque#peekLast}}：查看队尾元素
- {{Jref java.util.ArrayDeque#element}}：空队列时抛异常的版本
- [`ArrayDeque`](../index.md)：这个类型的全部成员
