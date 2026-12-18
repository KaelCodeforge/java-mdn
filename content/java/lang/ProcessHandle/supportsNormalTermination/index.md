---
title: supportsNormalTermination()
compat: java.lang.ProcessHandle#supportsNormalTermination
---

# supportsNormalTermination()

```java
public abstract boolean supportsNormalTermination()
```

## 描述

`ProcessHandle` 的 **`supportsNormalTermination`** 判断该实现中的 `destroy` 是否会对进程执行「正常终止」。

## 返回值

返回 `true` 表示该实现调用 {{Jref java.lang.ProcessHandle#destroy}} 时会**正常终止**进程；返回 `false` 表示 `destroy` 会强制、立即地终止进程。正常终止允许进程干净地关闭，强制终止则是立即结束进程。

## 示例

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#supportsNormalTermination -->
```java
ProcessHandle selfNormal = ProcessHandle.current();
System.out.println("当前进程 supportsNormalTermination -> " + selfNormal.supportsNormalTermination());
// => 当前进程 supportsNormalTermination -> true
Process normalProcess = new ProcessBuilder("/bin/sleep", "30").start();
try {
    System.out.println("子进程 supportsNormalTermination -> " + normalProcess.toHandle().supportsNormalTermination());
// => 子进程 supportsNormalTermination -> true
} finally {
    normalProcess.destroyForcibly();
    normalProcess.waitFor();
}
```
<!-- /doctest -->

它描述的是 `destroy()` 的行为，而不是某个进程的状态：结果取决于实现和操作系统。

## 版本兼容性

{{Compat java.lang.ProcessHandle#supportsNormalTermination}}

## 参见

- {{Jref java.lang.ProcessHandle#destroy}}：请求终止进程，行为由本方法描述
- {{Jref java.lang.ProcessHandle#destroyForcibly}}：总是请求强制终止
- {{Jref java.lang.ProcessHandle#onExit}}：进程终止时完成的 future
- [`ProcessHandle`](../index.md) —— 这个接口的全部成员
