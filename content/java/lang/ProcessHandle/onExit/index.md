---
title: onExit()
compat: java.lang.ProcessHandle#onExit
---

# onExit()

```java
public abstract CompletableFuture<ProcessHandle> onExit()
```

## 描述

`ProcessHandle` 的 **`onExit`** 返回一个 `CompletableFuture<ProcessHandle>`，在该进程终止时完成。

进程终止后 future 会被完成，**无论进程的退出状态是什么**。`onExit()` 可以多次调用，以便在进程退出时触发各自独立的动作。

调用 `onExit().get()` 会等待进程终止并返回该 `ProcessHandle`；`isDone()` 可以检查是否已经结束。取消这个 `CompletableFuture` 不会影响进程本身。

需要注意：`isAlive()` 可能先返回已终止，而 future 尚未完成、依赖动作尚未执行。

## 返回值

返回一个新的 `CompletableFuture<ProcessHandle>`，用于等待该进程终止；进程终止后 future 会被完成。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 该进程就是当前进程 | `IllegalStateException` |

## 示例

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#onExit -->
```java
Process shortProcess = new ProcessBuilder("/bin/sleep", "1").start();
ProcessHandle exitHandle = shortProcess.toHandle();
CompletableFuture<ProcessHandle> exitFuture = exitHandle.onExit();
System.out.println("进程退出前 isDone -> " + exitFuture.isDone());
// => 进程退出前 isDone -> false
ProcessHandle exitedHandle = exitFuture.get();
System.out.println("onExit 完成后返回同一句柄 -> " + exitedHandle.equals(exitHandle));
// => onExit 完成后返回同一句柄 -> true
System.out.println("进程退出后 isDone -> " + exitFuture.isDone());
// => 进程退出后 isDone -> true
try {
    ProcessHandle.current().onExit();
} catch (IllegalStateException ex) {
    System.out.println("对当前进程 onExit -> " + ex.getClass().getSimpleName());
// => 对当前进程 onExit -> IllegalStateException
}
```
<!-- /doctest -->

返回的是未来结果的句柄，不是进程本身；对当前进程调用会抛异常（等待自己退出没有意义）。

## 版本兼容性

{{Compat java.lang.ProcessHandle#onExit}}

## 参见

- {{Jref java.lang.ProcessHandle#destroy}} / {{Jref java.lang.ProcessHandle#destroyForcibly}}：请求终止进程，之后 future 完成
- {{Jref java.lang.ProcessHandle#isAlive}}：立即检查存活状态
- {{Jref java.lang.ProcessHandle#current}}：当前进程的句柄
- [`ProcessHandle`](../index.md) —— 这个接口的全部成员
