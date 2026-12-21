---
title: NORM_PRIORITY
compat: java.lang.Thread#NORM_PRIORITY
---

# NORM_PRIORITY

```java
public static final int NORM_PRIORITY
```

## 描述

`Thread` 的 **`NORM_PRIORITY`** 常量表示分配给线程的默认优先级，值为 `5`。

## 字段值

类型 `int`，`static final`，值恒为 `5`。创建新线程时，它并不会自动取 `NORM_PRIORITY`，而是**继承创建它的那个线程的优先级**；大多数程序里主线程的优先级就是 `NORM_PRIORITY`，所以新线程通常表现为 `5`。

优先级范围是 `MIN_PRIORITY`（`1`）到 `MAX_PRIORITY`（`10`）。它只是调度提示，不能用来保证线程之间的执行次序。

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Basics.java#NORM_PRIORITY-basic -->
```java
System.out.println("Thread.NORM_PRIORITY -> " + Thread.NORM_PRIORITY);
// => Thread.NORM_PRIORITY -> 5
Thread normal = new Thread(() -> {}, "normal-priority");
System.out.println("新线程默认继承创建者优先级 -> " + normal.getPriority());
// => 新线程默认继承创建者优先级 -> 5
System.out.println("当前线程优先级 -> " + Thread.currentThread().getPriority());
// => 当前线程优先级 -> 5
System.out.println("默认值等于 NORM_PRIORITY -> " + (normal.getPriority() == Thread.NORM_PRIORITY));
// => 默认值等于 NORM_PRIORITY -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#NORM_PRIORITY}}

## 参见

- {{Jref java.lang.Thread#MIN_PRIORITY}} —— 最低优先级 `1`
- {{Jref java.lang.Thread#MAX_PRIORITY}} —— 最高优先级 `10`
- {{Jref java.lang.Thread#getPriority}} —— 读取线程当前的优先级
- {{Jref java.lang.Thread#setPriority}} —— 修改线程的优先级
- [`Thread`](../index.md) —— 这个类型的全部成员
