---
title: get()
compat: java.lang.ThreadLocal#get
---

# get()

```java
public T get()
```

## 描述

返回当前线程在 `ThreadLocal` 变量里的那份副本的值。如果当前线程还没有值，就先把它初始化为 `initialValue` 方法返回的值（用 `withInitial` 创建时则是调用 `Supplier.get()` 的结果）。

每个线程各自初始化，互不影响：一个线程第一次调用 `get` 触发初始化，不会改变其他线程的值。初始化只发生一次；之后除非调用了 {{Jref java.lang.ThreadLocal#set}} 或 {{Jref java.lang.ThreadLocal#remove}}，否则再次 `get` 直接返回已有值，不会重复调用 `initialValue`。

## 返回值

返回当前线程在这个线程局部变量中的值。当前线程没有值时会先调用 `initialValue()` 初始化再返回：默认实现返回 `null`，`withInitial` 的 supplier 返回什么就得到什么（supplier 也可以返回 `null`）。

## 示例

<!-- doctest java/lang/ThreadLocal/ThreadLocalBasics.java#get -->
```java
AtomicInteger created = new AtomicInteger();
ThreadLocal<Integer> sequence = ThreadLocal.withInitial(created::incrementAndGet);
System.out.println("第一次 get 触发初始化: " + sequence.get());
// => 第一次 get 触发初始化: 1
System.out.println("第二次 get 不再初始化: " + sequence.get());
// => 第二次 get 不再初始化: 1
System.out.println("初始化器调用次数: " + created.get());
// => 初始化器调用次数: 1
runThread("seq-worker", () -> {
    System.out.println("子线程第一次 get: " + sequence.get());
// => 子线程第一次 get: 2
    System.out.println("子线程第二次 get: " + sequence.get());
// => 子线程第二次 get: 2
});
System.out.println("子线程用完后主线程仍为: " + sequence.get());
// => 子线程用完后主线程仍为: 1
```
<!-- /doctest -->

主线程第一次 `get` 打印 `1`，第二次仍是 `1`，初始化器总共只被调用一次；子线程第一次 `get` 在自己的副本上触发初始化得到 `2`，第二次同样是 `2`；子线程结束后主线程读到的仍是自己的 `1`。

## 版本兼容性

{{Compat java.lang.ThreadLocal#get}}

## 参见

- {{Jref java.lang.ThreadLocal#initialValue}} —— 没有值时 `get` 调用的初始化钩子
- {{Jref java.lang.ThreadLocal#withInitial}} —— 用 `Supplier` 提供初始值
- {{Jref java.lang.ThreadLocal#set}} / {{Jref java.lang.ThreadLocal#remove}} —— 修改或清除当前线程的值
- [`ThreadLocal`](../index.md) —— 这个类型的全部成员
