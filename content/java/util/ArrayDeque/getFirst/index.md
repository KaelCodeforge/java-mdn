---
title: getFirst()
compat: java.util.ArrayDeque#getFirst
---

# getFirst()

```java
public E getFirst()
```

## 描述

`ArrayDeque` 的 **`getFirst`** 取出（但不移除）双端队列的**第一个元素**（队头）。它与 `peekFirst` 的区别仅在于：队列为空时抛异常，而不是返回 `null`。

它不会改变队列内容，可以反复调用得到同一个队头元素；等价的 `Queue` 风格方法见 `element`。

## 返回值

返回队头元素，元素保留在队列中。队列为空时没有可返回的元素，抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 双端队列为空 | `NoSuchElementException` |

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#getFirst-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b"));
System.out.println("getFirst() -> " + deque.getFirst() + "，队列仍为 " + deque);
// => getFirst() -> a，队列仍为 [a, b]
deque.clear();
try {
    deque.getFirst();
} catch (NoSuchElementException ex) {
    System.out.println("空队列 getFirst() -> " + ex.getClass().getName());
// => 空队列 getFirst() -> java.util.NoSuchElementException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#getFirst}}

## 参见

- {{Jref java.util.ArrayDeque#peekFirst}}：不抛异常的版本，空队列返回 `null`
- {{Jref java.util.ArrayDeque#getLast}}：取队尾元素
- {{Jref java.util.ArrayDeque#element}}：等价的 `Queue` 方法
- [`ArrayDeque`](../index.md)：这个类型的全部成员
