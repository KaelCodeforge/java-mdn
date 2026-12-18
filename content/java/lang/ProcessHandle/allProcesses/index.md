---
title: allProcesses()
compat: java.lang.ProcessHandle#allProcesses
---

# allProcesses()

```java
public static Stream<ProcessHandle> allProcesses()
```

## 描述

`ProcessHandle` 的 **`allProcesses`** 返回当前进程可见的全部进程的快照流。

注意进程是异步创建和终止的：不能保证流里的某个进程仍然存活，也不能保证从快照产生之后没有新进程被创建。

## 返回值

返回一个 `Stream<ProcessHandle>`，快照包含当前进程可见的所有进程。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 实现不支持此操作 | `UnsupportedOperationException` |

## 示例

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#allProcesses -->
```java
long selfAllPid = ProcessHandle.current().pid();
System.out.println("allProcesses() 包含当前进程 -> " + ProcessHandle.allProcesses().anyMatch(h -> h.pid() == selfAllPid));
// => allProcesses() 包含当前进程 -> true
System.out.println("allProcesses() 返回串行 Stream -> " + !ProcessHandle.allProcesses().isParallel());
// => allProcesses() 返回串行 Stream -> true
System.out.println("至少能看到一个存活进程 -> " + (ProcessHandle.allProcesses().filter(ProcessHandle::isAlive).count() > 0));
// => 至少能看到一个存活进程 -> true
```
<!-- /doctest -->

返回的是快照流，适合做统计或查找，不适合当作持续监听；进程随时可能启动或退出。

## 版本兼容性

{{Compat java.lang.ProcessHandle#allProcesses}}

## 参见

- {{Jref java.lang.ProcessHandle#current}}：当前进程的句柄
- {{Jref java.lang.ProcessHandle#children}}：某个进程的直接子进程
- {{Jref java.lang.ProcessHandle#descendants}}：某个进程的全部后代
- {{Jref java.lang.ProcessHandle#of}}：按 pid 查找单个进程
- [`ProcessHandle`](../index.md) —— 这个接口的全部成员
