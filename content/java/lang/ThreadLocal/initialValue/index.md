---
title: initialValue()
compat: java.lang.ThreadLocal#initialValue
generated: true
---

# initialValue()

`ThreadLocal` 的 `initialValue` 是实例方法，不接收参数，返回 `T`。

```java
protected T initialValue()
```

> 规范原文：Returns the current thread's "initial value" for this thread-local variable. This method will be invoked the first time a thread accesses the variable with the #get method, unless the thread previously invoked the #set method, in which case the initialValue method will not be invoked for the thread. Normally, this method is invoked at most once per thread, but it may be invoked again in case of su…

## 返回值

the initial value for this thread-local

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadLocal#initialValue}}

## 参见

- {{Jref java.lang.ThreadLocal#get}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadLocal#remove}} —— 同类的方法，放在一起看更清楚
- [`ThreadLocal`](../index.md) —— 这个类型的全部成员