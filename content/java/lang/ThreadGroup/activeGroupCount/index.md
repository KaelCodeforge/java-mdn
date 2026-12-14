---
title: activeGroupCount()
compat: java.lang.ThreadGroup#activeGroupCount
generated: true
---

# activeGroupCount()

`ThreadGroup` 的 `activeGroupCount` 是实例方法，不接收参数，返回 `int`。

```java
public int activeGroupCount()
```

> 规范原文：Returns an estimate of the number of active groups in this thread group and its subgroups. Recursively iterates over all subgroups in this thread group. The value returned is only an estimate because the number of thread groups may change dynamically while this method traverses internal data structures. This method is intended primarily for debugging and monitoring purposes

## 返回值

the number of active thread groups with this thread group as an ancestor

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadGroup#activeGroupCount}}

## 参见

- {{Jref java.lang.ThreadGroup#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadGroup#allowThreadSuspension}} —— 同类的方法，放在一起看更清楚
- [`ThreadGroup`](../index.md) —— 这个类型的全部成员