---
title: getThreadGroup()
compat: java.lang.SecurityManager#getThreadGroup
generated: true
---

# getThreadGroup()

`SecurityManager` 的 `getThreadGroup` 是实例方法，不接收参数，返回 `ThreadGroup`。

```java
public ThreadGroup getThreadGroup()
```

> 规范原文：Returns the thread group into which to instantiate any new thread being created at the time this is being called. By default, it returns the thread group of the current thread. This should be overridden by a specific security manager to return the appropriate thread group

## 返回值

ThreadGroup that new threads are instantiated into

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#getThreadGroup}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员