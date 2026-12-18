---
title: children()
compat: java.lang.ProcessHandle#children
---

# children()

```java
public abstract Stream<ProcessHandle> children()
```

## 描述

`ProcessHandle` 的 **`children`** 返回当前直接子进程快照的串行 `Stream<ProcessHandle>`。

通常一个已经不再存活的进程没有子进程。注意进程是异步创建和终止的，流里的进程不保证仍然存活，调用时也可能已经退出。

## 返回值

返回该进程**当前直接子进程**的串行 `Stream<ProcessHandle>`；每个直接子进程的 `parent()` 就是这个进程。

## 示例

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#children -->
```java
ProcessHandle selfChildren = ProcessHandle.current();
Process childProcess = new ProcessBuilder("/bin/sleep", "30").start();
ProcessHandle childHandle = childProcess.toHandle();
boolean listedAsChild = false;
for (int i = 0; i < 40 && !listedAsChild; i++) {
    listedAsChild = selfChildren.children().anyMatch(h -> h.pid() == childHandle.pid());
    if (!listedAsChild) {
        Thread.sleep(50);
    }
}
System.out.println("children() 包含直接子进程 -> " + listedAsChild);
// => children() 包含直接子进程 -> true
System.out.println("children() 返回串行 Stream -> " + !selfChildren.children().isParallel());
// => children() 返回串行 Stream -> true
childProcess.destroyForcibly();
childProcess.waitFor();
```
<!-- /doctest -->

快照只包含直接子进程，不包含孙进程；需要整棵后代树用 {{Jref java.lang.ProcessHandle#descendants}}。流是串行的，不要假设并行。

## 版本兼容性

{{Compat java.lang.ProcessHandle#children}}

## 参见

- {{Jref java.lang.ProcessHandle#descendants}}：递归包含子进程的后代进程
- {{Jref java.lang.ProcessHandle#parent}}：反方向取父进程
- {{Jref java.lang.ProcessHandle#allProcesses}}：当前进程可见的全部进程
- [`ProcessHandle`](../index.md) —— 这个接口的全部成员
