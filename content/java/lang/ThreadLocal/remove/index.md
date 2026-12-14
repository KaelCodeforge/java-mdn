---
title: remove()
compat: java.lang.ThreadLocal#remove
generated: true
---

# remove()

`ThreadLocal` 的 `remove` 是实例方法，不接收参数。

```java
public void remove()
```

> 规范原文：Removes the current thread's value for this thread-local variable. If this thread-local variable is subsequently read by the current thread, its value will be reinitialized by invoking its #initialValue method, unless its value is set by the current thread in the interim. This may result in multiple invocations of the initialValue method in the current thread

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadLocal#remove}}

## 参见

- {{Jref java.lang.ThreadLocal#get}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadLocal#set}} —— 同类的方法，放在一起看更清楚
- [`ThreadLocal`](../index.md) —— 这个类型的全部成员