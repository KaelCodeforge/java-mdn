---
title: onExit()
compat: java.lang.ProcessHandle#onExit
generated: true
---

# onExit()

`ProcessHandle` 的 `onExit` 是实例方法，不接收参数，返回 `CompletableFuture<ProcessHandle>`。

```java
public abstract CompletableFuture<ProcessHandle> onExit()
```

## 返回值

返回 `CompletableFuture<ProcessHandle>`。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ProcessHandle#onExit}}

## 参见

- {{Jref java.lang.ProcessHandle#allProcesses}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ProcessHandle#children}} —— 同类的方法，放在一起看更清楚
- [`ProcessHandle`](../index.md) —— 这个类型的全部成员