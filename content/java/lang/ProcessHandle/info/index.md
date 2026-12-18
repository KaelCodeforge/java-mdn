---
title: info()
compat: java.lang.ProcessHandle#info
---

# info()

`ProcessHandle` 的 **`info()`** 返回该进程当前的信息快照，包括启动命令、参数、启动时间、所属用户和累计 CPU 耗时等。快照在调用那一刻采集，之后进程状态变化不会更新已返回的对象。

```java
public abstract ProcessHandle.Info info()
```

## 返回值

返回一个非 null 的 `ProcessHandle.Info` 快照。各个访问器（`command()`、`arguments()`、`commandLine()`、`startInstant()`、`user()`、`totalCpuDuration()`）都返回 `Optional`，在当前平台或权限不足、进程已退出时可能为空；实现细节以具体操作系统为准。`Info` 的相等性只比较各字段是否相等，并不要求来自同一个进程句柄。

## 示例

**读取当前进程的信息快照**

<!-- doctest java/lang/ProcessHandle/ProcessHandleExtra.java#info-basic -->
```java
ProcessHandle self = ProcessHandle.current();
ProcessHandle.Info info = self.info();
System.out.println("info() 返回非 null -> " + (info != null));
// => info() 返回非 null -> true
System.out.println("command() 返回 Optional -> " + (info.command() instanceof Optional));
// => command() 返回 Optional -> true
System.out.println("arguments() 返回 Optional -> " + (info.arguments() instanceof Optional));
// => arguments() 返回 Optional -> true
System.out.println("commandLine() 返回 Optional -> " + (info.commandLine() instanceof Optional));
// => commandLine() 返回 Optional -> true
System.out.println("startInstant() 返回 Optional -> " + (info.startInstant() instanceof Optional));
// => startInstant() 返回 Optional -> true
System.out.println("user() 返回 Optional -> " + (info.user() instanceof Optional));
// => user() 返回 Optional -> true
System.out.println("totalCpuDuration() 返回 Optional -> " + (info.totalCpuDuration() instanceof Optional));
// => totalCpuDuration() 返回 Optional -> true
```
<!-- /doctest -->

**读取子进程的信息快照**

<!-- doctest java/lang/ProcessHandle/ProcessHandleExtra.java#info-child -->
```java
Process child = new ProcessBuilder("/bin/sleep", "30").start();
try {
    ProcessHandle.Info childInfo = child.toHandle().info();
    System.out.println("子进程 command() 存在 -> " + childInfo.command().isPresent());
// => 子进程 command() 存在 -> true
    System.out.println("子进程 command() 以 sleep 结尾 -> " + childInfo.command().get().endsWith("sleep"));
// => 子进程 command() 以 sleep 结尾 -> true
    System.out.println("子进程 arguments() 含 30 -> " + childInfo.arguments().get()[0].equals("30"));
// => 子进程 arguments() 含 30 -> true
} finally {
    child.destroyForcibly();
    child.waitFor();
}
```
<!-- /doctest -->

快照中的字段受平台和权限影响，取用前先用 `isPresent()` 判断，不要假定 `command()` 或 `user()` 一定有值。

## 版本兼容性

{{Compat java.lang.ProcessHandle#info}}

## 参见

- {{Jref java.lang.ProcessHandle#Info}}：快照对象及其各项访问器
- {{Jref java.lang.ProcessHandle#pid}}：进程 ID
- {{Jref java.lang.ProcessHandle#parent}}：父进程句柄
- [`ProcessHandle`](../index.md) —— 这个接口的全部成员
