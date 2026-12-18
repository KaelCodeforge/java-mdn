---
title: removeLast()
compat: java.util.Deque#removeLast
---

# removeLast()

```java
public abstract E removeLast()
```

## 描述

`Deque` 的 **`removeLast`** 检索并移除双端队列的最后一个元素（队尾），把它返回。它与 {{Jref java.util.Deque#pollLast}} 的唯一区别是：队列为空时 `removeLast` 抛异常，而 `pollLast` 返回 `null`。

双端队列把队尾当作栈底或队列尾部时的「弹出」操作用它：作为栈使用时弹出栈顶的是 `removeFirst` / `pop`，而 `removeLast` 取的是最早放进去的那一端。

## 返回值

返回被移除的队尾元素，类型是队列的元素类型 `E`。队列为空时抛 `NoSuchElementException`，不会返回 `null`；如果实现允许 `null` 元素，返回 `null` 表示确实删掉了一个 `null` 元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 队列为空 | `NoSuchElementException` |

## 示例

**从队尾逐个移除，空了抛异常**

<!-- doctest java/util/Deque/DequeJob042.java#removeLast-basic -->
```java
{
Deque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
System.out.println("removeLast() -> " + deque.removeLast() + "，剩余 " + deque);
// => removeLast() -> c，剩余 [a, b]
System.out.println("再 removeLast() -> " + deque.removeLast() + "，剩余 " + deque);
// => 再 removeLast() -> b，剩余 [a]
System.out.println("再 removeLast() -> " + deque.removeLast() + "，剩余 " + deque);
// => 再 removeLast() -> a，剩余 []
System.out.println("isEmpty -> " + deque.isEmpty());
// => isEmpty -> true
try {
    deque.removeLast();
} catch (NoSuchElementException ex) {
    System.out.println("空队列 removeLast -> " + ex.getClass().getName());
// => 空队列 removeLast -> java.util.NoSuchElementException
}
System.out.println("对照 pollLast 空时 -> " + deque.pollLast());
// => 对照 pollLast 空时 -> null

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#removeLast}}

## 参见

- {{Jref java.util.Deque#pollLast}}：空队列时返回 `null` 的同类方法
- {{Jref java.util.Deque#removeFirst}}：从队头移除并返回
- {{Jref java.util.Deque#removeLastOccurrence}}：按值删除队尾方向的第一个匹配元素
- [`Deque`](../index.md)：这个类型的全部成员
