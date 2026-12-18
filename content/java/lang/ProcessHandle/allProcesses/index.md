---
title: allProcesses()
compat: java.lang.ProcessHandle#allProcesses
generated: true
---

# allProcesses()

`ProcessHandle` 的 `allProcesses` 是静态方法，不接收参数，返回 `Stream<ProcessHandle>`。

```java
public static Stream<ProcessHandle> allProcesses()
```

> 规范原文：Returns a snapshot of the descendants of the process. The descendants of a process are the children of the process plus the descendants of those children, recursively. Typically, a process that is alive has no children. Note that processes are created and terminate asynchronously. There is no guarantee that a process is alive

## 返回值

a sequential Stream of ProcessHandles for processes that are descendants of the process

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ProcessHandle#allProcesses}}

## 参见

- {{Jref java.lang.ProcessHandle#children}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ProcessHandle#compareTo}} —— 同类的方法，放在一起看更清楚
- [`ProcessHandle`](../index.md) —— 这个类型的全部成员