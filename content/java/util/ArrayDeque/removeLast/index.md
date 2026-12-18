---
title: removeLast()
compat: java.util.ArrayDeque#removeLast
---

# removeLast()

```java
public E removeLast()
```

## 描述

`ArrayDeque` 的 **`removeLast()`** 移除并返回 deque 的最后一个元素（队尾）。它遵循 `Deque.removeLast` 的约定：deque 为空时抛出 `NoSuchElementException`。与 `pollLast()` 的区别只在于空 deque 时的行为。

## 返回值

返回被移除的队尾元素，类型为 `E`，是原对象的引用。deque 为空时抛 `NoSuchElementException`，不返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| deque 为空 | `NoSuchElementException` |

## 示例

**移除并返回队尾**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob035.java#removeLast-basic -->
```java
ArrayDeque<String> last = new ArrayDeque<>(Arrays.asList("head", "middle", "tail"));
System.out.println("removeLast() -> " + last.removeLast());
// => removeLast() -> tail
System.out.println("剩余 -> " + last);
// => 剩余 -> [head, middle]
try {
    new ArrayDeque<String>().removeLast();
} catch (NoSuchElementException ex) {
    System.out.println("空 deque 上 removeLast() -> " + ex.getClass().getName());
// => 空 deque 上 removeLast() -> java.util.NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#removeLast}}

## 参见

- {{Jref java.util.ArrayDeque#removeFirst}}：移除并返回队头
- {{Jref java.util.ArrayDeque#pollLast}}：空 deque 时返回 `null`
- [`ArrayDeque`](../index.md)：这个类型的全部成员
