---
title: getPriority()
compat: java.lang.Thread#getPriority
---

# getPriority()

```java
public final int getPriority()
```

## 描述

`Thread` 的实例方法 **`getPriority()`** 返回这个线程的优先级。新线程创建时继承创建者的优先级；大多数程序里创建者主线程的优先级是 `NORM_PRIORITY`（`5`），所以新线程通常返回 `5`。优先级可以用 `setPriority` 修改，它只是给线程调度器的提示，具体调度行为依平台而定。

## 返回值

返回 `int` 类型的线程优先级，取值在 `MIN_PRIORITY`（`1`）到 `MAX_PRIORITY`（`10`）之间；未修改过优先级的新线程通常返回 `5`（`NORM_PRIORITY`）。

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Basics.java#getPriority-basic -->
```java
Thread thread = new Thread(() -> {}, "priority-demo");
System.out.println("新线程默认优先级 -> " + thread.getPriority());
// => 新线程默认优先级 -> 5
thread.setPriority(8);
System.out.println("setPriority(8) 后 -> " + thread.getPriority());
// => setPriority(8) 后 -> 8
System.out.println("当前线程优先级 -> " + Thread.currentThread().getPriority());
// => 当前线程优先级 -> 5
System.out.println("8 不等于 NORM_PRIORITY -> " + (thread.getPriority() != Thread.NORM_PRIORITY));
// => 8 不等于 NORM_PRIORITY -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#getPriority}}

## 参见

- {{Jref java.lang.Thread#setPriority}} —— 修改线程优先级
- {{Jref java.lang.Thread#NORM_PRIORITY}} —— 默认优先级 `5`
- {{Jref java.lang.Thread#MIN_PRIORITY}} —— 最低优先级 `1`
- {{Jref java.lang.Thread#MAX_PRIORITY}} —— 最高优先级 `10`
- [`Thread`](../index.md) —— 这个类型的全部成员
