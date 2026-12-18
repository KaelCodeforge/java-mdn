---
title: peek()
compat: java.util.PriorityQueue#peek
---

# peek()

```java
public E peek()
```

## 描述

`PriorityQueue` 的 **`peek`** 返回队列的队首（按队列顺序最小的元素）但不移除它；队列为空时返回 `null`。

队首元素就是底层数组的第一个位置，所以这个操作是常数时间。它适合在真正取出元素前先看一眼当前的最小值。

## 返回值

返回队列的队首元素，也就是按当前排序规则最小的元素；如果队列为空，返回 `null`。调用不会改变队列内容，多次调用在没有修改时返回同一个元素。

## 示例

**查看队首而不移除**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#peek-basic -->
```java
PriorityQueue<Integer> peeked = new PriorityQueue<>(Arrays.asList(4, 2, 5));
System.out.println("peek -> " + peeked.peek());
// => peek -> 2
System.out.println("peek 不改变 size -> " + peeked.size());
// => peek 不改变 size -> 3
System.out.println("仍然 peek 到同一个 -> " + peeked.peek());
// => 仍然 peek 到同一个 -> 2
peeked.clear();
System.out.println("空队列 peek -> " + peeked.peek());
// => 空队列 peek -> null
```
<!-- /doctest -->

重复 `peek` 得到同一个最小元素，`size` 不变；清空后返回 `null`。

## 版本兼容性

{{Compat java.util.PriorityQueue#peek}}

## 参见

- {{Jref java.util.PriorityQueue#poll}} —— 返回并移除队首
- {{Jref java.util.PriorityQueue#size}} —— 查看队列大小
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员
