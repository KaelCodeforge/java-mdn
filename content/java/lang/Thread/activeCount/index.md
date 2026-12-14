---
title: activeCount()
compat: java.lang.Thread#activeCount
generated: true
---

# activeCount()

`Thread` 的 `activeCount` 是静态方法，不接收参数，返回 `int`。

```java
public static int activeCount()
```

> 规范原文：Returns an estimate of the number of active threads in the current thread's group and its subgroups. Recursively iterates over all subgroups in the current thread's thread group. The value returned is only an estimate because the number of threads may change dynamically while this method traverses internal data structures, and might be affected by the presence of certain system threads. This metho…

## 返回值

an estimate of the number of active threads in the current thread's thread group and in any other thread group that has the current thread's thread group as an ancestor

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#activeCount}}

## 参见

- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#countStackFrames}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员