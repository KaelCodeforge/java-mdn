---
title: destroy()
compat: java.lang.ProcessHandle#destroy
---

# destroy()

```java
public abstract boolean destroy()
```

## 描述

`ProcessHandle` 的 **`destroy`** 请求终止该进程：是正常终止还是强制终止取决于实现，可通过 `supportsNormalTermination` 判断。

强制销毁定义为立即终止进程，正常终止则允许进程干净地关闭；具体执行哪一种由实现决定（见 {{Jref java.lang.ProcessHandle#supportsNormalTermination}}）。如果进程已经不在存活，则不采取任何动作。操作系统的访问控制可能阻止进程被杀死。

进程终止后，{{Jref java.lang.ProcessHandle#onExit}} 返回的 `CompletableFuture` 会完成。注意进程**不一定立即终止**：调用 `destroy()` 后，`isAlive()` 可能在一小段时间内仍返回 `true`。

## 返回值

返回 `boolean`：`true` 表示终止请求已成功发出，`false` 表示请求失败。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 该进程就是当前进程 | `IllegalStateException` |

## 示例

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#destroy -->
```java
Process destroyProcess = new ProcessBuilder("/bin/sleep", "30").start();
ProcessHandle destroyHandle = destroyProcess.toHandle();
System.out.println("destroy() 返回 -> " + destroyHandle.destroy());
// => destroy() 返回 -> true
System.out.println("子进程在超时内退出 -> " + destroyProcess.waitFor(5, TimeUnit.SECONDS));
// => 子进程在超时内退出 -> true
System.out.println("退出后 isAlive() -> " + destroyHandle.isAlive());
// => 退出后 isAlive() -> false
try {
    ProcessHandle.current().destroy();
} catch (IllegalStateException ex) {
    System.out.println("对当前进程 destroy -> " + ex.getClass().getSimpleName());
// => 对当前进程 destroy -> IllegalStateException
}
```
<!-- /doctest -->

`destroy()` 返回 `true` 只说明请求已发出，不代表进程已经退出；要确认退出请用 `waitFor` 或 `onExit().get()`。

## 版本兼容性

{{Compat java.lang.ProcessHandle#destroy}}

## 参见

- {{Jref java.lang.ProcessHandle#destroyForcibly}}：请求强制终止
- {{Jref java.lang.ProcessHandle#supportsNormalTermination}}：判断 `destroy` 是否正常终止
- {{Jref java.lang.ProcessHandle#onExit}}：等待终止完成
- {{Jref java.lang.ProcessHandle#isAlive}}：检查当前是否存活
- [`ProcessHandle`](../index.md) —— 这个接口的全部成员
