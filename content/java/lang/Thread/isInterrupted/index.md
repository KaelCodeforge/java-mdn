---
title: isInterrupted()
compat: java.lang.Thread#isInterrupted
generated: true
---

# isInterrupted()

`Thread` 的 `isInterrupted` 是实例方法，不接收参数，返回 `boolean`。

```java
public boolean isInterrupted()
```

> 规范原文：Tests whether this thread has been interrupted. The interrupted status of the thread is unaffected by this method. A thread interruption ignored because a thread was not alive at the time of the interrupt will be reflected by this method returning false

## 返回值

true if this thread has been interrupted; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#isInterrupted}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员