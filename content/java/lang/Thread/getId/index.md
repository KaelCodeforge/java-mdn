---
title: getId()
compat: java.lang.Thread#getId
---

# getId()

```java
public long getId()
```

## 描述

> **已废弃**：`Thread.getId()` 已废弃，新代码应改用 `Thread.threadId()`。

`Thread` 的实例方法 **`getId()`** 返回这个线程的标识符。

## 返回值

返回 `long` 类型的线程 ID。它是在创建线程时生成的正数，在整个生命周期内唯一且保持不变；线程终止之后，这个 ID 可能被后续创建的新线程复用。同一个线程多次调用 `getId()` 得到相同的值，不同存活线程的 ID 不同。

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Basics.java#getId-basic -->
```java
Thread a = new Thread(() -> {}, "id-a");
Thread b = new Thread(() -> {}, "id-b");
System.out.println("a.getId() 为正数 -> " + (a.getId() > 0));
// => a.getId() 为正数 -> true
System.out.println("同一线程多次调用返回相同 ID -> " + (a.getId() == a.getId()));
// => 同一线程多次调用返回相同 ID -> true
System.out.println("不同线程的 ID 不同 -> " + (a.getId() != b.getId()));
// => 不同线程的 ID 不同 -> true
System.out.println("当前线程 ID 为正数 -> " + (Thread.currentThread().getId() > 0));
// => 当前线程 ID 为正数 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#getId}}

## 参见

- {{Jref java.lang.Thread#getName}} —— 线程的可读名称（不同线程可能同名）
- {{Jref java.lang.Thread#currentThread}} —— 取得当前正在执行的线程
- [`Thread`](../index.md) —— 这个类型的全部成员
