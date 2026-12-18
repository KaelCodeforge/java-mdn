---
title: getThreadGroup()
compat: java.lang.Thread#getThreadGroup
generated: true
---

# getThreadGroup()

`Thread` 的 `getThreadGroup` 是实例方法，不接收参数，返回 `ThreadGroup`。

```java
public final ThreadGroup getThreadGroup()
```

> 规范原文：Returns the thread group to which this thread belongs. This method returns null if this thread has died (been stopped)

## 返回值

this thread's thread group

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#getThreadGroup}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员