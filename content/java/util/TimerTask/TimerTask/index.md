---
title: TimerTask(...)
compat: java.util.TimerTask#TimerTask
---

# TimerTask(...)

```java
protected TimerTask()
```

## 描述

`TimerTask` 的受保护构造器，创建一个新的定时任务对象。它只能由子类的构造器通过 `super()` 调用；因为 `TimerTask` 是抽象类，实际使用时总是先定义一个子类（或匿名类），再在子类里实例化。

新建的任务处于「尚未调度」状态，此时调用 `cancel()` 会返回 `false`。要让它执行，需要把它交给 `Timer` 的 `schedule` 或 `scheduleAtFixedRate` 方法。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/TimerTask/TimerTaskBasics.java#constructor -->
```java
NamedTask named = new NamedTask("named");
System.out.println("子类实例也是 TimerTask -> " + (named instanceof TimerTask));
// => 子类实例也是 TimerTask -> true
System.out.println("实现了 Runnable -> " + (named instanceof Runnable));
// => 实现了 Runnable -> true
System.out.println("从未调度就取消 -> " + named.cancel());
// => 从未调度就取消 -> false
```
<!-- /doctest -->

`NamedTask` 继承 `TimerTask`，它的构造器隐式或显式调用 `super()` 初始化父类部分；得到的实例既是 `TimerTask`，也实现了 `Runnable`，在还没被调度时取消返回 `false`。

## 版本兼容性

{{Compat java.util.TimerTask#TimerTask}}

## 参见

- {{Jref java.util.TimerTask#run}} —— 子类必须实现的任务内容
- {{Jref java.util.TimerTask#cancel}} —— 取消任务
- [`TimerTask`](../index.md) —— 这个类型的全部成员
- [`Timer`](../../Timer/) —— 负责调度 `TimerTask` 的定时器
