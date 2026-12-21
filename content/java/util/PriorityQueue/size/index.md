---
title: size()
compat: java.util.PriorityQueue#size
---

# size()

```java
public int size()
```

## 描述

`PriorityQueue` 的 **`size`** 返回优先队列中当前的元素个数。官方 javadoc 的原文写作「返回此双端队列中的元素个数」（`the number of elements in this deque`），对 `PriorityQueue` 而言指的就是优先队列中的元素个数。

大小由一个计数字段维护，读取是常数时间。队列为空时返回 `0`。

## 返回值

返回队列中元素的数量，类型为 `int`；最小值为 `0`（队列为空）。它反映调用时刻的计数，会随着入队、出队和移除实时变化。

## 示例

**入队、出队后的计数变化**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#size-basic -->
```java
PriorityQueue<Integer> sized = new PriorityQueue<>();
System.out.println("初始 size -> " + sized.size());
// => 初始 size -> 0
sized.add(2);
sized.add(1);
System.out.println("加入两个后 size -> " + sized.size());
// => 加入两个后 size -> 2
sized.poll();
System.out.println("poll 一个后 size -> " + sized.size());
// => poll 一个后 size -> 1
sized.remove(2);
System.out.println("移除最后一个后 size -> " + sized.size() + "，isEmpty -> " + sized.isEmpty());
// => 移除最后一个后 size -> 0，isEmpty -> true
```
<!-- /doctest -->

`size` 随 `add`、`poll` 和 `remove` 同步增减，`size == 0` 与 `isEmpty()` 一致。

## 版本兼容性

{{Compat java.util.PriorityQueue#size}}

## 参见

- {{Jref java.util.PriorityQueue#clear}} —— 清空整个队列
- {{Jref java.util.PriorityQueue#peek}} —— 查看队首元素
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员
