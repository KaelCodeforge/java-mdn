---
title: countObservers()
compat: java.util.Observable#countObservers
---

# countObservers()

```java
public int countObservers()
```

## 描述

> **已废弃**：`Observable` 与 `Observer` 已废弃，本成员随之废弃，新代码不应再使用。

`Observable` 的 `countObservers` 返回当前注册在这个 `Observable` 对象上的观察者数量。

新创建的对象返回 `0`；`addObserver` 成功添加一个新观察者时加一，`deleteObserver` 删掉已注册的观察者时减一，`deleteObservers` 清空后归零。重复添加同一个观察者不会让数量增加。

## 返回值

返回 `int`：本对象当前的观察者数量；没有观察者时返回 `0`。

## 示例

**添加、重复与删除对计数的影响**

<!-- doctest java/util/Observable/ObservableOps.java#count-observers -->
```java
Counter countCounter = new Counter();
System.out.println("空: " + countCounter.countObservers());
// => 空: 0
Recorder one = new Recorder("one");
countCounter.addObserver(one);
System.out.println("加一个: " + countCounter.countObservers());
// => 加一个: 1
countCounter.addObserver(new Recorder("two"));
System.out.println("加两个: " + countCounter.countObservers());
// => 加两个: 2
countCounter.deleteObserver(one);
System.out.println("删一个: " + countCounter.countObservers());
// => 删一个: 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Observable#countObservers}}

## 参见

- {{Jref java.util.Observable#addObserver}}：增加观察者
- {{Jref java.util.Observable#deleteObserver}}：删除观察者
- [`Observable`](../index.md)：这个类型的全部成员
