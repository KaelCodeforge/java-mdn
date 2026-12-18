---
title: clear()
compat: java.util.PriorityQueue#clear
---

# clear()

```java
public void clear()
```

## 描述

`PriorityQueue` 的 **`clear`** 移除队列中的所有元素，调用返回后队列为空。

它把底层数组里的元素引用逐个清空并将大小归零，适合在复用队列前一次性重置状态。

## 返回值

没有返回值。

## 示例

**清空队列**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#clear-basic -->
```java
PriorityQueue<Integer> cleared = new PriorityQueue<>(Arrays.asList(3, 1, 2));
cleared.clear();
System.out.println("clear 后 isEmpty -> " + cleared.isEmpty() + "，size -> " + cleared.size());
// => clear 后 isEmpty -> true，size -> 0
System.out.println("clear 后 peek -> " + cleared.peek() + "，poll -> " + cleared.poll());
// => clear 后 peek -> null，poll -> null
cleared.clear();
System.out.println("对空队列再 clear 不抛异常，size -> " + cleared.size());
// => 对空队列再 clear 不抛异常，size -> 0
```
<!-- /doctest -->

清空后 `isEmpty()` 为 `true`，`peek()` 与 `poll()` 都返回 `null`；对已经是空的队列再次调用 `clear` 也不会出错。

## 版本兼容性

{{Compat java.util.PriorityQueue#clear}}

## 参见

- {{Jref java.util.PriorityQueue#size}} —— 查看队列中剩余的元素个数
- {{Jref java.util.PriorityQueue#poll}} —— 逐个取出并移除元素
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员
