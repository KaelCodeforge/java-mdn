---
title: ArrayDeque
compat: java.util.ArrayDeque
---

# ArrayDeque

**`ArrayDeque`** 是用可扩容环形数组实现的双端队列（`Deque`）：队头和队尾都能以 O(1) 均摊时间插入或删除，没有容量限制，不允许 `null` 元素；作为栈使用时比 `Stack` 快，作为队列使用时比 `LinkedList` 快。

## 描述

`ArrayDeque<E>` 是 `Deque` 接口的**可调整大小数组实现**，类型参数 `E` 表示此集合中元素的类型。数组双端队列没有容量限制，需要时会自动扩容以容纳更多元素。它不是线程安全的：在没有外部同步的情况下，不支持多个线程并发访问。队列中**不允许 `null` 元素**，任何插入 `null` 的操作都会抛出 `NullPointerException`。

```java
public class ArrayDeque<E> extends java.util.AbstractCollection<E> implements java.util.Deque<E>, Cloneable, java.io.Serializable
```

作为栈使用时它比 `Stack` 快，作为队列使用时比 `LinkedList` 快。由于底层是连续数组，遍历和随机位置（通过迭代器）的访问都比链表更缓存友好。

### 时间复杂度

绝大多数 `ArrayDeque` 操作的均摊时间复杂度是 **O(1)**。例外包括 `remove(Object)`、`removeFirstOccurrence`、`removeLastOccurrence`、`contains`、`iterator.remove()` 以及批量操作，它们都需要线性时间。

### 迭代器与快速失败

本类的 `iterator` 方法返回的迭代器是**快速失败（fail-fast）**的：在迭代器创建之后，只要双端队列被修改（以任何方式，除了通过迭代器自身的 `remove` 方法），迭代器通常就会抛出 `ConcurrentModificationException`。这样在并发修改发生时，迭代器会快速而干净地失败，而不是冒着不确定时间出现任意、非确定性行为的风险。

需要注意，迭代器的快速失败行为**无法得到保证**：一般来说，在存在非同步并发修改的情况下不可能作出任何硬性保证，快速失败迭代器只是尽力而为地抛出 `ConcurrentModificationException`。因此，编写依赖该异常保证正确性的程序是错误的，快速失败的迭代器行为**只应用于检测 bug**。

本类及其迭代器实现了 `Collection` 接口和 `Iterator` 接口的所有**可选**方法。本类是 Java Collections Framework 的成员。

### 常用操作对照

双端队列的两端方法成对出现，按「失败时怎么办」分成两组：

| 动作 | 抛异常版本 | 返回特殊值版本 |
|---|---|---|
| 队头插入 | {{Jref java.util.ArrayDeque#addFirst}} | {{Jref java.util.ArrayDeque#offerFirst}} |
| 队尾插入 | {{Jref java.util.ArrayDeque#addLast}} | {{Jref java.util.ArrayDeque#offerLast}} |
| 查看队头 | {{Jref java.util.ArrayDeque#getFirst}} | {{Jref java.util.ArrayDeque#peekFirst}} |
| 查看队尾 | {{Jref java.util.ArrayDeque#getLast}} | {{Jref java.util.ArrayDeque#peekLast}} |
| 移除队头 | {{Jref java.util.ArrayDeque#removeFirst}} | {{Jref java.util.ArrayDeque#pollFirst}} |
| 移除队尾 | {{Jref java.util.ArrayDeque#removeLast}} | {{Jref java.util.ArrayDeque#pollLast}} |

`add` / `offer` 等价于尾部版本，`remove` / `poll` / `element` / `peek` 对应 `Queue` 接口的队头操作；作为栈使用时可直接用 `push`（等价于 `addFirst`）和 `pop`（等价于 `removeFirst`）。

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#class-overview -->
```java
{
    ArrayDeque<String> queue = new ArrayDeque<>();
    queue.offerLast("中间");
    queue.offerFirst("最前");
    queue.offerLast("最后");
    System.out.println("从队头到队尾 -> " + queue);
// => 从队头到队尾 -> [最前, 中间, 最后]
    queue.push("栈顶");
    System.out.println("push 后 -> " + queue);
// => push 后 -> [栈顶, 最前, 中间, 最后]
    System.out.println("pop -> " + queue.pop() + "，剩余 " + queue);
// => pop -> 栈顶，剩余 [最前, 中间, 最后]
    System.out.println("poll -> " + queue.poll() + "，剩余 " + queue);
// => poll -> 最前，剩余 [中间, 最后]
}
```
<!-- /doctest -->

{{Members java.util.ArrayDeque}}

## 版本兼容性

{{Compat java.util.ArrayDeque}}

{{MemberCompat java.util.ArrayDeque}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`Deque`](../Deque/index.md)：双端队列接口
- [`Queue`](../Queue/index.md)：队列接口
- [`LinkedList`](../LinkedList/index.md)：同样实现 `Deque` 的双向链表
- [`Stack`](../Stack/index.md)：旧的栈实现
