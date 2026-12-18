---
title: setChanged()
compat: java.util.Observable#setChanged
---

# setChanged()

```java
protected void setChanged()
```

## 描述

> **已废弃**：`Observable` 与 `Observer` 已废弃，本成员随之废弃，新代码不应再使用。

`Observable` 的 `setChanged` 把本 `Observable` 对象标记为「已变更」，此后 `hasChanged` 方法将返回 `true`。

它是 `protected` 的，由子类在自身状态发生变化后、调用 `notifyObservers()` 之前调用。不先置位就直接调用 `notifyObservers()` 不会通知任何观察者；如果多次修改状态但只想通知一次，可以把修改做完再调用一次 `setChanged()`。`notifyObservers()` 发出通知后会自动调用 `clearChanged()` 把标记清掉。

## 返回值

没有返回值。

## 示例

**置位后通知并自动清除**

<!-- doctest java/util/Observable/ObservableOps.java#set-changed -->
```java
Counter setCounter = new Counter();
System.out.println("变更前: " + setCounter.hasChanged());
// => 变更前: false
setCounter.markChanged();
System.out.println("setChanged 后: " + setCounter.hasChanged());
// => setChanged 后: true
setCounter.notifyObservers();
System.out.println("notifyObservers 后清为: " + setCounter.hasChanged());
// => notifyObservers 后清为: false
```
<!-- /doctest -->

调用 `setChanged()` 后 `hasChanged()` 变为 `true`；调用 `notifyObservers()` 后标记被自动清除，`hasChanged()` 回到 `false`。

## 版本兼容性

{{Compat java.util.Observable#setChanged}}

## 参见

- {{Jref java.util.Observable#clearChanged}}：手动清除变更标记
- {{Jref java.util.Observable#hasChanged}}：查询当前是否处于已变更状态
- {{Jref java.util.Observable#notifyObservers}}：依赖该标记决定是否发出通知
- [`Observable`](../index.md)：这个类型的全部成员
