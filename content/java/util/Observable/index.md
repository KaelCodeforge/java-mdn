---
title: Observable
compat: java.util.Observable
---

# Observable

**`Observable`** 是观察者模式中被观察的一方（模型-视图范式里的「数据」）：对象状态变化后调用 `notifyObservers()`，所有注册过的 `Observer` 都会收到 `update` 回调。它可以被继承，用来表示应用程序希望被观察的对象。

## 描述

```java
public class Observable
```

一个可观察对象可以有零个或多个观察者。观察者可以是任何实现了 `Observer` 接口的对象。当可观察实例发生变化后，应用调用该 `Observable` 的 `notifyObservers` 方法，就会通过调用每个观察者的 `update` 方法把变化通知给它们。

**通知顺序不作规定**：`Observable` 中提供的默认实现按观察者注册时的顺序发送通知，但子类可以改变这个顺序、不保证任何顺序、在单独的线程上投递通知，也可以按自己的选择保证子类遵循某种顺序。

需要特别区分：这里的通知机制**与线程无关**，和 `Object` 类的 `wait` / `notify` 机制完全不是一回事。

可观察对象刚创建时，它的观察者集合是空的。两个观察者是否被视为同一个，当且仅当它们的 `equals` 方法返回 `true`。

**变更标记与通知**：`Observable` 内部维护一个「已变更」标记。`setChanged()` 与 `clearChanged()` 都是 `protected` 方法，通常由子类在自己的状态修改后调用 `setChanged()` 置位，再调用 `notifyObservers()`；`notifyObservers` 只有在标记为已变更时才通知观察者，通知完毕后自动调用 `clearChanged()` 把标记复位。没有调用过 `setChanged()` 时调用 `notifyObservers()` 不会发出任何通知。默认实现先同步地取出观察者快照并清掉标记，再在锁外依次回调各观察者的 `update`，避免在回调期间持有对象监视器。

**已废弃的接口**：该类连同 `Observer` 接口已被官方标记为废弃。官方说明其事件模型能力有限：通知顺序未指定，而且状态变化与通知并不是一一对应的。需要更丰富的事件模型可考虑 `java.beans` 包；需要线程间可靠且有顺序的消息传递可考虑 `java.util.concurrent` 包中的并发数据结构；需要响应式流风格的编程可参考 `java.util.concurrent.Flow` API。

## 示例

**子类置位变更标记并通知观察者**

<!-- doctest java/util/Observable/ObservableOps.java#overview -->
```java
Counter counter = new Counter();
Recorder first = new Recorder("first");
Recorder second = new Recorder("second");
counter.addObserver(first);
counter.addObserver(second);
counter.increment();
counter.notifyObservers("value=" + counter.value());
System.out.println("value=" + counter.value() + "，观察者数=" + counter.countObservers());
// => value=1，观察者数=2
System.out.println("first 收到: " + first.log);
// => first 收到: [value=1]
System.out.println("second 收到: " + second.log);
// => second 收到: [value=1]
System.out.println("通知后 hasChanged: " + counter.hasChanged());
// => 通知后 hasChanged: false
counter.increment();
counter.notifyObservers();
System.out.println("无参通知后 first 收到: " + first.log);
// => 无参通知后 first 收到: [value=1][null]
```
<!-- /doctest -->

`increment()` 在修改值之后调用 `setChanged()`，随后 `notifyObservers` 把变更播给两个观察者并自动清除标记；第二次不带参数的通知把 `null` 作为参数传给 `update`。

## 成员一览

{{Members java.util.Observable}}

## 版本兼容性

{{Compat java.util.Observable}}

{{MemberCompat java.util.Observable}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`Observer`](../Observer/index.md)：观察者接口，其 `update` 方法接收通知
