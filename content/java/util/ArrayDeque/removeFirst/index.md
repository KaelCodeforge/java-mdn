---
title: removeFirst()
compat: java.util.ArrayDeque#removeFirst
---

# removeFirst()

```java
public E removeFirst()
```

## 描述

`ArrayDeque` 的 **`removeFirst()`** 移除并返回 deque 的第一个元素（队头）。它遵循 `Deque.removeFirst` 的约定：deque 为空时抛出 `NoSuchElementException`。与 `pollFirst()` 的区别只在于空 deque 时的行为。

## 返回值

返回被移除的队头元素，类型为 `E`，是原对象的引用。deque 为空时抛 `NoSuchElementException`，不返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| deque 为空 | `NoSuchElementException` |

## 示例

**移除并返回队头**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob035.java#removeFirst-basic -->
```java
ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("head", "middle", "tail"));
System.out.println("removeFirst() -> " + deque.removeFirst());
// => removeFirst() -> head
System.out.println("剩余 -> " + deque);
// => 剩余 -> [middle, tail]
try {
    new ArrayDeque<String>().removeFirst();
} catch (NoSuchElementException ex) {
    System.out.println("空 deque 上 removeFirst() -> " + ex.getClass().getName());
// => 空 deque 上 removeFirst() -> java.util.NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#removeFirst}}

## 参见

- {{Jref java.util.ArrayDeque#removeLast}}：移除并返回队尾
- {{Jref java.util.ArrayDeque#pollFirst}}：空 deque 时返回 `null`
- {{Jref java.util.ArrayDeque#remove}}：无参 `remove()` 等价于它
- [`ArrayDeque`](../index.md)：这个类型的全部成员
