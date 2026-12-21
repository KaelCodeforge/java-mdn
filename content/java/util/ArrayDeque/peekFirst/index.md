---
title: peekFirst()
compat: java.util.ArrayDeque#peekFirst
---

# peekFirst()

```java
public E peekFirst()
```

## 描述

`ArrayDeque` 的 **`peekFirst`** 取出（但不移除）双端队列的第一个元素（队头）；如果队列为空则返回 `null`。

它与 `getFirst` 的区别是：空队列时 `peekFirst` 返回 `null` 而不抛异常。因为队列不允许 `null` 元素，所以返回 `null` 明确表示队列为空。它等价于 `peek`。

## 返回值

返回队头元素，元素保留在队列中；队列为空时返回 `null`。只读操作，不修改队列。

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#peekFirst-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b"));
System.out.println("peekFirst() -> " + deque.peekFirst() + "，队列仍为 " + deque);
// => peekFirst() -> a，队列仍为 [a, b]
System.out.println("空队列 peekFirst() -> " + new ArrayDeque<String>().peekFirst());
// => 空队列 peekFirst() -> null

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#peekFirst}}

## 参见

- {{Jref java.util.ArrayDeque#peekLast}}：查看队尾元素
- {{Jref java.util.ArrayDeque#peek}}：等价的 `Queue` 方法
- {{Jref java.util.ArrayDeque#getFirst}}：空队列时抛异常的版本
- [`ArrayDeque`](../index.md)：这个类型的全部成员
