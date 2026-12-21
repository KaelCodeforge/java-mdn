---
title: remove()
compat: java.lang.ThreadLocal#remove
---

# remove()

```java
public void remove()
```

## 描述

移除当前线程在这个线程局部变量里的值。之后如果当前线程再次读取它，会重新调用 {{Jref java.lang.ThreadLocal#initialValue}} 初始化，除非这期间当前线程又调用了 {{Jref java.lang.ThreadLocal#set}}。

它只影响调用 `remove` 的那个线程：其他线程各自持有的副本不受影响。由于 `initialValue` 可能在同一个线程里被多次调用，使用它会带来多次初始化的结果。

在线程池等会复用线程的场景里，用完线程局部变量后调用 `remove` 可以避免线程下次执行别的任务时读到上一次残留的值。

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/ThreadLocal/ThreadLocalBasics.java#remove -->
```java
AtomicInteger sessions = new AtomicInteger();
ThreadLocal<String> session = ThreadLocal.withInitial(() -> "会话#" + sessions.incrementAndGet());
System.out.println("初始: " + session.get());
// => 初始: 会话#1
session.set("修改后的会话");
System.out.println("修改后: " + session.get());
// => 修改后: 修改后的会话
runThread("other", () -> System.out.println("其他线程看到: " + session.get()));
// => 其他线程看到: 会话#2
session.remove();
System.out.println("remove 之后重新初始化: " + session.get());
// => remove 之后重新初始化: 会话#3
runThread("remove-worker", () -> {
    session.set("子线程值");
    session.remove();
    System.out.println("子线程 remove 后重新 get: " + session.get());
// => 子线程 remove 后重新 get: 会话#4
});
System.out.println("主线程仍是: " + session.get() + "，初始化次数: " + sessions.get());
// => 主线程仍是: 会话#3，初始化次数: 4
```
<!-- /doctest -->

每个线程第一次 `get` 各自初始化：主线程拿到 `会话#1`，子线程拿到 `会话#2`，说明子线程看不到主线程的值。主线程 `remove` 之后再 `get` 重新初始化得到 `会话#3`；子线程在 `remove` 之后再次 `get` 也重新初始化得到 `会话#4`，主线程最后读到的仍是自己的 `会话#3`。

## 版本兼容性

{{Compat java.lang.ThreadLocal#remove}}

## 参见

- {{Jref java.lang.ThreadLocal#get}} —— 移除后再次读取会触发重新初始化
- {{Jref java.lang.ThreadLocal#initialValue}} —— 重新初始化时调用的方法
- {{Jref java.lang.ThreadLocal#set}} —— 移除后重新设置值
- [`ThreadLocal`](../index.md) —— 这个类型的全部成员
