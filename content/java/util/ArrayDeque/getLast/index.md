---
title: getLast()
compat: java.util.ArrayDeque#getLast
---

# getLast()

```java
public E getLast()
```

## 描述

`ArrayDeque` 的 **`getLast`** 取出（但不移除）双端队列的**最后一个元素**（队尾）。它与 `peekLast` 的区别仅在于：队列为空时抛异常，而不是返回 `null`。

元素仍留在队列中，调用不会改变队列。注意它与 `descendingIterator` 的第一次 `next()` 取到的是同一个元素。

## 返回值

返回队尾元素，元素保留在队列中。队列为空时没有可返回的元素，抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 双端队列为空 | `NoSuchElementException` |

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#getLast-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b"));
System.out.println("getLast() -> " + deque.getLast() + "，队列仍为 " + deque);
// => getLast() -> b，队列仍为 [a, b]
deque.clear();
try {
    deque.getLast();
} catch (NoSuchElementException ex) {
    System.out.println("空队列 getLast() -> " + ex.getClass().getName());
// => 空队列 getLast() -> java.util.NoSuchElementException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#getLast}}

## 参见

- {{Jref java.util.ArrayDeque#peekLast}}：不抛异常的版本，空队列返回 `null`
- {{Jref java.util.ArrayDeque#getFirst}}：取队头元素
- {{Jref java.util.ArrayDeque#descendingIterator}}：从队尾到队头遍历
- [`ArrayDeque`](../index.md)：这个类型的全部成员
