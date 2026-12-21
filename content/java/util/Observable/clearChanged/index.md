---
title: clearChanged()
compat: java.util.Observable#clearChanged
---

# clearChanged()

```java
protected void clearChanged()
```

## 描述

> **已废弃**：`Observable` 与 `Observer` 已废弃，本成员随之废弃，新代码不应再使用。

`Observable` 的 `clearChanged` 表示本对象已不再是「已变更」状态，或者说它已经就最近一次变更通知了所有观察者；调用之后 `hasChanged` 将返回 `false`。

该方法由 `notifyObservers` 在发出通知时自动调用，通常不需要子类手动调用。它是 `protected` 的，只有子类或同包代码可以访问，常用来在放弃通知时撤销此前 `setChanged()` 置的标记。

## 返回值

没有返回值。

## 示例

**置位与复位变更标记**

<!-- doctest java/util/Observable/ObservableOps.java#clear-changed -->
```java
Counter clearCounter = new Counter();
System.out.println("初始: " + clearCounter.hasChanged());
// => 初始: false
clearCounter.markChanged();
System.out.println("setChanged 后: " + clearCounter.hasChanged());
// => setChanged 后: true
clearCounter.clearChangedDirectly();
System.out.println("clearChanged 后: " + clearCounter.hasChanged());
// => clearChanged 后: false
```
<!-- /doctest -->

`setChanged()` 让 `hasChanged()` 变成 `true`，`clearChanged()` 再把它复位成 `false`。

## 版本兼容性

{{Compat java.util.Observable#clearChanged}}

## 参见

- {{Jref java.util.Observable#setChanged}}：标记对象已变更
- {{Jref java.util.Observable#hasChanged}}：查询当前是否处于已变更状态
- {{Jref java.util.Observable#notifyObservers}}：通知完毕后会自动调用 `clearChanged`
- [`Observable`](../index.md)：这个类型的全部成员
