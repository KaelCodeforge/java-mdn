---
title: poll()
compat: java.util.ArrayDeque#poll
---

# poll()

```java
public E poll()
```

## 描述

`ArrayDeque` 的 **`poll`** 取出并移除队列所代表的队头元素（即双端队列的第一个元素）；如果队列为空则返回 `null`。它等价于 `pollFirst`。

与 `remove` 的区别在于空队列时的行为：`poll` 返回 `null`，`remove` 抛 `NoSuchElementException`。需要循环消费队列时，常写成 `while ((e = poll()) != null)`；因为队列不允许 `null` 元素，这个条件不会和正常元素混淆。

## 返回值

返回被移除的队头元素（不再留在队列中）；队列为空时返回 `null`。返回的是被取出的元素，不是队列本身。

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#poll-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
System.out.println("poll() -> " + deque.poll() + "，剩余 " + deque);
// => poll() -> a，剩余 [b, c]
System.out.println("poll() -> " + deque.poll() + "，剩余 " + deque);
// => poll() -> b，剩余 [c]
System.out.println("poll() -> " + deque.poll() + "，剩余 " + deque);
// => poll() -> c，剩余 []
System.out.println("空队列 poll() -> " + deque.poll());
// => 空队列 poll() -> null

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#poll}}

## 参见

- {{Jref java.util.ArrayDeque#pollFirst}}：等价的 `Deque` 方法
- {{Jref java.util.ArrayDeque#pollLast}}：取出并移除队尾元素
- {{Jref java.util.ArrayDeque#peek}}：只查看不移除
- {{Jref java.util.ArrayDeque#remove}}：空队列时抛异常的版本
- [`ArrayDeque`](../index.md)：这个类型的全部成员
