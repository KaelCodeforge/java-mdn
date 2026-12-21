---
title: PriorityQueue
compat: java.util.PriorityQueue
---

# PriorityQueue

**`PriorityQueue`** 是基于二叉堆的无界优先队列：入队时按自然顺序或构造时给的 `Comparator` 维护堆序，出队、查看队首永远得到当前最小的元素。

## 描述

`PriorityQueue` 是一个基于**优先堆**的无界优先队列。元素的顺序由它们的**自然顺序**（实现 `Comparable`）决定，或者由构造队列时传入的 `Comparator` 决定，具体取决于使用了哪个构造器。优先队列**不允许 `null` 元素**；依赖自然顺序的优先队列也不允许插入不可比较的对象（插入这样的对象可能抛出 `ClassCastException`）。

```java
public class PriorityQueue<E> extends java.util.AbstractQueue<E> implements java.io.Serializable
```

队列的**队首**（head）是相对于指定顺序**最小**的那个元素。如果有多个元素并列最小，队首是其中之一：并列时的取舍是任意的。取元素的几个操作 `poll`、`remove`、`peek` 和 `element` 访问的都是队首元素。

优先队列是无界的，但有一个内部**容量**（capacity），决定存储元素的底层数组大小。容量总是至少与队列大小一样大；随着元素不断加入，容量会自动增长，具体的增长策略没有规定。

本类及其迭代器实现了 `Collection` 与 `Iterator` 接口的所有可选方法。`iterator` 方法返回的迭代器**不保证**按任何特定顺序遍历优先队列的元素。如果需要有序遍历，可以先调用 `Arrays.sort(pq.toArray())`。

### 非线程安全

这个实现**不是同步的**。如果多个线程并发访问一个 `PriorityQueue` 实例，并且至少有一个线程修改了队列，就不能并发访问。此时应改用线程安全的 `PriorityBlockingQueue`。

### 时间复杂度

实现说明：入队与出队方法（`offer`、`poll`、`remove()` 和 `add`）的时间复杂度为 `O(log(n))`；`remove(Object)` 与 `contains(Object)` 为线性时间；读取类方法（`peek`、`element` 和 `size`）为常数时间。

这个类是 Java Collections Framework 的一员。

**类型参数**

- `E`：此集合中持有的元素类型。

### 常用操作速览

| 想做的事 | 方法 |
|---|---|
| 按自然顺序或自定义规则构造 | [PriorityQueue(...)](./constructors/)、{{Jref java.util.PriorityQueue#comparator}} |
| 插入元素 | {{Jref java.util.PriorityQueue#add}}、{{Jref java.util.PriorityQueue#offer}} |
| 查看 / 取出最小元素 | {{Jref java.util.PriorityQueue#peek}}、{{Jref java.util.PriorityQueue#poll}} |
| 按值查找或移除 | {{Jref java.util.PriorityQueue#contains}}、{{Jref java.util.PriorityQueue#remove}} |
| 遍历元素 | {{Jref java.util.PriorityQueue#iterator}}、{{Jref java.util.PriorityQueue#spliterator}} |
| 转成数组 | {{Jref java.util.PriorityQueue#toArray}} |
| 清空与计数 | {{Jref java.util.PriorityQueue#clear}}、{{Jref java.util.PriorityQueue#size}} |

## 示例

**入队、查看队首、按序取出**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#class-overview -->
```java
PriorityQueue<Integer> overview = new PriorityQueue<>();
overview.offer(5);
overview.add(1);
overview.offer(3);
System.out.println("peek -> " + overview.peek());
// => peek -> 1
System.out.println("poll -> " + overview.poll());
// => poll -> 1
List<Integer> rest = new ArrayList<>(overview);
Collections.sort(rest);
System.out.println("poll 后剩余元素(排序后) -> " + rest);
// => poll 后剩余元素(排序后) -> [3, 5]
System.out.println("size -> " + overview.size());
// => size -> 2
```
<!-- /doctest -->

无论入队顺序如何，`peek` 与 `poll` 拿到的都是当前最小的元素；`poll` 移除队首后再取仍是剩余元素中最小的。

{{Members java.util.PriorityQueue}}

## 版本兼容性

{{Compat java.util.PriorityQueue}}

{{MemberCompat java.util.PriorityQueue}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`Queue`](../Queue/index.md) —— 优先队列实现的队列接口
- [`AbstractQueue`](../AbstractQueue/index.md) —— 本类的直接父类，提供队列的模板方法
- [`Comparator`](../Comparator/index.md) —— 构造时传入自定义排序规则
