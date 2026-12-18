---
title: destroyForcibly()
compat: java.lang.ProcessHandle#destroyForcibly
---

# destroyForcibly()

```java
public abstract boolean destroyForcibly()
```

## 描述

`ProcessHandle` 的 **`destroyForcibly`** 请求强制杀死该进程，即立即终止进程。

进程会被强制终止：强制销毁定义为立即终止，而正常终止允许进程干净地关闭。如果进程已经不在存活，则不采取任何动作；操作系统的访问控制可能阻止进程被杀死。

进程终止后，{{Jref java.lang.ProcessHandle#onExit}} 返回的 `CompletableFuture` 会完成。注意进程**不一定立即终止**：调用 `destroyForcibly()` 后，`isAlive()` 可能在一小段时间内仍返回 `true`。

## 返回值

返回 `boolean`：`true` 表示终止请求已成功发出，`false` 表示请求失败。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 该进程就是当前进程 | `IllegalStateException` |

## 示例

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#destroyForcibly -->
```java
Process forciblyProcess = new ProcessBuilder("/bin/sleep", "30").start();
ProcessHandle forciblyHandle = forciblyProcess.toHandle();
System.out.println("destroyForcibly() 返回 -> " + forciblyHandle.destroyForcibly());
// => destroyForcibly() 返回 -> true
System.out.println("子进程在超时内退出 -> " + forciblyProcess.waitFor(5, TimeUnit.SECONDS));
// => 子进程在超时内退出 -> true
System.out.println("退出后 isAlive() -> " + forciblyHandle.isAlive());
// => 退出后 isAlive() -> false
try {
    ProcessHandle.current().destroyForcibly();
} catch (IllegalStateException ex) {
    System.out.println("对当前进程 destroyForcibly -> " + ex.getClass().getSimpleName());
// => 对当前进程 destroyForcibly -> IllegalStateException
}
```
<!-- /doctest -->

与 {{Jref java.lang.ProcessHandle#destroy}} 不同，本方法明确要求强制终止，不依赖实现是否支持正常终止。

## 版本兼容性

{{Compat java.lang.ProcessHandle#destroyForcibly}}

## 参见

- {{Jref java.lang.ProcessHandle#destroy}}：请求终止，可能正常也可能强制
- {{Jref java.lang.ProcessHandle#supportsNormalTermination}}：判断 `destroy` 的行为
- {{Jref java.lang.ProcessHandle#onExit}}：等待终止完成
- {{Jref java.lang.ProcessHandle#isAlive}}：检查当前是否存活
- [`ProcessHandle`](../index.md) —— 这个接口的全部成员
