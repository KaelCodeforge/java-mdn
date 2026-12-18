---
title: InheritableThreadLocal(...)
compat: java.lang.InheritableThreadLocal#InheritableThreadLocal
---

# InheritableThreadLocal(...)

```java
public InheritableThreadLocal()
```

## 描述

构造一个新的**可继承线程局部变量**。刚构造时没有任何线程为它存过值，所以在第一次 `set` 之前调用 `get()` 得到的是 `initialValue()` 的结果，默认是 `null`。

## 返回值

没有返回值。

## 示例

构造后先读、再写、再移除，观察默认初值与 `ThreadLocal` 继承来的读写行为。

<!-- doctest java/lang/InheritableThreadLocal/InheritableThreadLocalBasics.java#InheritableThreadLocal-ctor -->
```java
InheritableThreadLocal<String> ctor = new InheritableThreadLocal<String>();
System.out.println("set 之前 get(): " + ctor.get());
// => set 之前 get(): null
ctor.set("trace-001");
System.out.println("set 之后 get(): " + ctor.get());
// => set 之后 get(): trace-001
ctor.remove();
System.out.println("remove 之后 get(): " + ctor.get());
// => remove 之后 get(): null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.InheritableThreadLocal#InheritableThreadLocal}}

## 参见

- {{Jref java.lang.InheritableThreadLocal#childValue}} —— 子线程继承时如何由父线程的值算出初始值
- [`InheritableThreadLocal`](../index.md) —— 这个类型的全部成员
