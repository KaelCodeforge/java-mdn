---
title: AbstractQueue
compat: java.util.AbstractQueue
---

# AbstractQueue

**`AbstractQueue<E>`** 是 `Queue` 的骨架实现：它基于 `offer`、`poll`、`peek` 自动实现了 `add`、`remove`、`element`、`clear` 和 `addAll`，子类只需要实现少数几个基础方法，就能得到一个完整的队列。

## 描述

这个类为部分 `Queue` 操作提供骨架实现。这些实现适用于底层实现**不允许 `null` 元素**的场景。

`add`、`remove`、`element` 三个方法分别建立在 `offer`、`poll`、`peek` 之上，但失败时不是通过返回 `false` 或 `null` 来指示，而是抛出异常：

| 抛出异常的方法 | 基于 | 失败时的表现 |
|---|---|---|
| `add` | `offer` | `offer` 返回 `false` 时抛 `IllegalStateException` |
| `remove` | `poll` | `poll` 返回 `null`（队列为空）时抛 `NoSuchElementException` |
| `element` | `peek` | `peek` 返回 `null`（队列为空）时抛 `NoSuchElementException` |

继承这个类的 `Queue` 实现，至少要定义不允许插入 `null` 元素的 `offer`，以及 `peek`、`poll`、`size` 和 `iterator`。通常还会重写更多方法。如果这些要求无法满足，应该改为继承 {{Jref java.util.AbstractCollection#AbstractCollection}}。类型参数 `E` 表示本集合持有的元素类型。本类是 Java Collections Framework 的一员。

```java
public abstract class AbstractQueue<E> extends java.util.AbstractCollection<E> implements java.util.Queue<E>
```

类里其余默认实现的行为：

- {{Jref java.util.AbstractQueue#clear}}：反复调用 `poll` 直到返回 `null`，因此依赖 `poll` 以 `null` 表示队列为空。
- {{Jref java.util.AbstractQueue#addAll}}：遍历指定集合，依次对每个元素调用 `add`；检测到把自己 `addAll` 给自己时直接抛出 `IllegalArgumentException`。

常用成员：

| 想做的事 | 成员 |
|---|---|
| 供子类调用的构造器 | [`AbstractQueue(...)`](AbstractQueue/index.md) |
| 入队，失败抛异常 | {{Jref java.util.AbstractQueue#add}}、{{Jref java.util.AbstractQueue#addAll}} |
| 取队头并移除，空队列抛异常 | {{Jref java.util.AbstractQueue#remove}} |
| 取队头不移除，空队列抛异常 | {{Jref java.util.AbstractQueue#element}} |
| 清空队列 | {{Jref java.util.AbstractQueue#clear}} |

## 示例

<!-- doctest java/util/AbstractQueue/AbstractQueueBasics.java#class-basics -->
```java
BoundedQueue<String> queue = new BoundedQueue<String>(3);
queue.add("a");
queue.add("b");
System.out.println("通过 add 入队两个元素: " + queue);
// => 通过 add 入队两个元素: [a, b]
System.out.println("element 取队头不移除: " + queue.element());
// => element 取队头不移除: a
System.out.println("remove 取队头并移除: " + queue.remove());
// => remove 取队头并移除: a
System.out.println("剩余元素: " + queue);
// => 剩余元素: [b]
```
<!-- /doctest -->

示例里的 `BoundedQueue` 只实现了 `offer`、`peek`、`poll`、`size`、`iterator`，`add`、`element`、`remove` 全部来自 `AbstractQueue`：`add` 成功入队，`element` 只读不移除，`remove` 取出并移除队头。

{{Members java.util.AbstractQueue}}

## 版本兼容性

{{Compat java.util.AbstractQueue}}

{{MemberCompat java.util.AbstractQueue}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`AbstractCollection`](../AbstractCollection/index.md) —— 不实现 `Queue` 接口时的另一种骨架父类
- {{Jref java.util.Queue#offer}} / {{Jref java.util.Queue#poll}} / {{Jref java.util.Queue#peek}} —— 子类必须实现的三个队列基础操作
