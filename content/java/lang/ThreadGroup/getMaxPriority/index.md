---
title: getMaxPriority()
compat: java.lang.ThreadGroup#getMaxPriority
---

# getMaxPriority()

```java
public final int getMaxPriority()
```

## 描述

`getMaxPriority()` 返回本线程组的最大优先级。属于这个组的线程，优先级不能高于这个上限。

新创建的线程组继承父组的最大优先级；之后可以用 {{Jref java.lang.ThreadGroup#setMaxPriority}} 调整，子组会随之递归更新。这个上限只约束之后的行为，已经被设为更高优先级的线程不受影响。

## 返回值

`int`：本线程组中线程允许拥有的最大优先级，取值在 `Thread.MIN_PRIORITY` 到 `Thread.MAX_PRIORITY` 之间。返回的是当前保存的优先级数值，不是对象引用。

## 示例

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#getMaxPriority-basic -->
```java
ThreadGroup priority = new ThreadGroup("priority-group");
System.out.println("默认继承父组的最大优先级 -> "
        + (priority.getMaxPriority() == priority.getParent().getMaxPriority()));
// => 默认继承父组的最大优先级 -> true
priority.setMaxPriority(3);
System.out.println("setMaxPriority(3) 后 -> " + priority.getMaxPriority());
// => setMaxPriority(3) 后 -> 3
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#getMaxPriority}}

## 参见

- {{Jref java.lang.ThreadGroup#setMaxPriority}}：修改本组的最大优先级
- {{Jref java.lang.Thread#MAX_PRIORITY}} / {{Jref java.lang.Thread#MIN_PRIORITY}}：优先级的合法范围
- [`ThreadGroup`](../index.md)：这个类型的全部成员
