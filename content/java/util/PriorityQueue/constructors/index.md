---
title: PriorityQueue(...)
compat: java.util.PriorityQueue#constructors
---

# PriorityQueue(...)

```java
public PriorityQueue()
public PriorityQueue(java.util.Collection<? extends E> collection)
public PriorityQueue(java.util.Comparator<? super E> comparator)
public PriorityQueue(java.util.PriorityQueue<? extends E> queue)
public PriorityQueue(java.util.SortedSet<? extends E> set)
public PriorityQueue(int initialCapacity)
public PriorityQueue(int initialCapacity, java.util.Comparator<? super E> comparator)
```

## 描述

`PriorityQueue` 有 7 个构造器重载：可以按元素的**自然顺序**或传入的 `Comparator` 排序，可以指定初始容量，也可以从集合、有序集或另一个优先队列复制元素并沿用其排序规则。

- `PriorityQueue()`：使用默认初始容量（11）和元素的自然顺序。
- `PriorityQueue(int)`：使用指定的初始容量和元素的自然顺序。
- `PriorityQueue(int, Comparator)`：同时指定初始容量和比较器；`comparator` 为 `null` 时按自然顺序排序。
- `PriorityQueue(Comparator)`：使用默认初始容量和指定的比较器；`comparator` 为 `null` 时按自然顺序排序。
- `PriorityQueue(Collection)`：放入集合中的全部元素；如果该集合是 `SortedSet` 或另一个 `PriorityQueue`，新队列沿用同样的排序规则，否则按元素的自然顺序排序。
- `PriorityQueue(PriorityQueue)` 与 `PriorityQueue(SortedSet)`：分别明确要求来源是优先队列或有序集，并沿用来源的排序规则。
- 初始容量小于 1 会抛 `IllegalArgumentException`；来源集合、优先队列或有序集为 `null`，或者其中含 `null` 元素，都会抛 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要放入新优先队列的集合；队列会放入其中的全部元素。</dd>
<dt><code>comparator</code></dt>
<dd>用来给优先队列排序的比较器。为 <code>null</code> 时使用元素的自然顺序。</dd>
<dt><code>queue</code></dt>
<dd>要复制元素到新优先队列的另一个优先队列，新队列沿用它的排序规则。</dd>
<dt><code>set</code></dt>
<dd>要放入新优先队列的有序集，新队列沿用这个有序集的排序规则。</dd>
<dt><code>initialCapacity</code></dt>
<dd>底层数组的初始容量，必须至少为 1。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `initialCapacity` 小于 1 | `IllegalArgumentException` |
| 集合中的元素无法按该优先队列的排序规则互相比较 | `ClassCastException` |
| 有序集中的元素无法按该有序集的排序规则互相比较 | `ClassCastException` |
| 优先队列中的元素无法按该优先队列的排序规则互相比较 | `ClassCastException` |
| 指定的集合、优先队列或有序集为 `null`，或者其中任何元素为 `null` | `NullPointerException` |

## 示例

**自然顺序、初始容量与非法容量**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#constructors-natural -->
```java
PriorityQueue<String> natural = new PriorityQueue<>();
natural.offer("pear");
natural.offer("apple");
natural.offer("banana");
System.out.println("默认构造按自然顺序 poll -> " + natural.poll());
// => 默认构造按自然顺序 poll -> apple
PriorityQueue<Integer> capacity = new PriorityQueue<>(2);
capacity.offer(10);
capacity.offer(5);
System.out.println("指定初始容量 poll -> " + capacity.poll());
// => 指定初始容量 poll -> 5
try {
    new PriorityQueue<Integer>(0);
} catch (IllegalArgumentException e) {
    System.out.println("容量 0 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => 容量 0 抛: IllegalArgumentException，消息 null
}
try {
    new PriorityQueue<Integer>(-1);
} catch (IllegalArgumentException e) {
    System.out.println("容量 -1 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => 容量 -1 抛: IllegalArgumentException，消息 null
}
```
<!-- /doctest -->

默认构造器与单参数容量构造器都按元素的自然顺序排序；容量小于 1 时抛出的 `IllegalArgumentException` 没有消息。

**指定比较器**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#constructors-comparator -->
```java
Comparator<Integer> byAbs = Comparator.comparingInt(Math::abs);
PriorityQueue<Integer> cmp = new PriorityQueue<>(byAbs);
cmp.offer(-5);
cmp.offer(2);
cmp.offer(-1);
System.out.println("按绝对值最小 poll -> " + cmp.poll());
// => 按绝对值最小 poll -> -1
PriorityQueue<Integer> cmpCap = new PriorityQueue<>(4, byAbs);
cmpCap.offer(7);
cmpCap.offer(-3);
System.out.println("指定容量 + comparator 的队首 -> " + cmpCap.peek());
// => 指定容量 + comparator 的队首 -> -3
```
<!-- /doctest -->

传进去的比较器决定谁是最小元素：上面的绝对值比较器让 `-1` 排在队首。

**从集合构造**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#constructors-collection -->
```java
PriorityQueue<Integer> fromList = new PriorityQueue<>(Arrays.asList(3, 1, 2));
System.out.println("从集合构造后依次 poll -> " + fromList.poll() + ", " + fromList.poll() + ", " + fromList.poll());
// => 从集合构造后依次 poll -> 1, 2, 3
try {
    new PriorityQueue<Integer>(Arrays.asList((Integer) null));
} catch (NullPointerException e) {
    System.out.println("集合含 null 抛: " + e.getClass().getSimpleName());
// => 集合含 null 抛: NullPointerException
}
```
<!-- /doctest -->

**复制优先队列与有序集**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#constructors-copy -->
```java
PriorityQueue<Integer> source = new PriorityQueue<>(Comparator.reverseOrder());
source.addAll(Arrays.asList(1, 2, 3));
PriorityQueue<Integer> fromQueue = new PriorityQueue<>(source);
System.out.println("复制队列沿用同一 comparator -> " + (fromQueue.comparator() == source.comparator()));
// => 复制队列沿用同一 comparator -> true
System.out.println("fromQueue.poll() -> " + fromQueue.poll() + "，原队列 size 仍为 " + source.size());
// => fromQueue.poll() -> 3，原队列 size 仍为 3
TreeSet<Integer> sortedSet = new TreeSet<>(Comparator.reverseOrder());
sortedSet.addAll(Arrays.asList(1, 2, 3));
PriorityQueue<Integer> fromSortedSet = new PriorityQueue<>(sortedSet);
System.out.println("从降序 SortedSet 构造后 poll -> " + fromSortedSet.poll());
// => 从降序 SortedSet 构造后 poll -> 3
try {
    new PriorityQueue<Integer>((PriorityQueue<Integer>) null);
} catch (NullPointerException e) {
    System.out.println("复制 null 队列抛: " + e.getClass().getSimpleName());
// => 复制 null 队列抛: NullPointerException
}
```
<!-- /doctest -->

复制出来的队列保留来源的比较器，但元素是独立的副本，改动新队列不影响原队列。

## 版本兼容性

{{Compat java.util.PriorityQueue#PriorityQueue, java.util.PriorityQueue#PriorityQueue-Collection, java.util.PriorityQueue#PriorityQueue-Comparator, java.util.PriorityQueue#PriorityQueue-PriorityQueue, java.util.PriorityQueue#PriorityQueue-SortedSet, java.util.PriorityQueue#PriorityQueue-int, java.util.PriorityQueue#PriorityQueue-int-Comparator}}

## 参见

- {{Jref java.util.PriorityQueue#comparator}} —— 查看当前队列使用的比较器
- {{Jref java.util.PriorityQueue#add}} —— 向队列插入元素
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员
