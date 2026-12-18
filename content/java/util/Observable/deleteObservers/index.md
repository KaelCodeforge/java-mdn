---
title: deleteObservers()
compat: java.util.Observable#deleteObservers
---

# deleteObservers()

```java
public void deleteObservers()
```

## 描述

> **已废弃**：`Observable` 与 `Observer` 已废弃，本成员随之废弃，新代码不应再使用。

`Observable` 的 `deleteObservers` 清空观察者列表，使本对象不再拥有任何观察者。

调用后 `countObservers()` 返回 `0`，后续即使发生了变更并调用 `notifyObservers()`，也不会再通知任何人。已经删除的观察者若要重新接收通知，需要再次调用 `addObserver`。

## 返回值

没有返回值。

## 示例

**一次清空所有观察者**

<!-- doctest java/util/Observable/ObservableOps.java#delete-observers -->
```java
Counter clearAllCounter = new Counter();
clearAllCounter.addObserver(new Recorder("a"));
clearAllCounter.addObserver(new Recorder("b"));
System.out.println("清空前: " + clearAllCounter.countObservers());
// => 清空前: 2
clearAllCounter.deleteObservers();
System.out.println("清空后: " + clearAllCounter.countObservers());
// => 清空后: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Observable#deleteObservers}}

## 参见

- {{Jref java.util.Observable#deleteObserver}}：只删除一个观察者
- {{Jref java.util.Observable#addObserver}}：重新注册观察者
- [`Observable`](../index.md)：这个类型的全部成员
