---
title: getParent()
compat: java.lang.ThreadGroup#getParent
generated: true
---

# getParent()

`ThreadGroup` 的 `getParent` 是实例方法，不接收参数，返回 `ThreadGroup`。

```java
public final ThreadGroup getParent()
```

> 规范原文：Returns the parent of this thread group. First, if the parent is not null, the checkAccess method of the parent thread group is called with no arguments; this may result in a security exception

## 返回值

the parent of this thread group. The top-level thread group is the only thread group whose parent is null

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadGroup#getParent}}

## 参见

- {{Jref java.lang.ThreadGroup#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadGroup#activeGroupCount}} —— 同类的方法，放在一起看更清楚
- [`ThreadGroup`](../index.md) —— 这个类型的全部成员