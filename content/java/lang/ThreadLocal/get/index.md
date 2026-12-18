---
title: get()
compat: java.lang.ThreadLocal#get
generated: true
---

# get()

`ThreadLocal` 的 `get` 是实例方法，不接收参数，返回 `T`。

```java
public T get()
```

> 规范原文：Returns the value in the current thread's copy of this thread-local variable. If the variable has no value for the current thread, it is first initialized to the value returned by an invocation of the #initialValue method

## 返回值

the current thread's value of this thread-local

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadLocal#get}}

## 参见

- {{Jref java.lang.ThreadLocal#initialValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadLocal#remove}} —— 同类的方法，放在一起看更清楚
- [`ThreadLocal`](../index.md) —— 这个类型的全部成员