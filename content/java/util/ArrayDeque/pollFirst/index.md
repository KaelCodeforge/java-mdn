---
title: pollFirst()
compat: java.util.ArrayDeque#pollFirst
---

# pollFirst()

```java
public E pollFirst()
```

## 描述

`ArrayDeque` 的 **`pollFirst`** 取出并移除双端队列的第一个元素（队头）；如果队列为空则返回 `null`。

它与 `removeFirst` 的区别仅在于空队列时的行为：`pollFirst` 返回 `null`，`removeFirst` 抛 `NoSuchElementException`。它等价于 `poll`。

## 返回值

返回被移除的队头元素（元素不再留在队列中）；队列为空时返回 `null`。返回的是元素本身，不是队列。

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#pollFirst-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
System.out.println("pollFirst() -> " + deque.pollFirst() + "，剩余 " + deque);
// => pollFirst() -> a，剩余 [b, c]
System.out.println("空队列 pollFirst() -> " + new ArrayDeque<String>().pollFirst());
// => 空队列 pollFirst() -> null

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#pollFirst}}

## 参见

- {{Jref java.util.ArrayDeque#pollLast}}：取出并移除队尾元素
- {{Jref java.util.ArrayDeque#poll}}：等价的 `Queue` 方法
- {{Jref java.util.ArrayDeque#peekFirst}}：只查看队头不移除
- {{Jref java.util.ArrayDeque#removeFirst}}：空队列时抛异常的版本
- [`ArrayDeque`](../index.md)：这个类型的全部成员
