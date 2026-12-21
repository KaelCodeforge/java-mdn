---
title: Queue
compat: java.util.Queue
---

# Queue

**`Queue`** 是「处理前暂存元素」的集合接口：在 `Collection` 的基本操作之外，额外提供插入、取出和查看队头三类操作，每类操作都有「失败时抛异常」与「失败时返回特殊值」两种形式。

## 描述

`Queue` 是为处理前保存元素而设计的集合。除了基本的 `Collection` 操作之外，队列还提供额外的**插入、取出和查看**操作。这些操作各自都有两种形式：一种在操作失败时抛出异常，另一种返回一个特殊值（根据操作不同，是 `null` 或 `false`）。后一种插入形式专门为容量受限的 `Queue` 实现而设计；在大多数实现中，插入操作不会失败。

```java
public interface Queue<E> extends java.util.Collection<E>
```

队列方法的两种形式对照如下：

| 操作 | 失败时抛异常 | 返回特殊值 |
|---|---|---|
| 插入 | {{Jref java.util.Queue#add}} | {{Jref java.util.Queue#offer}} |
| 取出 | {{Jref java.util.Queue#remove}} | {{Jref java.util.Queue#poll}} |
| 查看 | {{Jref java.util.Queue#element}} | {{Jref java.util.Queue#peek}} |

### 顺序与队头

队列通常（但不一定）按 **FIFO（先进先出）** 顺序排列元素。例外包括：按提供的比较器或元素自然顺序排序的优先队列，以及按 LIFO（后进先出）排列的栈式队列。无论采用哪种顺序，队列的**队头（head）**都是调用 `remove()` 或 `poll()` 时会被移除的那个元素。在 FIFO 队列中，新元素都插入在队列的**队尾（tail）**；其他类型的队列可能采用不同的插入位置规则。每个 `Queue` 实现都必须说明自己的顺序属性。

### 失败常态：offer 与 add

`offer` 方法在可能时插入元素，否则返回 `false`。这一点与 `Collection.add` 不同：`Collection.add` 只能通过抛出非受检异常来表示添加失败。`offer` 专为「失败是正常情况而非异常情况」的场景设计，例如固定容量（有界）队列。

### 取出与查看

`remove()` 和 `poll()` 移除并返回队头。具体移除哪个元素取决于队列的顺序策略，不同实现的策略各不相同。这两个方法只在队列为空时的行为不同：`remove()` 抛出异常，而 `poll()` 返回 `null`。

`element()` 和 `peek()` 返回但不移除队头。这两个方法同样只在队列为空时的行为不同：`element()` 抛出异常，而 `peek()` 返回 `null`。

### 阻塞操作与 null 的限制

`Queue` 接口不定义并发编程中常见的**阻塞队列方法**（等待元素出现或等待空间可用），这些方法在继承自本接口的 `BlockingQueue` 接口中定义。

`Queue` 实现通常不允许插入 `null` 元素，不过有些实现（例如 `LinkedList`）并不禁止。即使在允许插入 `null` 的实现中，也不应该向队列插入 `null`，因为 `poll` 方法用 `null` 作为特殊返回值来表示队列中已经没有元素。

`Queue` 实现通常不定义基于元素的 `equals` 和 `hashCode`，而是继承自 `Object` 的基于身份的版本：对于元素相同但顺序属性不同的队列，基于元素的相等性并不总是有明确定义。

### 类型参数

`<E>`：本集合中保存的元素类型。

本接口是 Java Collections Framework 的成员。

### 选择实现

需要普通队列时可以用 `LinkedList` 或 `ArrayDeque`；需要按优先级出队时用 `PriorityQueue`；需要阻塞或并发队列时用 `BlockingQueue` 的实现。有界队列在满时属于正常情况的场景，应优先使用 `offer` 而不是 `add`。

**通过 `Queue` 接口使用两种形式的方法**

<!-- doctest java/util/Queue/QueueJob083.java#class-overview -->
```java
Queue<String> queue = new LinkedList<String>();
queue.offer("甲");
queue.offer("乙");
queue.add("丙");
System.out.println("入队顺序: " + queue);
// => 入队顺序: [甲, 乙, 丙]
System.out.println("peek 队头: " + queue.peek());
// => peek 队头: 甲
System.out.println("poll 出队: " + queue.poll() + "，剩余: " + queue);
// => poll 出队: 甲，剩余: [乙, 丙]
System.out.println("element 队头: " + queue.element());
// => element 队头: 乙
System.out.println("remove 出队: " + queue.remove() + "，剩余: " + queue);
// => remove 出队: 乙，剩余: [丙]
```
<!-- /doctest -->

**`Queue` 不限定为 FIFO：优先队列按优先级出队**

<!-- doctest java/util/Queue/QueueJob083.java#class-ordering -->
```java
Queue<Integer> priority = new PriorityQueue<Integer>();
priority.offer(30);
priority.offer(10);
priority.offer(20);
System.out.println("PriorityQueue 优先级顺序出队: " + priority.poll() + ", " + priority.poll() + ", " + priority.poll());
// => PriorityQueue 优先级顺序出队: 10, 20, 30
```
<!-- /doctest -->

{{Members java.util.Queue}}

## 版本兼容性

{{Compat java.util.Queue}}

{{MemberCompat java.util.Queue}}

## 参见

- [`java.util.Collection`](../Collection/index.md) —— `Queue` 继承的基础集合接口
- [`java.util.Deque`](../Deque/index.md) —— 支持两端插入与取出的双端队列
- [`java.util.LinkedList`](../LinkedList/index.md) —— 同时实现 `List` 与 `Queue` 的双向链表
- [`java.util.PriorityQueue`](../PriorityQueue/index.md) —— 按优先级排序的队列实现
- [`java.util`](../index.md) —— 本包全部类型
