---
title: isDaemon()
compat: java.lang.ThreadGroup#isDaemon
generated: true
---

# isDaemon()

`ThreadGroup` 的 `isDaemon` 是实例方法，不接收参数，返回 `boolean`。

```java
public final boolean isDaemon()
```

> 规范原文：Tests if this thread group is a daemon thread group. A daemon thread group is automatically destroyed when its last thread is stopped or its last thread group is destroyed

## 返回值

true if this thread group is a daemon thread group; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadGroup#isDaemon}}

## 参见

- {{Jref java.lang.ThreadGroup#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadGroup#activeGroupCount}} —— 同类的方法，放在一起看更清楚
- [`ThreadGroup`](../index.md) —— 这个类型的全部成员