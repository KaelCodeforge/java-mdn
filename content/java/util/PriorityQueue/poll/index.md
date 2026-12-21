---
title: poll()
compat: java.util.PriorityQueue#poll
---

# poll()

```java
public E poll()
```

## 描述

`PriorityQueue` 的 **`poll`** 取出并移除队列的队首（按队列顺序最小的元素）；队列为空时返回 `null`，不抛异常。官方 javadoc 注明此方法等同于 `pollFirst`。

移除队首后，方法会把最后一个元素移到根位置并向下调整以恢复堆序。反复调用 `poll` 就能按升序依次取出全部元素，队列因此常被当作有序的任务调度器使用。

## 返回值

返回被移除的队首元素（当前最小的元素）；队列为空时返回 `null`，此时队列保持不变。若有多个元素并列最小，返回其中任意一个。

## 示例

**按升序逐个取出**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#poll-basic -->
```java
PriorityQueue<Integer> polled = new PriorityQueue<>(Arrays.asList(3, 1, 4, 1, 5));
System.out.println("poll -> " + polled.poll());
// => poll -> 1
System.out.println("poll -> " + polled.poll());
// => poll -> 1
System.out.println("poll -> " + polled.poll());
// => poll -> 3
System.out.println("poll -> " + polled.poll());
// => poll -> 4
System.out.println("poll -> " + polled.poll());
// => poll -> 5
System.out.println("空队列 poll -> " + polled.poll());
// => 空队列 poll -> null
```
<!-- /doctest -->

重复的 `1` 会各自被取出一次，直到队列为空；空队列 `poll` 返回 `null`。

## 版本兼容性

{{Compat java.util.PriorityQueue#poll}}

## 参见

- {{Jref java.util.PriorityQueue#peek}} —— 只查看队首不移除
- {{Jref java.util.PriorityQueue#offer}} —— 向队列插入元素
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员
