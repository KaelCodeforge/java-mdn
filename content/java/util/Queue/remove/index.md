---
title: remove()
compat: java.util.Queue#remove
---

# remove()

```java
public abstract E remove()
```

## 描述

`remove()` 取出并移除队列的队头。它与 {{Jref java.util.Queue#poll}} 的唯一区别在于队列为空时的行为：队列为空时 `remove()` 抛出 `NoSuchElementException`。

具体移除哪个元素由队列的顺序策略决定：FIFO 队列移除最早插入的元素，优先队列移除当前优先级最高（或最小）的元素。

## 返回值

返回 `E`，队列的队头元素，同时该元素从队列中移除。队列为空时不返回，直接抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 队列为空 | `NoSuchElementException` |

## 示例

<!-- doctest java/util/Queue/QueueJob083.java#remove-basic -->
```java
Queue<String> queue = new LinkedList<String>();
queue.offer("甲");
queue.offer("乙");
System.out.println("remove 取出: " + queue.remove() + "，剩余: " + queue);
// => remove 取出: 甲，剩余: [乙]
System.out.println("再 remove: " + queue.remove() + "，剩余: " + queue);
// => 再 remove: 乙，剩余: []
try {
    queue.remove();
} catch (NoSuchElementException e) {
    System.out.println("空队列 remove 抛: " + e.getClass().getSimpleName());
// => 空队列 remove 抛: NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Queue#remove}}

## 参见

- {{Jref java.util.Queue#poll}}：队列为空时返回 `null` 而不是抛异常
- {{Jref java.util.Queue#element}}：只查看队头而不移除
- {{Jref java.util.Queue#add}}：向队尾插入元素
- [`Queue`](../index.md) —— 这个类型的全部成员
