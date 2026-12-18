---
title: AbstractQueue(...)
compat: java.util.AbstractQueue#AbstractQueue
---

# AbstractQueue(...)

```java
protected AbstractQueue()
```

## 描述

供子类使用的受保护构造器。子类构造器会隐式或显式地通过 `super()` 调用它，完成队列骨架的初始化。

`AbstractQueue` 是抽象类，不能直接 `new`；这个构造器是 `protected` 的，只有继承它的子类能调用。构造器本身不做额外工作，子类需要自己维护存储结构并实现 `offer`、`peek`、`poll`、`size`、`iterator`。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/AbstractQueue/AbstractQueueBasics.java#constructor -->
```java
// BoundedQueue 继承 AbstractQueue，它的构造器会自动调用 AbstractQueue 的 protected 无参构造器
BoundedQueue<Integer> numbers = new BoundedQueue<Integer>(2);
System.out.println("子类构造器调用 protected 的 super(), 初始为空: " + numbers.isEmpty());
// => 子类构造器调用 protected 的 super(), 初始为空: true
numbers.add(1);
System.out.println("入队后: " + numbers);
// => 入队后: [1]
```
<!-- /doctest -->

`BoundedQueue` 的构造器没有写 `super()`，编译器会自动调用 `AbstractQueue` 的 `protected` 无参构造器。创建出来的队列初始为空，第一次 `add` 后可以正常入队。

## 版本兼容性

{{Compat java.util.AbstractQueue#AbstractQueue}}

## 参见

- {{Jref java.util.AbstractQueue#add}} —— 依赖子类 `offer` 的入队方法
- {{Jref java.util.AbstractQueue#element}} / {{Jref java.util.AbstractQueue#remove}} —— 依赖子类 `peek` / `poll` 的取队头方法
- [`AbstractQueue`](../index.md) —— 这个类型的全部成员
