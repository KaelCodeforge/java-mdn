---
title: activeCount()
compat: java.lang.ThreadGroup#activeCount
generated: true
---

# activeCount()

`ThreadGroup` 的 `activeCount` 是实例方法，不接收参数，返回 `int`。

```java
public int activeCount()
```

> 规范原文：Returns an estimate of the number of active threads in this thread group and its subgroups. Recursively iterates over all subgroups in this thread group. The value returned is only an estimate because the number of threads may change dynamically while this method traverses internal data structures, and might be affected by the presence of certain system threads. This method is intended primarily f…

## 返回值

an estimate of the number of active threads in this thread group and in any other thread group that has this thread group as an ancestor

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadGroup#activeCount}}

## 参见

- {{Jref java.lang.ThreadGroup#activeGroupCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadGroup#allowThreadSuspension}} —— 同类的方法，放在一起看更清楚
- [`ThreadGroup`](../index.md) —— 这个类型的全部成员