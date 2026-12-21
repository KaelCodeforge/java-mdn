---
title: poll()
compat: java.util.Queue#poll
---

# poll()

```java
public abstract E poll()
```

## 描述

`poll()` 取出并移除队列的队头；如果队列为空，则返回 `null`。

它与 {{Jref java.util.Queue#remove}} 的唯一区别在于队列为空时的行为：`poll()` 不抛异常，而是返回 `null`。

## 返回值

返回 `E`：队列非空时返回队头元素并把它从队列中移除；队列为空时返回 `null`。由于 `null` 被用作「队列为空」的特殊返回值，不应该向队列中插入 `null`。

## 示例

<!-- doctest java/util/Queue/QueueJob083.java#poll-basic -->
```java
Queue<String> queue = new LinkedList<String>();
queue.offer("甲");
queue.offer("乙");
System.out.println("poll 取出: " + queue.poll() + "，剩余: " + queue);
// => poll 取出: 甲，剩余: [乙]
System.out.println("再 poll: " + queue.poll() + "，剩余: " + queue);
// => 再 poll: 乙，剩余: []
System.out.println("空队列 poll: " + queue.poll());
// => 空队列 poll: null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Queue#poll}}

## 参见

- {{Jref java.util.Queue#remove}}：队列为空时抛出 `NoSuchElementException`
- {{Jref java.util.Queue#peek}}：只查看队头而不移除
- {{Jref java.util.Queue#offer}}：与 `poll` 对应的「返回特殊值」插入操作
- [`Queue`](../index.md) —— 这个类型的全部成员
