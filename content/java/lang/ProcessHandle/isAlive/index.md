---
title: isAlive()
compat: java.lang.ProcessHandle#isAlive
---

# isAlive()

```java
public abstract boolean isAlive()
```

## 描述

`ProcessHandle` 的 **`isAlive`** 判断该 `ProcessHandle` 所代表的进程是否仍然存活。

进程终止的判定与实现及操作系统相关；只要进程 ID 仍然有效，进程就被视为存活。进程可能在检查之后立刻终止，因此不要把返回值当作长期保证。

## 返回值

返回 `boolean`：如果此 `ProcessHandle` 所代表的子进程尚未终止，返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#isAlive -->
```java
ProcessHandle selfAlive = ProcessHandle.current();
System.out.println("当前进程 isAlive() -> " + selfAlive.isAlive());
// => 当前进程 isAlive() -> true
Process finishedProcess = new ProcessBuilder("/bin/echo", "done").start();
finishedProcess.waitFor();
System.out.println("已结束进程 isAlive() -> " + finishedProcess.toHandle().isAlive());
// => 已结束进程 isAlive() -> false
```
<!-- /doctest -->

进程状态会异步变化；刚调用 `destroy` 之后 `isAlive()` 可能仍短暂返回 `true`，别把它当成立即完成的确认。

## 版本兼容性

{{Compat java.lang.ProcessHandle#isAlive}}

## 参见

- {{Jref java.lang.ProcessHandle#onExit}}：真正等待进程终止
- {{Jref java.lang.ProcessHandle#destroy}} / {{Jref java.lang.ProcessHandle#destroyForcibly}}：请求终止进程
- {{Jref java.lang.ProcessHandle#pid}}：进程 ID；只要 ID 有效就视为存活
- [`ProcessHandle`](../index.md) —— 这个接口的全部成员
