---
title: descendants()
compat: java.lang.ProcessHandle#descendants
---

# descendants()

```java
public abstract Stream<ProcessHandle> descendants()
```

## 描述

`ProcessHandle` 的 **`descendants`** 返回该进程全部后代进程快照的串行 `Stream<ProcessHandle>`。

后代是「直接子进程」加上「那些子进程的后代」，递归定义。通常一个已经不再存活的进程没有子进程。注意进程是异步创建和终止的，流里的进程不保证仍然存活。

## 返回值

返回该进程全部后代进程的串行 `Stream<ProcessHandle>`。

## 示例

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#descendants -->
```java
ProcessHandle selfDesc = ProcessHandle.current();
Process descendantProcess = new ProcessBuilder("/bin/sh", "-c", "sleep 30").start();
ProcessHandle descendantHandle = descendantProcess.toHandle();
boolean listedAsDescendant = false;
for (int i = 0; i < 40 && !listedAsDescendant; i++) {
    listedAsDescendant = selfDesc.descendants().anyMatch(h -> h.pid() == descendantHandle.pid());
    if (!listedAsDescendant) {
        Thread.sleep(50);
    }
}
System.out.println("descendants() 包含子进程 -> " + listedAsDescendant);
// => descendants() 包含子进程 -> true
System.out.println("descendants() 返回串行 Stream -> " + !selfDesc.descendants().isParallel());
// => descendants() 返回串行 Stream -> true
descendantProcess.destroyForcibly();
descendantProcess.waitFor();
```
<!-- /doctest -->

与 {{Jref java.lang.ProcessHandle#children}} 相比，`descendants` 会把孙进程及更深层的后代也一并包含进来。

## 版本兼容性

{{Compat java.lang.ProcessHandle#descendants}}

## 参见

- {{Jref java.lang.ProcessHandle#children}}：只包含直接子进程
- {{Jref java.lang.ProcessHandle#allProcesses}}：当前进程可见的全部进程
- {{Jref java.lang.ProcessHandle#parent}}：反方向取父进程
- [`ProcessHandle`](../index.md) —— 这个接口的全部成员
