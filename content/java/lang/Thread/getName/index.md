---
title: getName()
compat: java.lang.Thread#getName
---

# getName()

```java
public final String getName()
```

## 描述

`Thread` 的实例方法 **`getName()`** 返回这个线程的名称。

## 返回值

返回 `String` 类型的线程名称，永远不会为 `null`。名称在构造时确定：显式传入了 `name` 就是传入的字符串，没有指定时自动生成，形式为 `"Thread-" + n`；之后可以通过 `setName` 修改。名称只用于标识和排查问题，多个线程可以拥有相同的名称，所以不能用名称当作唯一标识（需要唯一标识用 `getId()`）。

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Basics.java#getName-basic -->
```java
Thread named = new Thread(() -> {}, "data-loader");
Thread unnamed = new Thread();
System.out.println("显式名称 -> " + named.getName());
// => 显式名称 -> data-loader
System.out.println("自动生成名称以 Thread- 开头 -> " + unnamed.getName().startsWith("Thread-"));
// => 自动生成名称以 Thread- 开头 -> true
System.out.println("当前线程名称 -> " + Thread.currentThread().getName());
// => 当前线程名称 -> main
unnamed.setName("renamed-worker");
System.out.println("setName 之后 -> " + unnamed.getName());
// => setName 之后 -> renamed-worker
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#getName}}

## 参见

- {{Jref java.lang.Thread#setName}} —— 修改线程名称
- {{Jref java.lang.Thread#Thread}} —— 构造时指定名称
- {{Jref java.lang.Thread#getId}} —— 唯一且不变的线程标识符
- [`Thread`](../index.md) —— 这个类型的全部成员
