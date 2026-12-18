---
title: Observable(...)
compat: java.util.Observable#Observable
---

# Observable(...)

```java
public Observable()
```

## 描述

> **已废弃**：`Observable` 与 `Observer` 已废弃，本成员随之废弃，新代码不应再使用。

`Observable` 的构造器：创建一个观察者集合为空、变更标记为 `false` 的可观察对象。

刚创建的对象还没有任何观察者，`countObservers()` 返回 `0`，`hasChanged()` 返回 `false`。

## 返回值

没有返回值。

## 示例

**构造一个空的可观察对象**

<!-- doctest java/util/Observable/ObservableOps.java#constructor-empty -->
```java
Observable empty = new Observable();
System.out.println("初始观察者数: " + empty.countObservers());
// => 初始观察者数: 0
System.out.println("初始 hasChanged: " + empty.hasChanged());
// => 初始 hasChanged: false
```
<!-- /doctest -->

初始状态下 `hasChanged()` 为 `false`，直接调用 `notifyObservers()` 什么也不会发生；要先通过子类调用 `setChanged()` 置位。

## 版本兼容性

{{Compat java.util.Observable#Observable}}

## 参见

- {{Jref java.util.Observable#addObserver}}：注册观察者
- {{Jref java.util.Observable#setChanged}}：标记对象已变更
- [`Observable`](../index.md)：这个类型的全部成员
