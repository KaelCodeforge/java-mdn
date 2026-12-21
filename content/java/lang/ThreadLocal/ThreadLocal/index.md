---
title: ThreadLocal(...)
compat: java.lang.ThreadLocal#ThreadLocal
---

# ThreadLocal(...)

```java
public ThreadLocal()
```

## 描述

创建线程局部变量。构造出的实例本身不保存值，每个线程在调用 `get` / `set` 时才拥有属于自己的那一份副本。

只用无参构造器创建时，初始值来自 {{Jref java.lang.ThreadLocal#initialValue}} 的默认实现，也就是 `null`。如果希望每个线程第一次读取时就有非 `null` 的初始值，可以在创建时用 {{Jref java.lang.ThreadLocal#withInitial}} 传入一个 `Supplier`，或者继承 `ThreadLocal` 并重写 `initialValue`。

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/ThreadLocal/ThreadLocalBasics.java#constructor -->
```java
ThreadLocal<String> plain = new ThreadLocal<String>();
System.out.println("未赋值时 get: " + plain.get());
// => 未赋值时 get: null
plain.set("hello");
System.out.println("set 之后 get: " + plain.get());
// => set 之后 get: hello
System.out.println("另一个新实例互不影响: " + new ThreadLocal<String>().get());
// => 另一个新实例互不影响: null
```
<!-- /doctest -->

新建的 `ThreadLocal` 在当前线程里还没有值时，`get()` 返回 `null`；`set("hello")` 之后再 `get()` 得到 `hello`。另一个新建的 `ThreadLocal` 实例是独立的变量，不会共享这份值。

## 版本兼容性

{{Compat java.lang.ThreadLocal#ThreadLocal}}

## 参见

- {{Jref java.lang.ThreadLocal#withInitial}} —— 用 `Supplier` 提供初始值的工厂方法
- {{Jref java.lang.ThreadLocal#initialValue}} —— 子类可重写它以自定义初始值
- {{Jref java.lang.ThreadLocal#get}} / {{Jref java.lang.ThreadLocal#set}} —— 读写当前线程的副本
- [`ThreadLocal`](../index.md) —— 这个类型的全部成员
