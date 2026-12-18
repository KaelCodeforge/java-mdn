---
title: getMaxPriority()
compat: java.lang.ThreadGroup#getMaxPriority
generated: true
---

# getMaxPriority()

`ThreadGroup` 的 `getMaxPriority` 是实例方法，不接收参数，返回 `int`。

```java
public final int getMaxPriority()
```

> 规范原文：Returns the maximum priority of this thread group. Threads that are part of this group cannot have a higher priority than the maximum priority

## 返回值

the maximum priority that a thread in this thread group can have

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadGroup#getMaxPriority}}

## 参见

- {{Jref java.lang.ThreadGroup#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadGroup#activeGroupCount}} —— 同类的方法，放在一起看更清楚
- [`ThreadGroup`](../index.md) —— 这个类型的全部成员