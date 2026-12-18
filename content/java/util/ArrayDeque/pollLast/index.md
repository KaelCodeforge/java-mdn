---
title: pollLast()
compat: java.util.ArrayDeque#pollLast
---

# pollLast()

```java
public E pollLast()
```

## 描述

`ArrayDeque` 的 **`pollLast`** 取出并移除双端队列的最后一个元素（队尾）；如果队列为空则返回 `null`。

它与 `removeLast` 的区别仅在于空队列时的行为：`pollLast` 返回 `null`，`removeLast` 抛 `NoSuchElementException`。

## 返回值

返回被移除的队尾元素（元素不再留在队列中）；队列为空时返回 `null`。返回的是元素本身，不是队列。

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#pollLast-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
System.out.println("pollLast() -> " + deque.pollLast() + "，剩余 " + deque);
// => pollLast() -> c，剩余 [a, b]
System.out.println("空队列 pollLast() -> " + new ArrayDeque<String>().pollLast());
// => 空队列 pollLast() -> null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#pollLast}}

## 参见

- {{Jref java.util.ArrayDeque#pollFirst}}：取出并移除队头元素
- {{Jref java.util.ArrayDeque#poll}}：取出并移除队头元素
- {{Jref java.util.ArrayDeque#peekLast}}：只查看队尾不移除
- {{Jref java.util.ArrayDeque#removeLast}}：空队列时抛异常的版本
- [`ArrayDeque`](../index.md)：这个类型的全部成员
